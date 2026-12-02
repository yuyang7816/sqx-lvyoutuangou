package com.sqx.travel.map.service;

import com.sqx.travel.map.domain.vo.AddressVo;

/**
 * @author chengming
 * @since 2025/7/22
 */
public interface MapService {
    AddressVo getByLatAndLng(String lat, String lng);
}
