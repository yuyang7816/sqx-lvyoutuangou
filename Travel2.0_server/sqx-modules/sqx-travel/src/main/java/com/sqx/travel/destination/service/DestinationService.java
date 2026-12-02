package com.sqx.travel.destination.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.travel.area.china.domain.bo.AddAlbumBo;
import com.sqx.travel.destination.domain.bo.*;
import com.sqx.travel.destination.domain.vo.DestinationVo;

import java.util.List;

/**
 * 目的地配置 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-13 14:18:56
 */
public interface DestinationService {

    void saveInfo(DestinationSaveBo destinationSaveBo);

    IPage<DestinationVo> pageInfo(DestinationPageBo destinationPageBo);

    DestinationVo info(DestinationInfoBo destinationInfoBo);

    void updateInfo(DestinationUpdateBo destinationUpdateBo);

    void delete(DestinationInfoBo destinationInfoBo);

    void addAlbum(AddAlbumBo addAlbumBo);

    List<DestinationVo> listInfo(DestinationListBo destinationListBo);
}
