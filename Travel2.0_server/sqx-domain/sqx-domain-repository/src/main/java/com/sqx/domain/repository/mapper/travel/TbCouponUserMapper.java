package com.sqx.domain.repository.mapper.travel;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.domain.repository.domain.travel.CouponUserListBo;
import com.sqx.domain.repository.domain.travel.TbCouponUserVo;
import com.sqx.domain.repository.entity.travel.TbCouponUser;
import org.apache.ibatis.annotations.Param;

/**
* @author Administrator
* @description 针对表【tb_coupon_user】的数据库操作Mapper
* @createDate 2024-08-13 14:31:28
* @Entity com.sqx.domain.repository.entity.travel.TbCouponUser
*/
public interface TbCouponUserMapper extends BaseMapper<TbCouponUser> {

    IPage<TbCouponUserVo> list(Page<TbCouponUser> initPage, @Param("param") CouponUserListBo couponUserListBo);
}




