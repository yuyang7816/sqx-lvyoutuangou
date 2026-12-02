package com.sqx.travel.publication.config.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.travel.publication.config.domain.bo.PublicationConfigInfoBo;
import com.sqx.travel.publication.config.domain.bo.PublicationConfigPageBo;
import com.sqx.travel.publication.config.domain.bo.PublicationConfigSaveBo;
import com.sqx.travel.publication.config.domain.bo.PublicationConfigUpdateBo;
import com.sqx.travel.publication.config.domain.vo.PublicationConfigVo;

/**
 * 购买发布次数配置 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-18 10:35:20
 */
public interface PublicationConfigService {

    void saveInfo(PublicationConfigSaveBo publicationConfigSaveBo);

    IPage<PublicationConfigVo> pageInfo(PublicationConfigPageBo publicationConfigPageBo);

    PublicationConfigVo info(PublicationConfigInfoBo publicationConfigInfoBo);

    void updateInfo(PublicationConfigUpdateBo publicationConfigUpdateBo);

    void delete(PublicationConfigInfoBo publicationConfigInfoBo);
}
