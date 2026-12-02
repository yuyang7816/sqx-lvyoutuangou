package com.sqx.travel.sign.record.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.travel.sign.record.domain.bo.*;
import com.sqx.travel.sign.record.domain.vo.CheckInTodayVo;
import com.sqx.travel.sign.record.domain.vo.SignInRecordVo;

/**
 * 签到记录 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-14 16:57:09
 */
public interface SignInRecordService {

    void saveInfo(SignInRecordSaveBo signInRecordSaveBo);

    IPage<SignInRecordVo> pageInfo(SignInRecordPageBo signInRecordPageBo);

    SignInRecordVo info(SignInRecordInfoBo signInRecordInfoBo);

    void updateInfo(SignInRecordUpdateBo signInRecordUpdateBo);

    void delete(SignInRecordInfoBo signInRecordInfoBo);

    void sign(SignInBo signInBo);

    CheckInTodayVo checkInToday(Long userId);
}
