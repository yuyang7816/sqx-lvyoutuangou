package com.sqx.travel.publication.record.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.travel.publication.record.domain.bo.PublicationRecordInfoBo;
import com.sqx.travel.publication.record.domain.bo.PublicationRecordPageBo;
import com.sqx.travel.publication.record.domain.bo.PublicationRecordSaveBo;
import com.sqx.travel.publication.record.domain.bo.PublicationRecordUpdateBo;
import com.sqx.travel.publication.record.domain.vo.PublicationRecordVo;

/**
 * 发布次数明细 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-18 10:35:34
 */
public interface PublicationRecordService {

    void saveInfo(PublicationRecordSaveBo publicationRecordSaveBo);

    IPage<PublicationRecordVo> pageInfo(PublicationRecordPageBo publicationRecordPageBo);

    PublicationRecordVo info(PublicationRecordInfoBo publicationRecordInfoBo);

    void updateInfo(PublicationRecordUpdateBo publicationRecordUpdateBo);

    void delete(PublicationRecordInfoBo publicationRecordInfoBo);
}
