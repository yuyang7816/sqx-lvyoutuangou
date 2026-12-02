package com.sqx.travel.publication.config.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.utils.PageUtil;
import com.sqx.travel.publication.config.db.service.IPublicationConfigService;
import com.sqx.travel.publication.config.domain.bo.PublicationConfigInfoBo;
import com.sqx.travel.publication.config.domain.bo.PublicationConfigPageBo;
import com.sqx.travel.publication.config.domain.bo.PublicationConfigSaveBo;
import com.sqx.travel.publication.config.domain.bo.PublicationConfigUpdateBo;
import com.sqx.travel.publication.config.domain.entity.PublicationConfig;
import com.sqx.travel.publication.config.domain.vo.PublicationConfigVo;
import com.sqx.travel.publication.config.service.PublicationConfigService;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 购买发布次数配置 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-18 10:35:20
 */
@Service
public class PublicationConfigServiceImpl implements PublicationConfigService {

    @Resource
    private IPublicationConfigService iPublicationConfigService;

    @Override
    public void saveInfo(PublicationConfigSaveBo publicationConfigSaveBo) {
        PublicationConfig publicationConfig = new PublicationConfig();
        BeanUtils.copyProperties(publicationConfigSaveBo, publicationConfig);

        iPublicationConfigService.save(publicationConfig);
    }

    @Override
    public IPage<PublicationConfigVo> pageInfo(PublicationConfigPageBo publicationConfigPageBo) {
        Page<PublicationConfig> initPage = PageUtil.initPage(publicationConfigPageBo.getPage(), publicationConfigPageBo.getLimit());

        QueryWrapper<PublicationConfig> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .orderByDesc(PublicationConfig::getCreateTime);

        IPage<PublicationConfig> iPage = iPublicationConfigService.page(initPage, queryWrapper);
        List<PublicationConfigVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (PublicationConfig record : iPage.getRecords()) {
                PublicationConfigVo vo = new PublicationConfigVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<PublicationConfigVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public PublicationConfigVo info(PublicationConfigInfoBo publicationConfigInfoBo) {
        PublicationConfig publicationConfig = iPublicationConfigService.getById(publicationConfigInfoBo.getId());
        if (Objects.isNull(publicationConfig)) {
            throw new BizException("信息不存在");
        }

        PublicationConfigVo vo = new PublicationConfigVo();
        BeanUtils.copyProperties(publicationConfig, vo);
        return vo;
    }

    @Override
    public void updateInfo(PublicationConfigUpdateBo publicationConfigUpdateBo) {
        PublicationConfig publicationConfig = new PublicationConfig();
        BeanUtils.copyProperties(publicationConfigUpdateBo, publicationConfig);

        iPublicationConfigService.updateById(publicationConfig);
    }

    @Override
    public void delete(PublicationConfigInfoBo publicationConfigInfoBo) {
        iPublicationConfigService.removeById(publicationConfigInfoBo.getId());
    }
}
