package com.sqx.domain.repository.service.sys;


import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.domain.repository.entity.app.UserEntity;

import java.math.BigDecimal;

/**
 * 用户
 *
 * @author fang
 * @date 2021/2/27
 */
public interface IUserService extends IService<UserEntity> {

    void incrPublicNum(Long userId, Integer num);

    void decrPublishNum(Long userId, Integer num);

    UserEntity getByOpenId(String openid);

    UserEntity getByInvitationCode(String superiorInvitationCode);

    void incrDeposit(Long userId, BigDecimal amount);

    void decrDeposit(Long userId, BigDecimal amount);
}
