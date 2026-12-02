package com.sqx.domain.repository.service.travel.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.domain.repository.entity.travel.VerifyCode;
import com.sqx.domain.repository.mapper.travel.VerifyCodeMapper;
import com.sqx.domain.repository.service.travel.IVerifyCodeService;
import org.springframework.stereotype.Service;

/**
 * 验证码 服务实现类
 *
 * @author sqx
 * @since 2025-04-22 15:31:50
 */
@Service
public class IVerifyCodeServiceImpl extends ServiceImpl<VerifyCodeMapper, VerifyCode> implements IVerifyCodeService {

}
