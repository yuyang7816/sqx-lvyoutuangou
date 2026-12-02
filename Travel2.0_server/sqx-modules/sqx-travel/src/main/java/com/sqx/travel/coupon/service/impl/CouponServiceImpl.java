package com.sqx.travel.coupon.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.SqxException;
import com.sqx.common.core.utils.PageUtil;
import com.sqx.domain.repository.entity.app.UserEntity;
import com.sqx.domain.repository.entity.travel.TbCoupon;
import com.sqx.domain.repository.entity.travel.TbCouponUser;
import com.sqx.domain.repository.service.sys.IUserService;
import com.sqx.domain.repository.service.travel.ITbCouponService;
import com.sqx.domain.repository.service.travel.ITbCouponUserService;
import com.sqx.travel.coupon.domain.bo.CouponGiftBo;
import com.sqx.domain.repository.domain.travel.CouponListBo;
import com.sqx.travel.coupon.domain.bo.CouponSaveBo;
import com.sqx.travel.coupon.domain.bo.CouponUpdateBo;
import com.sqx.domain.repository.domain.travel.CouponVo;
import com.sqx.travel.coupon.enums.CouponStatus;
import com.sqx.travel.coupon.enums.DeleteFlag;
import com.sqx.travel.coupon.service.CouponService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * @author chengming
 * @since 2024/8/13
 */
@Service
public class CouponServiceImpl implements CouponService {
    @Resource
    private ITbCouponService couponService;
    @Resource
    private IUserService userService;
    @Resource
    private ITbCouponUserService couponUserService;

    @Override
    public Result save(CouponSaveBo couponSaveBo) {
        TbCoupon tbCoupon = new TbCoupon();
        BeanUtils.copyProperties(couponSaveBo, tbCoupon);
        tbCoupon.setDeleteFlag(DeleteFlag.NOT_DELETE.code());
        tbCoupon.setIsEnable(CouponStatus.ENABLE.code());
        if (Objects.isNull(couponSaveBo.getMaxReceive())) {
            tbCoupon.setMaxReceive(0);
        }

        couponService.save(tbCoupon);
        return Result.success();
    }

    @Override
    public Result page(Integer page, Integer limit, CouponListBo couponListBo) {
        Page<TbCoupon> initPage = PageUtil.initPage(page, limit);
        QueryWrapper<TbCoupon> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .like(StringUtils.isNotBlank(couponListBo.getCouponName()), TbCoupon::getCouponName, couponListBo.getCouponName())
                .orderByDesc(TbCoupon::getCouponId);

        Page<TbCoupon> couponPage = couponService.page(initPage, queryWrapper);
        return Result.success(couponPage);
    }

    @Override
    public Result info(Long id) {
        TbCoupon tbCoupon = couponService.getById(id);
        if (Objects.isNull(tbCoupon)) {
            throw new SqxException("优惠券信息不存在");
        }

        return Result.success(tbCoupon);
    }

    @Override
    public Result update(CouponUpdateBo couponUpdateBo) {
        TbCoupon tbCoupon = couponService.getById(couponUpdateBo.getCouponId());
        if (Objects.isNull(tbCoupon)) {
            throw new SqxException("优惠券信息不存在");
        }

        BeanUtils.copyProperties(couponUpdateBo, tbCoupon);
        couponService.updateById(tbCoupon);
        return Result.success();
    }

    @Override
    public Result delete(Long id) {
        TbCoupon tbCoupon = couponService.getById(id);
        if (Objects.isNull(tbCoupon)) {
            throw new SqxException("优惠券信息不存在");
        }

        // 一些必要的校验
        // 用户是否有未使用的优惠券
        if (checkUserHasUnusedCoupon(id)) {
            throw new SqxException("此优惠券有用户未使用, 不能删除");
        }

        couponService.removeById(id);
        return Result.success();
    }

    private boolean checkUserHasUnusedCoupon(Long id) {
        QueryWrapper<TbCouponUser> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(TbCouponUser::getCouponId, id)
                .eq(TbCouponUser::getStatus, 0);

        long count = couponUserService.count(queryWrapper);

        return 0 < count;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result gift(CouponGiftBo couponGiftBo) {
        TbCoupon tbCoupon = couponService.getById(couponGiftBo.getCouponId());
        if (Objects.isNull(tbCoupon)) {
            throw new SqxException("优惠券信息不存在");
        }

        UserEntity userInfo = userService.getById(couponGiftBo.getUserId());
        if (Objects.isNull(userInfo)) {
            throw new SqxException("用户信息不存在");
        }

        TbCouponUser couponUser = new TbCouponUser();
        couponUser.setCouponId(tbCoupon.getCouponId());
        couponUser.setUserId(couponGiftBo.getUserId());
        couponUser.setCouponName(tbCoupon.getCouponName());
        couponUser.setCouponPicture(tbCoupon.getCouponPicture());

        // 优惠券过期时间
        LocalDateTime expirationTime = LocalDateTime.now().plusDays(Long.parseLong(tbCoupon.getValidDays()));
        couponUser.setExpirationTime(expirationTime);
        couponUser.setMinMoney(tbCoupon.getMinMoney());
        couponUser.setMoney(tbCoupon.getMoney());
        couponUser.setStatus(0);
        couponUser.setValidDays(tbCoupon.getValidDays());

        couponUserService.save(couponUser);

        // 优惠券数量减1
        CouponServiceImpl currentProxy = (CouponServiceImpl) AopContext.currentProxy();
        currentProxy.decrCouponNum(couponGiftBo.getCouponId());

        return Result.success();
    }

    @Override
    public IPage<CouponVo> couponList(CouponListBo couponListBo) {
        Page<CouponVo> initPage = PageUtil.initPage(couponListBo.getPage(), couponListBo.getLimit());
        IPage<CouponVo> voIPage = couponService.couponList(initPage, couponListBo);

        return voIPage;
    }

    @Transactional(rollbackFor = Exception.class)
    public void decrCouponNum(Long couponId) {
        UpdateWrapper<TbCoupon> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(TbCoupon::getCouponId, couponId)
                .setSql("coupon_num = coupon_num - 1");

        couponService.update(new TbCoupon(), updateWrapper);
    }
}
