package com.sqx.travel.policy.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.travel.policy.domain.bo.BreachPolicyInfoBo;
import com.sqx.travel.policy.domain.bo.BreachPolicyPageBo;
import com.sqx.travel.policy.domain.bo.BreachPolicySaveBo;
import com.sqx.travel.policy.domain.bo.BreachPolicyUpdateBo;
import com.sqx.travel.policy.domain.vo.BreachPolicyVo;

import java.math.BigDecimal;
import java.util.List;

/**
 * 违约规则 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-12-18 16:07:54
 */
public interface BreachPolicyService {

    void saveInfo(BreachPolicySaveBo breachPolicySaveBo);

    IPage<BreachPolicyVo> pageInfo(BreachPolicyPageBo breachPolicyPageBo);

    BreachPolicyVo info(BreachPolicyInfoBo breachPolicyInfoBo);

    void updateInfo(BreachPolicyUpdateBo breachPolicyUpdateBo);

    void delete(BreachPolicyInfoBo breachPolicyInfoBo);

    List<BreachPolicyVo> listInfo(Integer type);

    BigDecimal getRate(Integer type, String travelStartTime);
}
