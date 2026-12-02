package com.sqx.travel.sign.config.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.utils.PageUtil;
import com.sqx.travel.sign.config.db.service.ISignInConfigService;
import com.sqx.travel.sign.config.domain.bo.SignInConfigInfoBo;
import com.sqx.travel.sign.config.domain.bo.SignInConfigPageBo;
import com.sqx.travel.sign.config.domain.bo.SignInConfigSaveBo;
import com.sqx.travel.sign.config.domain.bo.SignInConfigUpdateBo;
import com.sqx.travel.sign.config.domain.entity.SignInConfig;
import com.sqx.travel.sign.config.domain.vo.SignInConfigVo;
import com.sqx.travel.sign.config.service.SignInConfigService;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * 签到配置 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-14 16:55:57
 */
@Service
public class SignInConfigServiceImpl implements SignInConfigService {

    @Resource
    private ISignInConfigService iSignInConfigService;

    @Override
    public void saveInfo(SignInConfigSaveBo signInConfigSaveBo) {
        SignInConfig signInConfig = new SignInConfig();
        BeanUtils.copyProperties(signInConfigSaveBo, signInConfig);

        iSignInConfigService.save(signInConfig);
    }

    @Override
    public IPage<SignInConfigVo> pageInfo(SignInConfigPageBo signInConfigPageBo) {
        Page<SignInConfig> initPage = PageUtil.initPage(signInConfigPageBo.getPage(), signInConfigPageBo.getLimit());

        QueryWrapper<SignInConfig> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .orderByDesc(SignInConfig::getCreateTime);

        IPage<SignInConfig> iPage = iSignInConfigService.page(initPage, queryWrapper);
        List<SignInConfigVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (SignInConfig record : iPage.getRecords()) {
                SignInConfigVo vo = new SignInConfigVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<SignInConfigVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public SignInConfigVo info(SignInConfigInfoBo signInConfigInfoBo) {
        SignInConfig signInConfig = iSignInConfigService.getById(signInConfigInfoBo.getId());
        if (Objects.isNull(signInConfig)) {
            throw new BizException("信息不存在");
        }

        SignInConfigVo vo = new SignInConfigVo();
        BeanUtils.copyProperties(signInConfig, vo);
        return vo;
    }

    @Override
    public void updateInfo(SignInConfigUpdateBo signInConfigUpdateBo) {
        SignInConfig signInConfig = new SignInConfig();
        BeanUtils.copyProperties(signInConfigUpdateBo, signInConfig);

        iSignInConfigService.updateById(signInConfig);
    }

    @Override
    public void delete(SignInConfigInfoBo signInConfigInfoBo) {
        iSignInConfigService.removeById(signInConfigInfoBo.getId());
    }

    @Override
    public List<SignInConfigVo> listInfo() {
        List<SignInConfig> signInConfigList = iSignInConfigService.list();
        if (CollectionUtils.isEmpty(signInConfigList)) {
            return Collections.emptyList();
        }

        List<SignInConfigVo> voList = new ArrayList<>();
        for (SignInConfig record : signInConfigList) {
            SignInConfigVo vo = new SignInConfigVo();
            BeanUtils.copyProperties(record, vo);
            voList.add(vo);
        }

        return voList;
    }
}
