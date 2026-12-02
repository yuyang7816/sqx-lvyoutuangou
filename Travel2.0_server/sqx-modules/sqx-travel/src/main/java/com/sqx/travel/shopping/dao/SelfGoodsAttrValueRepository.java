package com.sqx.travel.shopping.dao;

import com.sqx.travel.shopping.entity.SelfGoodsAttrValue;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.transaction.annotation.Transactional;

public interface SelfGoodsAttrValueRepository extends Repository<SelfGoodsAttrValue, Long> {

    @Transactional
    @Modifying
    @Query(value = "delete from self_goods_attr_value where goods_id=:goodsId",nativeQuery = true)
    int deleteSelfGoodsAttrValueByGoodsId(Long goodsId);


}