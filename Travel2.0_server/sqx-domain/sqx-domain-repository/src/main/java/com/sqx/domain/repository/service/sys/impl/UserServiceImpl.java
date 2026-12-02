package com.sqx.domain.repository.service.sys.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.domain.repository.entity.app.UserEntity;
import com.sqx.domain.repository.mapper.app.UserDao;
import com.sqx.domain.repository.service.sys.IUserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;


/**
 * 用户
 *
 * @author fang
 * @date 2021/2/27
 */

@Service("authUserServiceImpl")
@Slf4j
public class UserServiceImpl extends ServiceImpl<UserDao, UserEntity> implements IUserService {

    @Resource
    private UserDao userDao;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void incrPublicNum(Long userId, Integer num) {
        userDao.incrPublicNum(userId, num);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void decrPublishNum(Long userId, Integer num) {
        userDao.decrPublicNum(userId, num);
    }

    @Override
    public UserEntity getByOpenId(String openid) {
        QueryWrapper<UserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserEntity::getOpenId, openid);

        return this.getOne(queryWrapper);
    }

    @Override
    public UserEntity getByInvitationCode(String superiorInvitationCode) {
        QueryWrapper<UserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserEntity::getInvitationCode, superiorInvitationCode);

        return this.getOne(queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void incrDeposit(Long userId, BigDecimal amount) {
        this.baseMapper.incrDeposit(userId, amount);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void decrDeposit(Long userId, BigDecimal amount) {
        this.baseMapper.decrDeposit(userId, amount);
    }
}
