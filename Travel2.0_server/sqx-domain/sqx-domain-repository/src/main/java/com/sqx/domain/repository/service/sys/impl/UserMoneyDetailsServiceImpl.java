package com.sqx.domain.repository.service.sys.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.domain.repository.entity.app.UserMoneyDetails;
import com.sqx.domain.repository.mapper.app.UserMoneyDetailsDao;
import com.sqx.domain.repository.service.sys.IUserMoneyDetailsService;
import org.springframework.stereotype.Service;

/**
 * @author chengming
 * @since 2024/8/8
 */
@Service
public class UserMoneyDetailsServiceImpl extends ServiceImpl<UserMoneyDetailsDao, UserMoneyDetails> implements IUserMoneyDetailsService {
}
