package com.sqx.domain.repository.service.travel;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.domain.repository.domain.travel.CouponListBo;
import com.sqx.domain.repository.domain.travel.CouponVo;
import com.sqx.domain.repository.entity.travel.TbCoupon;

/**
* @author Administrator
* @description 针对表【tb_coupon】的数据库操作Service
* @createDate 2024-08-13 13:32:33
*/
public interface ITbCouponService extends IService<TbCoupon> {

    IPage<CouponVo> couponList(Page<CouponVo> initPage, CouponListBo couponListBo);
}
