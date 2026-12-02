package com.sqx.travel.sign.record.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.utils.PageUtil;
import com.sqx.domain.repository.mapper.app.UserDao;
import com.sqx.domain.repository.service.travel.IUserPointsDetailService;
import com.sqx.travel.sign.config.db.service.ISignInConfigService;
import com.sqx.travel.sign.config.domain.entity.SignInConfig;
import com.sqx.travel.sign.record.db.service.ISignInRecordService;
import com.sqx.travel.sign.record.domain.bo.*;
import com.sqx.travel.sign.record.domain.entity.SignInRecord;
import com.sqx.travel.sign.record.domain.vo.CheckInTodayVo;
import com.sqx.travel.sign.record.domain.vo.SignInRecordVo;
import com.sqx.travel.sign.record.service.SignInRecordService;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

/**
 * 签到记录 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-14 16:57:09
 */
@Service
public class SignInRecordServiceImpl implements SignInRecordService {

    @Resource
    private ISignInRecordService iSignInRecordService;
    @Resource
    private ISignInConfigService iSignInConfigService;
    @Resource
    private UserDao userDao;
    @Resource
    private IUserPointsDetailService iUserPointsDetailService;

    @Override
    public void saveInfo(SignInRecordSaveBo signInRecordSaveBo) {
        SignInRecord signInRecord = new SignInRecord();
        BeanUtils.copyProperties(signInRecordSaveBo, signInRecord);

        iSignInRecordService.save(signInRecord);
    }

    @Override
    public IPage<SignInRecordVo> pageInfo(SignInRecordPageBo signInRecordPageBo) {
        Page<SignInRecord> initPage = PageUtil.initPage(signInRecordPageBo.getPage(), signInRecordPageBo.getLimit());

        IPage<SignInRecordVo> voIPage = iSignInRecordService.pageInfo(initPage, signInRecordPageBo);
        return voIPage;
    }

    @Override
    public SignInRecordVo info(SignInRecordInfoBo signInRecordInfoBo) {
        SignInRecord signInRecord = iSignInRecordService.getById(signInRecordInfoBo.getId());
        if (Objects.isNull(signInRecord)) {
            throw new BizException("信息不存在");
        }

        SignInRecordVo vo = new SignInRecordVo();
        BeanUtils.copyProperties(signInRecord, vo);
        return vo;
    }

    @Override
    public void updateInfo(SignInRecordUpdateBo signInRecordUpdateBo) {
        SignInRecord signInRecord = new SignInRecord();
        BeanUtils.copyProperties(signInRecordUpdateBo, signInRecord);

        iSignInRecordService.updateById(signInRecord);
    }

    @Override
    public void delete(SignInRecordInfoBo signInRecordInfoBo) {
        iSignInRecordService.removeById(signInRecordInfoBo.getId());
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void sign(SignInBo signInBo) {
        // 获取当前类的代理对象
        SignInRecordServiceImpl currentProxy = (SignInRecordServiceImpl) AopContext.currentProxy();

        // 今日是否已签到
        boolean todaySign = checkTodaySign(signInBo.getUserId());
        if (todaySign) {
            throw new BizException("今日已签到");
        }

        // 连续签到天数
        long consecutiveDays = computeConsecutiveDays(signInBo.getUserId());

        // 保存签到记录
        currentProxy.saveSignInRecord(signInBo.getUserId(), consecutiveDays);

        // 更新用户奖励
        currentProxy.incrUserPoints(signInBo.getUserId(), consecutiveDays);
    }

    @Override
    public CheckInTodayVo checkInToday(Long userId) {
        Boolean signToday = checkUserSignToday(userId);
        Long consecutiveDays = getUserConsecutiveDays(signToday, userId);

        CheckInTodayVo vo = new CheckInTodayVo();
        vo.setIsSign(signToday);
        vo.setConsecutiveDays(consecutiveDays);
        return vo;
    }

    private Long getUserConsecutiveDays(Boolean signToday, Long userId) {
        LocalDate searchDate = signToday ? LocalDate.now() : LocalDate.now().minusDays(1);
        SignInRecord signRecord = iSignInRecordService.getOne(new LambdaQueryWrapper<SignInRecord>()
                .eq(SignInRecord::getUserId, userId)
                .eq(SignInRecord::getSignTime, searchDate)
        );

        Long consecutiveDays = 0L;
        if (Objects.nonNull(signRecord)) {
            consecutiveDays = signRecord.getConsecutiveDays();
        }

        return consecutiveDays;
    }

    private Boolean checkUserSignToday(Long userId) {
        return iSignInRecordService.exists(new LambdaQueryWrapper<SignInRecord>()
                .eq(SignInRecord::getUserId, userId)
                .eq(SignInRecord::getSignTime, LocalDate.now())
        );
    }

    /**
     * 更新用户奖励
     * @param userId 用户id
     * @param consecutiveDays 连续签到天数
     */
    @Transactional(rollbackFor = Exception.class)
    public void incrUserPoints(Long userId, long consecutiveDays) {
        SignInConfig signInConfig = iSignInConfigService.getOne(new LambdaQueryWrapper<SignInConfig>()
                .eq(SignInConfig::getDays, consecutiveDays)
        );

        if (Objects.isNull(signInConfig)) {
            throw new BizException("签到配置不存在");
        }

        userDao.incrPoints(userId, signInConfig.getReward());

        // 记录积分明细
        iUserPointsDetailService.saveSignInPoints(userId, signInConfig.getReward());
    }

    /**
     * 保存签到记录
     * @param userId 用户id
     * @param consecutiveDays 连续签到天数
     */
    @Transactional(rollbackFor = Exception.class)
    public void saveSignInRecord(Long userId, long consecutiveDays) {
        SignInRecord signInRecord = new SignInRecord();
        signInRecord.setUserId(userId);
        signInRecord.setConsecutiveDays(consecutiveDays);
        signInRecord.setSignTime(LocalDate.now());

        iSignInRecordService.save(signInRecord);
    }

    /**
     * 计算连续签到天数
     * @param userId 用户id
     * @return 用户本次连续签到天数
     */
    private long computeConsecutiveDays(Long userId) {
        // 签到周期
        long signInCycle = iSignInConfigService.count();

        long consecutiveDays = 0;
        SignInRecord yesterdaySignInRecord = getYesterdaySignInRecord(userId);
        if (Objects.nonNull(yesterdaySignInRecord)) {
            consecutiveDays = yesterdaySignInRecord.getConsecutiveDays();
        }

        // 本次连续签到天数
        return (consecutiveDays % signInCycle) + 1;
    }

    /**
     * 用户昨天的签到记录
     * @param userId 用户id
     * @return
     */
    private SignInRecord getYesterdaySignInRecord(Long userId) {
        QueryWrapper<SignInRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(SignInRecord::getUserId, userId)
                .eq(SignInRecord::getSignTime, LocalDate.now().minusDays(1));

        return iSignInRecordService.getOne(queryWrapper);
    }

    /**
     * 用户今日是否已签到
     * @param userId 用户id
     * @return
     */
    private boolean checkTodaySign(Long userId) {
        QueryWrapper<SignInRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(SignInRecord::getUserId, userId)
                .eq(SignInRecord::getSignTime, LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));

        return iSignInRecordService.exists(queryWrapper);
    }
}
