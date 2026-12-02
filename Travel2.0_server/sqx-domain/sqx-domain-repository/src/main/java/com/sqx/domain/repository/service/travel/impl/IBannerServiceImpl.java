package com.sqx.domain.repository.service.travel.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.domain.repository.entity.travel.Banner;
import com.sqx.domain.repository.mapper.travel.BannerMapper;
import com.sqx.domain.repository.service.travel.IBannerService;
import org.springframework.stereotype.Service;

/**
 * banner 服务实现类
 *
 * @author sqx
 * @since 2025-05-16 13:49:04
 */
@Service
public class IBannerServiceImpl extends ServiceImpl<BannerMapper, Banner> implements IBannerService {
}
