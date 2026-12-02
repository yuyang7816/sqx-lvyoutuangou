package com.sqx.domain.repository.mapper.travel;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.domain.repository.domain.travel.ApplyInfoVo;
import com.sqx.domain.repository.domain.travel.ApplysBo;
import com.sqx.domain.repository.entity.travel.TravelApplyInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author Administrator
* @description 针对表【travel_apply_info(报名信息)】的数据库操作Mapper
* @createDate 2024-08-07 16:57:21
* @Entity com.sqx.domain.repository.entity.travel.TravelApplyInfo
*/
public interface TravelApplyInfoMapper extends BaseMapper<TravelApplyInfo> {

    IPage<ApplyInfoVo> applys(Page<TravelApplyInfo> initPage, @Param("param") ApplysBo applysBo);

    long countTourNum(@Param("baseInfoIds") List<Long> baseInfoIds);
}




