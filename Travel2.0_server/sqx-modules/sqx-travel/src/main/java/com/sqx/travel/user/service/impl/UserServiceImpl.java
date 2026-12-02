package com.sqx.travel.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.utils.PageUtil;
import com.sqx.domain.repository.domain.travel.ApplyInfoVo;
import com.sqx.domain.repository.domain.travel.ApplysBo;
import com.sqx.domain.repository.entity.app.UserEntity;
import com.sqx.domain.repository.entity.app.UserMoney;
import com.sqx.domain.repository.entity.app.UserMoneyDetails;
import com.sqx.domain.repository.entity.travel.*;
import com.sqx.domain.repository.mapper.travel.TravelApplyInfoMapper;
import com.sqx.domain.repository.service.sys.IUserMoneyDetailsService;
import com.sqx.domain.repository.service.sys.IUserMoneyService;
import com.sqx.domain.repository.service.sys.IUserService;
import com.sqx.domain.repository.service.travel.*;
import com.sqx.travel.deposit.db.service.IDepositTransactionService;
import com.sqx.travel.deposit.domain.entity.DepositTransaction;
import com.sqx.travel.enums.AppError;
import com.sqx.travel.referral.user.db.service.IReferralUserCommissionService;
import com.sqx.travel.referral.user.domain.entity.ReferralUserCommission;
import com.sqx.travel.referral.withdraw.db.service.IWithdrawalAccountService;
import com.sqx.travel.referral.withdraw.domain.entity.WithdrawalAccount;
import com.sqx.travel.talk.enums.Deleted;
import com.sqx.travel.user.domain.bo.*;
import com.sqx.travel.user.domain.vo.HomePageVO;
import com.sqx.travel.user.domain.vo.IndexDataVO;
import com.sqx.travel.user.domain.vo.UserVO;
import com.sqx.travel.user.service.UserService;
import com.sqx.travel.verifyCode.service.VerifyCodeService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;

/**
 * @author chengming
 * @since 2025/4/24
 */
@Slf4j
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private IUserService iUserService;
    @Autowired
    private VerifyCodeService verifyCodeService;
    @Autowired
    private ITravelFollowService iTravelFollowService;
    @Autowired
    private ITravelCollectService iTravelCollectService;
    @Autowired
    private ITbCouponUserService iTbCouponUserService;
    @Autowired
    private IUserMoneyService iUserMoneyService;
    @Autowired
    private ITravelFirmService iTravelFirmService;
    @Autowired
    private ITravelTalkService iTravelTalkService;
    @Autowired
    private IGoodTalkService iGoodTalkService;
    @Autowired
    private TravelApplyInfoMapper travelApplyInfoMapper;
    @Resource
    private IUserMoneyDetailsService iUserMoneyDetailsService;
    @Resource
    private ISelfOrderService iSelfOrderService;
    @Resource
    private IWithdrawalAccountService iWithdrawalAccountService;
    @Resource
    private IDepositTransactionService iDepositTransactionService;
    @Resource
    private IReferralUserCommissionService iReferralUserCommissionService;

    @Autowired
    @Qualifier("asyncServiceExecutor")
    private Executor asyncServiceExecutor;

    @Override
    public Result<UserVO> info(Long userId, Long targetUserId) {
        UserEntity userEntity = iUserService.getById(targetUserId);
        if (Objects.isNull(userEntity)) {
            throw new BizException(AppError.USER_NOT_FOUND);
        }

        // 是否有企业
        boolean hasFirm = iTravelFirmService.exists(new LambdaQueryWrapper<TravelFirm>()
                .eq(TravelFirm::getUserId, targetUserId)
                .eq(TravelFirm::getStatus, 1)
        );

        // 关注数
        Long followNum = getFollowNum(targetUserId);

        // 粉丝数
        Long fansNum = getFansNum(targetUserId);

        // 获赞数
        Long likeNum = getLikeNum(targetUserId);

        // 用户是否关注
        boolean hasFollow = checkFollow(userId, targetUserId);

        // 用户钱包
        UserMoney userMoney = iUserMoneyService.getUserMoneyByUserId(targetUserId);
        if (Objects.isNull(userMoney)) {
            throw new BizException("用户钱包不存在");
        }

        // 待结算金额
        BigDecimal waitSettleAmount = iSelfOrderService.sumWaitSettleAmount(userId);

        // 提现账号
        List<WithdrawalAccount> withdrawalAccounts = iWithdrawalAccountService.listByUserId(userId);

        UserVO vo = new UserVO();
        BeanUtils.copyProperties(userEntity, vo);
        vo.setHasFirm(hasFirm);
        vo.setFollowNum(followNum);
        vo.setFansNum(fansNum);
        vo.setLikeNum(likeNum);
        vo.setHasFollow(hasFollow);
        vo.setMoney(userMoney.getMoney());
        vo.setWaitSettleAmount(waitSettleAmount);

        for (WithdrawalAccount withdrawalAccount : withdrawalAccounts) {
            if (1 == withdrawalAccount.getType()) {
                vo.setAliAccount(withdrawalAccount.getAccountNumber());
            }

            if (2 == withdrawalAccount.getType()) {
                vo.setWxAccount(withdrawalAccount.getAccountNumber());
            }
        }

        // 佣金
        ReferralUserCommission referralUserCommission = iReferralUserCommissionService.getByUserId(userId);
        if (Objects.nonNull(referralUserCommission)) {
            vo.setCommission(referralUserCommission.getCommission());
        }

        return Result.success(vo);
    }

    private boolean checkFollow(Long userId, Long byUserId) {
        if (Objects.isNull(userId) || Objects.isNull(byUserId)) {
            return false;
        }

        QueryWrapper<TravelFollow> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(TravelFollow::getByUserId, byUserId)
                .eq(TravelFollow::getUserId, userId);

        return iTravelFollowService.exists(queryWrapper);
    }

    private Long getLikeNum(Long userId) {
        if (Objects.isNull(userId)) {
            return 0L;
        }

        QueryWrapper<TravelTalk> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("talk_id");
        queryWrapper.lambda().eq(TravelTalk::getUserId, userId);
        List<TravelTalk> talkList = iTravelTalkService.list(queryWrapper);
        List<Long> talkIdList = talkList.stream().map(TravelTalk::getTalkId).collect(Collectors.toList());

        if (CollectionUtils.isEmpty(talkIdList)) {
            return 0L;
        }

        return iGoodTalkService.count(new LambdaQueryWrapper<GoodTalk>()
                .in(GoodTalk::getTalkId, talkIdList)
        );
    }

    @Override
    public Result<Void> forgetPassword(ForgetPasswordBO forgetPasswordBO) {
        UserEntity userEntity = iUserService.getOne(new LambdaQueryWrapper<UserEntity>().eq(UserEntity::getPhone, forgetPasswordBO.getPhone()));
        if (Objects.isNull(userEntity)) {
            throw new BizException(AppError.USER_NOT_FOUND);
        }

        if (!verifyCodeService.verify(forgetPasswordBO.getPhone(), forgetPasswordBO.getCode())) {
            throw new BizException(AppError.VERIFY_CODE_ERROR);
        }

        iUserService.update(new UserEntity(), new LambdaUpdateWrapper<UserEntity>()
                .eq(UserEntity::getUserId, userEntity.getUserId())
                .set(UserEntity::getPassword, DigestUtils.md5Hex(forgetPasswordBO.getPassword()))
        );

        return Result.success();
    }

    @Override
    public Page<UserEntity> list(ListUserBO listUserBO) {
        Page<UserEntity> initPage = PageUtil.initPage(listUserBO.getPage(), listUserBO.getLimit());

        QueryWrapper<UserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(StringUtils.isNotBlank(listUserBO.getPhone()), UserEntity::getPhone, listUserBO.getPhone())
                .eq(StringUtils.isNotBlank(listUserBO.getUsername()), UserEntity::getUserName, listUserBO.getUsername())
                .eq(Objects.nonNull(listUserBO.getStatus()), UserEntity::getStatus, listUserBO.getStatus())
                .eq(Objects.nonNull(listUserBO.getUserType()), UserEntity::getUserType, listUserBO.getUserType())
                .eq(Objects.nonNull(listUserBO.getIsVip()), UserEntity::getIsVip, listUserBO.getIsVip())
                .orderByDesc(UserEntity::getCreateTime);

        Page<UserEntity> userEntityPage = iUserService.page(initPage, queryWrapper);

        return userEntityPage;
    }

    @Override
    public void update(UpdateUserBO updateUserBO) {
        UserEntity userEntity = new UserEntity();
        BeanUtils.copyProperties(updateUserBO, userEntity);
        userEntity.setClientid(updateUserBO.getClientId());

        iUserService.updateById(userEntity);
    }

    @Override
    public Result<UserEntity> getUserInfoByPhone(String phone) {
        QueryWrapper<UserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().like(UserEntity::getPhone, phone);

        UserEntity userEntity = iUserService.getOne(queryWrapper);
        if (Objects.isNull(userEntity)) {
            return Result.success();
        }

        return Result.success(userEntity);
    }

    @Override
    public Result<UserEntity> findUser(String param) {
        QueryWrapper<UserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(UserEntity::getUserId, param)
                .or()
                .eq(UserEntity::getPhone, param);

        UserEntity userEntity = iUserService.getOne(queryWrapper);
        if (Objects.isNull(userEntity)) {
            return Result.success();
        }

        return Result.success(userEntity);
    }

    @Override
    public IndexDataVO indexData(Long userId) {
        // 并行查询
        CompletableFuture<Long> followNumFuture = CompletableFuture.supplyAsync(() -> getFollowNum(userId), asyncServiceExecutor);
        CompletableFuture<Long> fansNumFuture = CompletableFuture.supplyAsync(() -> getFansNum(userId), asyncServiceExecutor);
        CompletableFuture<Long> collectNumFuture = CompletableFuture.supplyAsync(() -> getCollectNum(userId), asyncServiceExecutor);
        CompletableFuture<Long> couponNumFuture = CompletableFuture.supplyAsync(() -> getCouponNum(userId), asyncServiceExecutor);
        CompletableFuture<BigDecimal> amountFuture = CompletableFuture.supplyAsync(() -> getAmount(userId), asyncServiceExecutor);
        CompletableFuture<Integer> pointsFuture = CompletableFuture.supplyAsync(() -> getPoints(userId), asyncServiceExecutor);
        CompletableFuture<Long> talkNumFuture = CompletableFuture.supplyAsync(() -> getTalkNum(userId), asyncServiceExecutor);

        // 组合任务
        CompletableFuture<Void> allFutures = CompletableFuture.allOf(
                followNumFuture,
                fansNumFuture,
                collectNumFuture,
                couponNumFuture,
                amountFuture,
                pointsFuture,
                talkNumFuture
        );

        try {
            // 阻塞等待所有任务完成
            allFutures.get();

            IndexDataVO vo = new IndexDataVO();
            vo.setFollowNum(followNumFuture.get());
            vo.setFansNum(fansNumFuture.get());
            vo.setCollectNum(collectNumFuture.get());
            vo.setCouponNum(couponNumFuture.get());
            vo.setAmount(amountFuture.get());
            vo.setPoints(pointsFuture.get());
            vo.setTalkNum(talkNumFuture.get());

            return vo;
        } catch (InterruptedException | ExecutionException e) {
            throw new BizException("查询失败", e);
        }
    }

    @Override
    public IPage<ApplyInfoVo> applys(ApplysBo applysBo) {
        Page<TravelApplyInfo> initPage = PageUtil.initPage(applysBo.getPage(), applysBo.getLimit());

        IPage<ApplyInfoVo> voIPage = travelApplyInfoMapper.applys(initPage, applysBo);
        return voIPage;
    }

    @Override
    public HomePageVO homepage(Long userId) {
        HomePageVO vo = new HomePageVO();

        LambdaQueryWrapper<TravelFollow> followQueryWrapper = new LambdaQueryWrapper<>();
        followQueryWrapper.eq(TravelFollow::getUserId, userId);
        long follows = iTravelFollowService.count(followQueryWrapper);
        vo.setFollows(follows);

        LambdaQueryWrapper<TravelFollow> fansLambdaQueryWrapper = new LambdaQueryWrapper<>();
        fansLambdaQueryWrapper.eq(TravelFollow::getByUserId, userId);
        long fans = iTravelFollowService.count(fansLambdaQueryWrapper);
        vo.setFans(fans);

        LambdaQueryWrapper<TravelTalk> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(TravelTalk::getUserId, userId);
        List<TravelTalk> talkList = iTravelTalkService.list(queryWrapper);
        if (CollectionUtils.isNotEmpty(talkList)) {
            List<Long> talkIds = talkList.stream().map(TravelTalk::getTalkId).collect(Collectors.toList());

            LambdaQueryWrapper<GoodTalk> talkLambdaQueryWrapper = new LambdaQueryWrapper<>();
            talkLambdaQueryWrapper.in(GoodTalk::getTalkId, talkIds);

            long count = iGoodTalkService.count(talkLambdaQueryWrapper);
            vo.setLikes(count);
        }

        return vo;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(DeleteUserBO deleteUserBO) {
        iUserService.removeById(deleteUserBO.getUserId());

        // 删除用户钱包
        iUserMoneyService.remove(new LambdaQueryWrapper<UserMoney>()
                .eq(UserMoney::getUserId, deleteUserBO.getUserId())
        );
    }

    @Override
    public void updatePublishNum(UpdatePublishNumBo updatePublishNumBo) {
        if (1 == updatePublishNumBo.getOperate()) {
            iUserService.incrPublicNum(updatePublishNumBo.getUserId(), updatePublishNumBo.getNum());
            return;
        }

        if (2 == updatePublishNumBo.getOperate()) {
            iUserService.decrPublishNum(updatePublishNumBo.getUserId(), updatePublishNumBo.getNum());
            return;
        }

        log.error("不支持的操作: {}", updatePublishNumBo.getOperate());
        throw new BizException("不支持的操作");
    }

    @Override
    public void refundDeposit(RefundDepositBo refundDepositBo) {
        UserEntity userEntity = iUserService.getById(refundDepositBo.getUserId());
        if (Objects.isNull(userEntity)) {
            throw new BizException("用户信息不存在");
        }

        if (userEntity.getDeposit().compareTo(refundDepositBo.getAmount()) < 0) {
            throw new BizException("保证金余额不足");
        }

        iUserService.decrDeposit(refundDepositBo.getUserId(), refundDepositBo.getAmount());
        DepositTransaction depositTransaction = new DepositTransaction();
        depositTransaction.setAmount(refundDepositBo.getAmount());
        depositTransaction.setUserId(userEntity.getUserId());
        depositTransaction.setDirection(2);
        depositTransaction.setTitle("退保证金");
        depositTransaction.setDescription("退保证金: " + refundDepositBo.getAmount());
        iDepositTransactionService.save(depositTransaction);

        iUserMoneyService.incr(refundDepositBo.getUserId(), refundDepositBo.getAmount());

        UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
        userMoneyDetails.setUserId(userEntity.getUserId());
        userMoneyDetails.setMoney(refundDepositBo.getAmount());
        userMoneyDetails.setType(1);
        userMoneyDetails.setState(2);
        userMoneyDetails.setTitle("退保证金");
        userMoneyDetails.setContent("退保证金: " + refundDepositBo.getAmount());
        iUserMoneyDetailsService.save(userMoneyDetails);
    }

    @Override
    public void updateVip(UpdateVipBo updateVipBo) {
        UserEntity userEntity = iUserService.getById(updateVipBo.getUserId());
        if (Objects.isNull(userEntity)) {
            throw new BizException("用户不存在");
        }

        if (1 == updateVipBo.getOperate()) {
            // 计算过期时间
            if (Objects.isNull(userEntity.getVipEndTime()) || LocalDateTime.now().isAfter(userEntity.getVipEndTime())) {
                LocalDateTime vipEndTime = LocalDateTime.now().plusDays(updateVipBo.getDays());
                userEntity.setVipEndTime(vipEndTime);
            } else {
                LocalDateTime vipEndTime = userEntity.getVipEndTime().plusDays(updateVipBo.getDays());
                userEntity.setVipEndTime(vipEndTime);
            }

            userEntity.setIsVip(1);
            iUserService.updateById(userEntity);

            return;
        }

        if (2 == updateVipBo.getOperate()) {
            userEntity.setIsVip(0);
            userEntity.setVipEndTime(LocalDateTime.now());
            iUserService.updateById(userEntity);

            return;
        }

        throw new BizException("不支持的操作");
    }

    private Long getTalkNum(Long userId) {
        if (Objects.isNull(userId)) {
            return 0L;
        }

        QueryWrapper<TravelTalk> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(TravelTalk::getUserId, userId)
                .eq(TravelTalk::getDeleted, Deleted.NOT_DELETE.code());

        return iTravelTalkService.count(queryWrapper);
    }

    private Integer getPoints(Long userId) {
        if (Objects.isNull(userId)) {
            return 0;
        }

        UserEntity userEntity = iUserService.getById(userId);

        return userEntity.getPoints();
    }

    private BigDecimal getAmount(Long userId) {
        if (Objects.isNull(userId)) {
            return BigDecimal.ZERO;
        }

        QueryWrapper<UserMoney> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserMoney::getUserId, userId);

        UserMoney userMoney = iUserMoneyService.getUserMoneyByUserId(userId);
        return userMoney.getMoney();
    }

    private Long getCouponNum(Long userId) {
        if (Objects.isNull(userId)) {
            return 0L;
        }

        QueryWrapper<TbCouponUser> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(TbCouponUser::getUserId, userId)
                .eq(TbCouponUser::getStatus, 0);

        return iTbCouponUserService.count(queryWrapper);
    }

    private Long getCollectNum(Long userId) {
        if (Objects.isNull(userId)) {
            return 0L;
        }

        QueryWrapper<TravelCollect> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TravelCollect::getUserId, userId);

        return iTravelCollectService.count(queryWrapper);
    }

    private Long getFansNum(Long userId) {
        if (Objects.isNull(userId)) {
            return 0L;
        }

        QueryWrapper<TravelFollow> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TravelFollow::getByUserId, userId);

        return iTravelFollowService.count(queryWrapper);
    }

    private Long getFollowNum(Long userId) {
        if (Objects.isNull(userId)) {
            return 0L;
        }

        QueryWrapper<TravelFollow> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TravelFollow::getUserId, userId);

        return iTravelFollowService.count(queryWrapper);
    }
}
