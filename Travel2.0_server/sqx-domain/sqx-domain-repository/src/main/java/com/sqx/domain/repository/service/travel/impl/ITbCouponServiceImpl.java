package com.sqx.domain.repository.service.travel.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.domain.repository.domain.travel.CouponListBo;
import com.sqx.domain.repository.domain.travel.CouponVo;
import com.sqx.domain.repository.entity.travel.TbCoupon;
import com.sqx.domain.repository.service.travel.ITbCouponService;
import com.sqx.domain.repository.mapper.travel.TbCouponMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
* @author Administrator
* @description 针对表【tb_coupon】的数据库操作Service实现
* @createDate 2024-08-13 13:32:33
*/
@Service
public class ITbCouponServiceImpl extends ServiceImpl<TbCouponMapper, TbCoupon>
    implements ITbCouponService {

    @Resource
    private TbCouponMapper tbCouponMapper;

    @Override
    public IPage<CouponVo> couponList(Page<CouponVo> initPage, CouponListBo couponListBo) {
        return tbCouponMapper.couponList(initPage, couponListBo);
    }
}




