package com.sqx.travel.demand.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.travel.demand.domain.bo.TravelDemandInfoBo;
import com.sqx.travel.demand.domain.bo.TravelDemandPageBo;
import com.sqx.travel.demand.domain.bo.TravelDemandSaveBo;
import com.sqx.travel.demand.domain.bo.TravelDemandUpdateBo;
import com.sqx.travel.demand.domain.vo.TravelDemandVo;

/**
 * 用户路线需求 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-07 15:48:42
 */
public interface TravelDemandService {

    void saveInfo(TravelDemandSaveBo travelDemandSaveBo);

    IPage<TravelDemandVo> pageInfo(TravelDemandPageBo travelDemandPageBo);

    TravelDemandVo info(TravelDemandInfoBo travelDemandInfoBo);

    void updateInfo(TravelDemandUpdateBo travelDemandUpdateBo);

    void delete(TravelDemandInfoBo travelDemandInfoBo);
}
