package com.sqx.domain.repository.mapper.travel;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.domain.repository.domain.travel.CouponListBo;
import com.sqx.domain.repository.domain.travel.CouponVo;
import com.sqx.domain.repository.entity.travel.TbCoupon;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
* @author Administrator
* @description 针对表【tb_coupon】的数据库操作Mapper
* @createDate 2024-08-13 13:32:33
* @Entity com.sqx.domain.repository.entity.travel.TbCoupon
*/
public interface TbCouponMapper extends BaseMapper<TbCoupon> {

    IPage<CouponVo> couponList(Page<CouponVo> initPage, @Param("param") CouponListBo couponListBo);
}




