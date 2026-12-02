package com.sqx.domain.repository.service.travel.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.domain.repository.entity.travel.TravelApplyInfo;
import com.sqx.domain.repository.service.travel.ITravelApplyInfoService;
import com.sqx.domain.repository.mapper.travel.TravelApplyInfoMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author Administrator
* @description 针对表【travel_apply_info(报名信息)】的数据库操作Service实现
* @createDate 2024-08-07 16:57:21
*/
@Service
public class ITravelApplyInfoServiceImpl extends ServiceImpl<TravelApplyInfoMapper, TravelApplyInfo>
    implements ITravelApplyInfoService {

    @Override
    public long countTourNum(List<Long> baseInfoIds) {
        return this.baseMapper.countTourNum(baseInfoIds);
    }
}




