package com.sqx.travel.policy.db.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.core.exception.BizException;
import com.sqx.travel.policy.db.mapper.BreachPolicyMapper;
import com.sqx.travel.policy.db.service.IBreachPolicyService;
import com.sqx.travel.policy.domain.RuleWithDeadline;
import com.sqx.travel.policy.domain.entity.BreachPolicy;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 违约规则 服务实现类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-12-18 16:07:54
 */
@Service
public class IBreachPolicyServiceImpl extends ServiceImpl<BreachPolicyMapper, BreachPolicy> implements IBreachPolicyService {

    @Override
    public BigDecimal getRate(Integer type, LocalDateTime travelStartTime) {
        List<BreachPolicy> breachPolicies = this.list(new LambdaQueryWrapper<BreachPolicy>()
                .eq(BreachPolicy::getType, type)
        );

        if (CollectionUtils.isEmpty(breachPolicies)) {
            throw new BizException("未配置违约规则");
        }

        LocalDateTime now = LocalDateTime.now();

        // 计算规则截至时间
        List<RuleWithDeadline> candidates = new ArrayList<>();
        for (BreachPolicy breachPolicy : breachPolicies) {
            LocalDateTime deadline;
            if (breachPolicy.getRule() == 1) {
                // 之前：travelStartTime - days + times
                deadline = travelStartTime
                        .minusDays(breachPolicy.getDays())
                        .with(breachPolicy.getTimes());
            } else if (breachPolicy.getRule() == 2) {
                // 之后：travelStartTime + days + times
                deadline = travelStartTime
                        .plusDays(breachPolicy.getDays())
                        .with(breachPolicy.getTimes());
            } else {
                continue; // 忽略无效 rule
            }

            candidates.add(new RuleWithDeadline(deadline, breachPolicy.getAmount()));
        }

        if (CollectionUtils.isEmpty(candidates)) {
            throw new BizException("无有效违约规则");
        }

        candidates.sort((a, b) -> b.getDeadline().compareTo(a.getDeadline()));

        // 找第一个 now >= deadline 的规则
        for (RuleWithDeadline candidate : candidates) {
            if (!now.isBefore(candidate.getDeadline())) {
                return candidate.getAmount();
            }
        }

        // 如果所有 deadline 都还没到, 就没有违约金
        return BigDecimal.ZERO;
    }
}
