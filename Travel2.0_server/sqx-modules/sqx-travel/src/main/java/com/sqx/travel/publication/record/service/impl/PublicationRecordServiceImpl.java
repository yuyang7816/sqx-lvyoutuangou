package com.sqx.travel.publication.record.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.utils.PageUtil;
import com.sqx.travel.publication.record.db.service.IPublicationRecordService;
import com.sqx.travel.publication.record.domain.bo.PublicationRecordInfoBo;
import com.sqx.travel.publication.record.domain.bo.PublicationRecordPageBo;
import com.sqx.travel.publication.record.domain.bo.PublicationRecordSaveBo;
import com.sqx.travel.publication.record.domain.bo.PublicationRecordUpdateBo;
import com.sqx.travel.publication.record.domain.entity.PublicationRecord;
import com.sqx.travel.publication.record.domain.vo.PublicationRecordVo;
import com.sqx.travel.publication.record.service.PublicationRecordService;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 发布次数明细 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-18 10:35:34
 */
@Service
public class PublicationRecordServiceImpl implements PublicationRecordService {

    @Resource
    private IPublicationRecordService iPublicationRecordService;

    @Override
    public void saveInfo(PublicationRecordSaveBo publicationRecordSaveBo) {
        PublicationRecord publicationRecord = new PublicationRecord();
        BeanUtils.copyProperties(publicationRecordSaveBo, publicationRecord);

        iPublicationRecordService.save(publicationRecord);
    }

    @Override
    public IPage<PublicationRecordVo> pageInfo(PublicationRecordPageBo publicationRecordPageBo) {
        Page<PublicationRecord> initPage = PageUtil.initPage(publicationRecordPageBo.getPage(), publicationRecordPageBo.getLimit());

        QueryWrapper<PublicationRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Objects.nonNull(publicationRecordPageBo.getUserId()), PublicationRecord::getUserId, publicationRecordPageBo.getUserId())
                .orderByDesc(PublicationRecord::getCreateTime);

        IPage<PublicationRecord> iPage = iPublicationRecordService.page(initPage, queryWrapper);
        List<PublicationRecordVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (PublicationRecord record : iPage.getRecords()) {
                PublicationRecordVo vo = new PublicationRecordVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<PublicationRecordVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public PublicationRecordVo info(PublicationRecordInfoBo publicationRecordInfoBo) {
        PublicationRecord publicationRecord = iPublicationRecordService.getById(publicationRecordInfoBo.getId());
        if (Objects.isNull(publicationRecord)) {
            throw new BizException("信息不存在");
        }

        PublicationRecordVo vo = new PublicationRecordVo();
        BeanUtils.copyProperties(publicationRecord, vo);
        return vo;
    }

    @Override
    public void updateInfo(PublicationRecordUpdateBo publicationRecordUpdateBo) {
        PublicationRecord publicationRecord = new PublicationRecord();
        BeanUtils.copyProperties(publicationRecordUpdateBo, publicationRecord);

        iPublicationRecordService.updateById(publicationRecord);
    }

    @Override
    public void delete(PublicationRecordInfoBo publicationRecordInfoBo) {
        iPublicationRecordService.removeById(publicationRecordInfoBo.getId());
    }
}
