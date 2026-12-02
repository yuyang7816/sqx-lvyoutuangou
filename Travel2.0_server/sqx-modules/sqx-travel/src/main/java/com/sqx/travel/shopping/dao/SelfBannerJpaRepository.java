package com.sqx.travel.shopping.dao;

import com.sqx.travel.shopping.entity.SelfBanner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SelfBannerJpaRepository extends JpaRepository<SelfBanner, Long> {

}
