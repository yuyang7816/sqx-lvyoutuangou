package com.sqx.travel.tour.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.core.domain.Result;
import com.sqx.domain.repository.domain.travel.BaseInfoApplyListBo;
import com.sqx.domain.repository.domain.travel.BaseInfoApplyListVo;
import com.sqx.domain.repository.domain.travel.UnRefPageBo;
import com.sqx.travel.tour.domain.bo.*;

/**
 * @author chengming
 * @since 2024/8/6
 */
public interface TravelBaseInfoService {
    Result save(TravelBaseInfoSaveBo travelBaseInfoSaveBo);

    Result page(Integer page, Integer limit, TravelBaseInfoListBo travelBaseInfoListBo);

    Result info(Long userId, Long baseInfoId);

    Result update(TravelBaseInfoUpdateBo travelBaseInfoUpdateBo);

    Result delete(Long baseInfoId);

    Result destination(DestinationBo destinationBo);

    Result classify(TravelBaseInfoClassifyBo travelBaseInfoClassifyBo);

    Result overseaType(TravelBaseInfoOverseaTypeBo travelBaseInfoOverseaTypeBo);

    Result unRefPage(UnRefPageBo unRefPageBo);

    Result<IPage<BaseInfoApplyListVo>> applyList(BaseInfoApplyListBo baseInfoApplyListBo);

    Result exportApplyList(BaseInfoApplyListBo baseInfoApplyListBo);

    Result adminSave(TravelBaseInfoAdminSaveBo travelBaseInfoAdminSaveBo);

    Result updateStatus(UpdateBaseInfoStatusBo updateBaseInfoStatusBo);
}
