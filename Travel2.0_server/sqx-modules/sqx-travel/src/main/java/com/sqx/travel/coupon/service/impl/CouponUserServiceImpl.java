package com.sqx.travel.coupon.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.utils.PageUtil;
import com.sqx.domain.repository.domain.travel.CouponUserListBo;
import com.sqx.domain.repository.domain.travel.TbCouponUserVo;
import com.sqx.domain.repository.entity.travel.TbCoupon;
import com.sqx.domain.repository.entity.travel.TbCouponUser;
import com.sqx.domain.repository.mapper.travel.TbCouponUserMapper;
import com.sqx.domain.repository.service.travel.ITbCouponService;
import com.sqx.domain.repository.service.travel.ITbCouponUserService;
import com.sqx.travel.coupon.service.CouponUserService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;

/**
 * @author chengming
 * @since 2024/8/13
 */
@Service
public class CouponUserServiceImpl implements CouponUserService {
    @Resource
    private ITbCouponUserService couponUserService;
    @Resource
    private ITbCouponService couponService;
    @Resource
    private TbCouponUserMapper couponUserMapper;

    @Override
    public Result list(Integer page, Integer limit, CouponUserListBo couponUserListBo) {
        Page<TbCouponUser> initPage = PageUtil.initPage(page, limit);
        IPage<TbCouponUserVo> couponUserIPage = couponUserMapper.list(initPage, couponUserListBo);

        return Result.success(couponUserIPage);
    }

    @Override
    public Result getCoupon(Long userId, Long couponId) {
        try {
            TbCoupon tbCoupon = couponService.getById(couponId);
            if (tbCoupon.getCouponNum() > 0) {
                if (tbCoupon.getIsEnable() != 1) {
                    return Result.failed("当前优惠券未启用");
                }
                long num = couponUserService.count(new QueryWrapper<TbCouponUser>()
                        .lambda()
                        .eq(TbCouponUser::getUserId, userId)
                        .eq(TbCouponUser::getCouponId, tbCoupon.getCouponId())
                );
                if (tbCoupon.getMaxReceive() != 0) {
                    if (tbCoupon.getMaxReceive() <= num) {
                        return Result.failed("您已领取过!");
                    }
                }

                giveCoupon(tbCoupon, userId);
                tbCoupon.setCouponNum(tbCoupon.getCouponNum() - 1);
                couponService.updateById(tbCoupon);
                return Result.success();
            } else {
                return Result.failed("当前优惠券已被领完!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return Result.failed("领取异常,请重试!");
    }

    /**
     * 赠送优惠券计算
     *
     * @param tbCoupon
     * @param userId
     */
    public void giveCoupon(TbCoupon tbCoupon, Long userId) {
        TbCouponUser couponUser = new TbCouponUser();
        //copy对象
        BeanUtils.copyProperties(tbCoupon, couponUser);
        couponUser.setUserId(userId);
        couponUser.setCreateTime(LocalDateTime.now());
        //是否是永久有效
        if (tbCoupon.getValidDays() != null && Integer.parseInt(tbCoupon.getValidDays()) != 0) {
            //如果不是永久
            LocalDateTime expirationTime = LocalDateTime.now().plusDays(Long.parseLong(tbCoupon.getValidDays()));
            couponUser.setExpirationTime(expirationTime);
            couponUser.setValidDays(tbCoupon.getValidDays());
        } else {
            couponUser.setValidDays(String.valueOf(0));
        }
        couponUser.setStatus(0);
        couponUserService.save(couponUser);
    }
}
