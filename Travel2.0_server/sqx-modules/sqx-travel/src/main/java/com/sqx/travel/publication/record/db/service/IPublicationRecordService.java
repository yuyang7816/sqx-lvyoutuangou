package com.sqx.travel.publication.record.db.service;

import com.sqx.travel.publication.record.domain.entity.PublicationRecord;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 发布次数明细 服务类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-18 10:35:34
 */
public interface IPublicationRecordService extends IService<PublicationRecord> {

    /**
     * 保存用户购买发布次数记录
     * @param userId 用户id
     * @param num 次数
     */
    void savePurchase(Long userId, Integer num);

    /**
     * 保存发布旅游信息记录
     * @param publisherId 发布者id
     * @param id 旅游信息id
     */
    void saveTravel(Long publisherId, Long id);
}
