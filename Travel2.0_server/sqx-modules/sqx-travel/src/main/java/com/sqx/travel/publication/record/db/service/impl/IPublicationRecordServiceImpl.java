package com.sqx.travel.publication.record.db.service.impl;

import com.sqx.travel.publication.record.domain.entity.PublicationRecord;
import com.sqx.travel.publication.record.db.mapper.PublicationRecordMapper;
import com.sqx.travel.publication.record.db.service.IPublicationRecordService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.travel.publication.record.enums.PublicationDirectionEnum;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 发布次数明细 服务实现类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-18 10:35:34
 */
@Service
public class IPublicationRecordServiceImpl extends ServiceImpl<PublicationRecordMapper, PublicationRecord> implements IPublicationRecordService {

    @Override
    public void savePurchase(Long userId, Integer num) {
        PublicationRecord publicationRecord = new PublicationRecord();
        publicationRecord.setUserId(userId);
        publicationRecord.setTitle("购买发布次数");
        publicationRecord.setContent(String.format("购买发布次数:【%d】", num));
        publicationRecord.setNum(num);
        publicationRecord.setDirection(PublicationDirectionEnum.INCR.getCode());

        this.save(publicationRecord);
    }

    @Override
    public void saveTravel(Long publisherId, Long id) {
        PublicationRecord publicationRecord = new PublicationRecord();
        publicationRecord.setUserId(publisherId);
        publicationRecord.setTitle("发布旅游信息");
        publicationRecord.setContent("发布旅游信息，次数-1");
        publicationRecord.setNum(1);
        publicationRecord.setDirection(PublicationDirectionEnum.DECR.getCode());
        publicationRecord.setDataId(id);

        this.save(publicationRecord);
    }
}
