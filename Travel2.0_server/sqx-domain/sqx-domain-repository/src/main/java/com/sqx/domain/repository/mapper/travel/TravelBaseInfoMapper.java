package com.sqx.domain.repository.mapper.travel;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.domain.repository.domain.travel.BaseInfoApplyListBo;
import com.sqx.domain.repository.domain.travel.BaseInfoApplyListVo;
import com.sqx.domain.repository.domain.travel.TravelBaseInfoVo;
import com.sqx.domain.repository.domain.travel.UnRefPageBo;
import com.sqx.domain.repository.entity.travel.TravelBaseInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author Administrator
* @description 针对表【travel_base_info(旅游基本信息)】的数据库操作Mapper
* @createDate 2024-08-06 15:04:08
* @Entity com.sqx.domain.repository.entity.travel.TravelBaseInfo
*/
public interface TravelBaseInfoMapper extends BaseMapper<TravelBaseInfo> {

    List<Long> getIdsByUserId(Long userId);

    void incrView(@Param("baseInfoId") Long baseInfoId, @Param("num") Integer num);

    IPage<TravelBaseInfoVo> overseaPremium(Page<TravelBaseInfoVo> initPage);

    IPage<TravelBaseInfoVo> topRate(Page<TravelBaseInfoVo> initPage);

    IPage<TravelBaseInfoVo> visaExempt(Page<TravelBaseInfoVo> initPage);

    IPage<TravelBaseInfoVo> latest(Page<TravelBaseInfoVo> initPage);

    IPage<TravelBaseInfoVo> domestic(Page<TravelBaseInfoVo> initPage);

    IPage<TravelBaseInfoVo> hot(Page<TravelBaseInfoVo> initPage);

    IPage<TravelBaseInfoVo> oversea(Page<TravelBaseInfoVo> initPage);

    IPage<TravelBaseInfoVo> overseaType(Page<TravelBaseInfoVo> initPage, @Param("type") Integer type);

    IPage<TravelBaseInfoVo> unRefPage(Page<TravelBaseInfoVo> initPage, @Param("param") UnRefPageBo unRefPageBo);

    IPage<BaseInfoApplyListVo.ApplyInfo> applyPage(Page<BaseInfoApplyListVo.ApplyInfo> initPage, @Param("param") BaseInfoApplyListBo baseInfoApplyListBo);

    List<BaseInfoApplyListVo.ApplyInfo> applyList(@Param("param") BaseInfoApplyListBo baseInfoApplyListBo);
}




