package com.sqx.travel.shopping.dao;

import com.sqx.travel.shopping.entity.SelfGoodsAttr;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.transaction.annotation.Transactional;

public interface SelfGoodsAttrRepository extends Repository<SelfGoodsAttr, Long> {

    @Transactional
    @Modifying
    @Query(value = "delete from self_goods_attr where goods_id=:goodsId",nativeQuery = true)
    int deleteSelfGoodsAttrByGoodsId(Long goodsId);


}