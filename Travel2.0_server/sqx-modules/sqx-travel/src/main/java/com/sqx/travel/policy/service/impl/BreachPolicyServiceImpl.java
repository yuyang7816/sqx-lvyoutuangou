package com.sqx.travel.policy.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.utils.PageUtil;
import com.sqx.travel.policy.db.service.IBreachPolicyService;
import com.sqx.travel.policy.domain.bo.BreachPolicyInfoBo;
import com.sqx.travel.policy.domain.bo.BreachPolicyPageBo;
import com.sqx.travel.policy.domain.bo.BreachPolicySaveBo;
import com.sqx.travel.policy.domain.bo.BreachPolicyUpdateBo;
import com.sqx.travel.policy.domain.entity.BreachPolicy;
import com.sqx.travel.policy.domain.vo.BreachPolicyVo;
import com.sqx.travel.policy.service.BreachPolicyService;
import com.sqx.travel.utils.DateUtil;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 违约规则 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-12-18 16:07:54
 */
@Service
public class BreachPolicyServiceImpl implements BreachPolicyService {

    @Resource
    private IBreachPolicyService iBreachPolicyService;

    @Override
    public void saveInfo(BreachPolicySaveBo breachPolicySaveBo) {
        BreachPolicy breachPolicy = new BreachPolicy();
        BeanUtils.copyProperties(breachPolicySaveBo, breachPolicy);

        iBreachPolicyService.save(breachPolicy);
    }

    @Override
    public IPage<BreachPolicyVo> pageInfo(BreachPolicyPageBo breachPolicyPageBo) {
        Page<BreachPolicy> initPage = PageUtil.initPage(breachPolicyPageBo.getPage(), breachPolicyPageBo.getLimit());

        QueryWrapper<BreachPolicy> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Objects.nonNull(breachPolicyPageBo.getType()), BreachPolicy::getType, breachPolicyPageBo.getType())
                .orderByDesc(BreachPolicy::getCreateTime);

        IPage<BreachPolicy> iPage = iBreachPolicyService.page(initPage, queryWrapper);
        List<BreachPolicyVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (BreachPolicy record : iPage.getRecords()) {
                BreachPolicyVo vo = new BreachPolicyVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<BreachPolicyVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public BreachPolicyVo info(BreachPolicyInfoBo breachPolicyInfoBo) {
        BreachPolicy breachPolicy = iBreachPolicyService.getById(breachPolicyInfoBo.getId());
        if (Objects.isNull(breachPolicy)) {
            throw new BizException("信息不存在");
        }

        BreachPolicyVo vo = new BreachPolicyVo();
        BeanUtils.copyProperties(breachPolicy, vo);
        return vo;
    }

    @Override
    public void updateInfo(BreachPolicyUpdateBo breachPolicyUpdateBo) {
        BreachPolicy breachPolicy = new BreachPolicy();
        BeanUtils.copyProperties(breachPolicyUpdateBo, breachPolicy);

        iBreachPolicyService.updateById(breachPolicy);
    }

    @Override
    public void delete(BreachPolicyInfoBo breachPolicyInfoBo) {
        iBreachPolicyService.removeById(breachPolicyInfoBo.getId());
    }

    @Override
    public List<BreachPolicyVo> listInfo(Integer type) {
        QueryWrapper<BreachPolicy> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Objects.nonNull(type), BreachPolicy::getType, type)
                .orderByDesc(BreachPolicy::getCreateTime);

        List<BreachPolicy> policyList = iBreachPolicyService.list(queryWrapper);
        List<BreachPolicyVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(policyList)) {
            for (BreachPolicy record : policyList) {
                BreachPolicyVo vo = new BreachPolicyVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        return voList;
    }

    @Override
    public BigDecimal getRate(Integer type, String travelStartTime) {
        LocalDateTime dateTime = DateUtil.parse(travelStartTime);
        return iBreachPolicyService.getRate(type, dateTime);
    }
}
