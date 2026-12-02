package com.sqx.travel.shopping.dao;

import com.sqx.travel.shopping.entity.Adverti;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdvertJpaRepository extends JpaRepository<Adverti, Long> {

}
