package com.sqx.travel.shopping.dao;

import com.sqx.travel.shopping.entity.GoodsType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GoodsTypeJpaRepository extends JpaRepository<GoodsType, Long> {

}
