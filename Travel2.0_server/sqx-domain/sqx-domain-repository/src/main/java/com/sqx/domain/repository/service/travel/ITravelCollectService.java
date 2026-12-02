package com.sqx.domain.repository.service.travel;

import com.sqx.domain.repository.entity.travel.TravelCollect;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author Administrator
* @description 针对表【travel_collect(我的收藏
)】的数据库操作Service
* @createDate 2024-08-09 16:38:57
*/
public interface ITravelCollectService extends IService<TravelCollect> {

    /**
     * 校验用户是否收藏
     * @param userId
     * @param targetId
     * @param collectType
     * @return
     */
    Boolean checkUserCollect(Long userId, Long targetId, Integer collectType);
}
