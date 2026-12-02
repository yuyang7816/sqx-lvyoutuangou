package com.sqx.travel.policy.db.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.travel.policy.domain.entity.BreachPolicy;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 违约规则 服务类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-12-18 16:07:54
 */
public interface IBreachPolicyService extends IService<BreachPolicy> {

    BigDecimal getRate(Integer type, LocalDateTime travelStartTime);
}
