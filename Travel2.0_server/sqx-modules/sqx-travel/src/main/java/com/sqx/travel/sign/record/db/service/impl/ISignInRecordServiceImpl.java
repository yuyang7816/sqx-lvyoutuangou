package com.sqx.travel.sign.record.db.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.travel.sign.record.db.mapper.SignInRecordMapper;
import com.sqx.travel.sign.record.db.service.ISignInRecordService;
import com.sqx.travel.sign.record.domain.bo.SignInRecordPageBo;
import com.sqx.travel.sign.record.domain.entity.SignInRecord;
import com.sqx.travel.sign.record.domain.vo.SignInRecordVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 * 签到记录 服务实现类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-14 16:57:09
 */
@Service
public class ISignInRecordServiceImpl extends ServiceImpl<SignInRecordMapper, SignInRecord> implements ISignInRecordService {

    @Resource
    private SignInRecordMapper signInRecordMapper;

    @Override
    public IPage<SignInRecordVo> pageInfo(Page<SignInRecord> initPage, SignInRecordPageBo signInRecordPageBo) {
        return signInRecordMapper.pageInfo(initPage, signInRecordPageBo);
    }
}
