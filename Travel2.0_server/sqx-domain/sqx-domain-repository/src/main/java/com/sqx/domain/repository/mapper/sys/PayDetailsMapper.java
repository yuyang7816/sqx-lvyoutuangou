package com.sqx.domain.repository.mapper.sys;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.domain.repository.domain.travel.PagePayBo;
import com.sqx.domain.repository.domain.travel.PayDetailsVo;
import com.sqx.domain.repository.domain.travel.RechargeRecordBo;
import com.sqx.domain.repository.domain.travel.RechargeRecordVo;
import com.sqx.domain.repository.entity.sys.PayDetails;
import org.apache.ibatis.annotations.Param;

/**
* @author Administrator
* @description 针对表【pay_details】的数据库操作Mapper
* @createDate 2024-08-09 09:22:33
* @Entity com.sqx.domain.repository.entity.sys.PayDetails
*/
public interface PayDetailsMapper extends BaseMapper<PayDetails> {

    IPage<RechargeRecordVo> rechargeRecord(Page<PayDetails> initPage, @Param("param") RechargeRecordBo rechargeRecordBo);

    IPage<PayDetailsVo> pagePay(Page<PayDetails> initPage, @Param("param") PagePayBo pagePayBo);
}




