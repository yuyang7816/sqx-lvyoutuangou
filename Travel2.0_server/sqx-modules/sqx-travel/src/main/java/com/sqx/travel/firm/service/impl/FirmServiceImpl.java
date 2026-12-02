package com.sqx.travel.firm.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.exception.SqxException;
import com.sqx.common.core.utils.PageUtil;
import com.sqx.domain.repository.entity.app.UserEntity;
import com.sqx.domain.repository.entity.app.UserMoney;
import com.sqx.domain.repository.entity.travel.*;
import com.sqx.domain.repository.mapper.travel.TravelBaseInfoMapper;
import com.sqx.domain.repository.service.sys.IUserMoneyService;
import com.sqx.domain.repository.service.sys.IUserService;
import com.sqx.domain.repository.service.travel.*;
import com.sqx.travel.firm.domain.bo.*;
import com.sqx.travel.firm.domain.vo.FirmCenterVO;
import com.sqx.travel.firm.domain.vo.TravelFirmVo;
import com.sqx.travel.firm.enums.FirmStatus;
import com.sqx.travel.firm.service.FirmService;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @author chengming
 * @since 2024/8/9
 */
@Service
public class FirmServiceImpl implements FirmService {
    @Resource
    private ITravelFirmService travelFirmService;
    @Resource
    private IUserService userService;
    @Resource
    private ITravelApplyInfoService travelApplyInfoService;
    @Resource
    private TravelBaseInfoMapper travelBaseInfoMapper;
    @Resource
    private ITravelTalkService iTravelTalkService;
    @Resource
    private ITravelFollowService iTravelFollowService;
    @Resource
    private IGoodTalkService iGoodTalkService;
    @Resource
    private IUserMoneyService iUserMoneyService;
    @Resource
    private ICommentService iCommentService;

    @Override
    public Result save(FirmSaveBo firmSaveBo) {
        // 一个用户只能有一个企业
        TravelFirm firm = travelFirmService.getOne(new LambdaQueryWrapper<TravelFirm>()
                .eq(TravelFirm::getUserId, firmSaveBo.getUserId())
        );
        if (Objects.nonNull(firm)) {
            throw new SqxException("已绑定其他企业");
        }

        TravelFirm travelFirm = new TravelFirm();
        BeanUtils.copyProperties(firmSaveBo, travelFirm);

        // 查询用户信息
        UserEntity userInfo = userService.getById(firmSaveBo.getUserId());
        if (Objects.isNull(userInfo)) {
            throw new SqxException("当前用户不存在");
        }

        travelFirm.setStatus(FirmStatus.EXAMINE.code());
        travelFirm.setPhone(userInfo.getPhone());

        travelFirmService.save(travelFirm);

        userInfo.setUserType(2);
        userService.updateById(userInfo);
        return Result.success();
    }

    @Override
    public Result info(Long userId, Long firmId) {
        TravelFirm travelFirm = travelFirmService.getById(firmId);
        if (Objects.isNull(travelFirm)) {
            throw new SqxException("企业信息不存在");
        }

        // 关注数
        Long followNum = getFollowNum(travelFirm.getUserId());

        // 粉丝数
        Long fansNum = getFansNum(travelFirm.getUserId());

        // 获赞数
        Long likeNum = getLikeNum(travelFirm.getUserId());

        // 用户是否关注
        boolean hasFollow = checkFollow(userId, travelFirm.getUserId());

        TravelFirmVo vo = new TravelFirmVo();
        BeanUtils.copyProperties(travelFirm, vo);

        vo.setFollowNum(followNum);
        vo.setFansNum(fansNum);
        vo.setLikeNum(likeNum);
        vo.setHasFollow(hasFollow);

        List<Comment> comments = iCommentService.listByFirmUserId(travelFirm.getUserId());
        if (CollectionUtils.isEmpty(comments)) {
            vo.setRate(0d);
            vo.setRateNum(0);
        } else {
            vo.setRateNum(comments.size());
            int sum = comments.stream().mapToInt(Comment::getStarNum).sum();
            vo.setRateNum(sum / comments.size());
        }

        return Result.success(vo);
    }

    private boolean checkFollow(Long userId, Long byUserId) {
        QueryWrapper<TravelFollow> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(TravelFollow::getByUserId, byUserId)
                .eq(TravelFollow::getUserId, userId);

        return iTravelFollowService.exists(queryWrapper);
    }

    private Long getLikeNum(Long userId) {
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

    private Long getFansNum(Long userId) {
        QueryWrapper<TravelFollow> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(TravelFollow::getByUserId, userId);

        return iTravelFollowService.count(queryWrapper);
    }

    private Long getFollowNum(Long userId) {
        QueryWrapper<TravelFollow> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(TravelFollow::getUserId, userId);

        return iTravelFollowService.count(queryWrapper);
    }

    /**
     * 管理端新增企业
     * @param firmSaveBo
     * @return
     */
    @Override
    public Result saveAdmin(FirmSaveBo firmSaveBo) {
        // 查询用户是否拥有其他企业
        TravelFirm userFirm = getUserFirm(firmSaveBo.getUserId());
        if (Objects.nonNull(userFirm)) {
            throw new SqxException("用户已拥有企业: " + userFirm.getName());
        }

        TravelFirm travelFirm = new TravelFirm();
        BeanUtils.copyProperties(firmSaveBo, travelFirm);
        travelFirm.setStatus(FirmStatus.ENABLE.code());

        travelFirmService.save(travelFirm);
        return Result.success();
    }

    @Override
    public Result page(Integer page, Integer limit, FirmListBo firmListBo) {
        Page<TravelFirm> initPage = PageUtil.initPage(page, limit);
        QueryWrapper<TravelFirm> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .like(StringUtils.isNotBlank(firmListBo.getPhone()), TravelFirm::getPhone, firmListBo.getPhone())
                .like(StringUtils.isNotBlank(firmListBo.getName()), TravelFirm::getName, firmListBo.getName())
                .like(StringUtils.isNotBlank(firmListBo.getLegalPersonName()), TravelFirm::getLegalPersonName, firmListBo.getLegalPersonName())
                .eq(Objects.nonNull(firmListBo.getStatus()), TravelFirm::getStatus, firmListBo.getStatus())
                .orderByDesc(TravelFirm::getCreateTime);

        Page<TravelFirm> firmPage = travelFirmService.page(initPage, queryWrapper);
        return Result.success(firmPage);
    }

    @Override
    public Result update(FirmUpdateBo firmUpdateBo) {
        if (!checkFirmExistById(firmUpdateBo.getFirmId())) {
            throw new SqxException("企业信息不存在");
        }

        TravelFirm travelFirm = new TravelFirm();
        BeanUtils.copyProperties(firmUpdateBo, travelFirm);
        travelFirm.setStatus(FirmStatus.EXAMINE.code());

        travelFirmService.updateById(travelFirm);
        return Result.success();
    }

    @Override
    public Result updateStatus(FirmUpdateStatusBo firmUpdateStatusBo) {
        if (!checkFirmExistById(firmUpdateStatusBo.getFirmId())) {
            throw new SqxException("企业信息不存在");
        }

        UpdateWrapper<TravelFirm> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(TravelFirm::getFirmId,firmUpdateStatusBo.getFirmId())
                .set(TravelFirm::getStatus, firmUpdateStatusBo.getStatus());

        travelFirmService.update(new TravelFirm(), updateWrapper);
        return Result.success();
    }

    @Override
    public Result examine(FirmExamineBo firmExamineBo) {
        if (!checkFirmExistById(firmExamineBo.getFirmId())) {
            throw new SqxException("企业信息不存在");
        }

        UpdateWrapper<TravelFirm> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(TravelFirm::getFirmId,firmExamineBo.getFirmId())
                .set(TravelFirm::getStatus, firmExamineBo.getStatus())
                .set(TravelFirm::getReason, firmExamineBo.getReason());

        travelFirmService.update(new TravelFirm(), updateWrapper);
        return Result.success();
    }

    @Override
    public Result getInfoByUserId(Long userId) {
        TravelFirm userFirm = getUserFirm(userId);
        if (Objects.isNull(userFirm)) {
            return Result.success();
        }

        // 用户信息
        UserEntity userEntity = userService.getById(userId);

        TravelFirmVo vo = new TravelFirmVo();
        BeanUtils.copyProperties(userFirm, vo);
        vo.setUserEntity(userEntity);
        return Result.success(vo);
    }

    @Override
    public FirmCenterVO firmCenter(Long userId) {
        // 用户信息
        UserEntity userEntity = userService.getById(userId);
        if (Objects.isNull(userEntity)) {
            throw new BizException("用户信息不存在");
        }

        // 团游参加人数
        long tourNum = 0L;
        List<Long> baseInfoIds = travelBaseInfoMapper.getIdsByUserId(userId);
        if (CollectionUtils.isNotEmpty(baseInfoIds)) {
            tourNum = travelApplyInfoService.countTourNum(baseInfoIds);
        }

        // 动态数量
        long talkNum = iTravelTalkService.count(new LambdaQueryWrapper<TravelTalk>()
                .eq(TravelTalk::getUserId, userId)
        );

        // 用户余额
        UserMoney userMoney = iUserMoneyService.getUserMoneyByUserId(userId);

        FirmCenterVO vo = new FirmCenterVO();
        vo.setUsername(userEntity.getUserName());
        vo.setAvatar(userEntity.getAvatar());
        vo.setPublishNum(userEntity.getPublishNum());
        vo.setTalkNum(talkNum);
        vo.setTourNum(tourNum);
        vo.setBalance(userMoney.getMoney());
        vo.setDeposit(userEntity.getDeposit());

        return vo;
    }

    @Override
    public Result updateQrcode(FirmUpdateQrcodeBo firmUpdateQrcodeBo) {
        if (!checkFirmExistById(firmUpdateQrcodeBo.getFirmId())) {
            throw new SqxException("企业信息不存在");
        }

        UpdateWrapper<TravelFirm> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(TravelFirm::getFirmId,firmUpdateQrcodeBo.getFirmId())
                .set(TravelFirm::getQrCode, firmUpdateQrcodeBo.getQrcode());

        travelFirmService.update(new TravelFirm(), updateWrapper);
        return Result.success();
    }

    /**
     * 校验企业信息是否存在
     * @param firmId
     * @return
     */
    private boolean checkFirmExistById(Long firmId) {
        QueryWrapper<TravelFirm> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TravelFirm::getFirmId, firmId);

        return travelFirmService.exists(queryWrapper);
    }

    /**
     * 查询用户是否拥有其他企业
     * @param userId
     * @return
     */
    private TravelFirm getUserFirm(Long userId) {
        QueryWrapper<TravelFirm> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(TravelFirm::getUserId, userId);

        return travelFirmService.getOne(queryWrapper);
    }
}
