package com.sqx.domain.repository.service.travel;

import com.sqx.domain.repository.entity.travel.TravelApplyInfo;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author Administrator
* @description 针对表【travel_apply_info(报名信息)】的数据库操作Service
* @createDate 2024-08-07 16:57:21
*/
public interface ITravelApplyInfoService extends IService<TravelApplyInfo> {

    long countTourNum(List<Long> baseInfoIds);
}
