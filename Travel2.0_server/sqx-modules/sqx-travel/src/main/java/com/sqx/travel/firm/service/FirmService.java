package com.sqx.travel.firm.service;

import com.sqx.common.core.domain.Result;
import com.sqx.travel.firm.domain.bo.*;
import com.sqx.travel.firm.domain.vo.FirmCenterVO;

/**
 * @author chengming
 * @since 2024/8/9
 */
public interface FirmService {
    Result save(FirmSaveBo firmSaveBo);

    Result info(Long userId, Long firmId);

    Result saveAdmin(FirmSaveBo firmSaveBo);

    Result page(Integer page, Integer limit, FirmListBo firmListBo);

    Result update(FirmUpdateBo firmUpdateBo);

    Result updateStatus(FirmUpdateStatusBo firmUpdateStatusBo);

    Result examine(FirmExamineBo firmExamineBo);

    Result getInfoByUserId(Long userId);

    FirmCenterVO firmCenter(Long userId);

    Result updateQrcode(FirmUpdateQrcodeBo firmUpdateQrcodeBo);
}
