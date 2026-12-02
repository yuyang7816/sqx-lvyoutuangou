package com.sqx.travel.sign.record.db.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.travel.sign.record.domain.bo.SignInRecordPageBo;
import com.sqx.travel.sign.record.domain.entity.SignInRecord;
import com.sqx.travel.sign.record.domain.vo.SignInRecordVo;

/**
 * <p>
 * 签到记录 服务类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-14 16:57:09
 */
public interface ISignInRecordService extends IService<SignInRecord> {

    IPage<SignInRecordVo> pageInfo(Page<SignInRecord> initPage, SignInRecordPageBo signInRecordPageBo);
}
