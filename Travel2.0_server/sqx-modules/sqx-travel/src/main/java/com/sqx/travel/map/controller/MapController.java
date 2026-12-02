package com.sqx.travel.map.controller;

import com.sqx.common.core.domain.Result;
import com.sqx.travel.map.domain.vo.AddressVo;
import com.sqx.travel.map.service.MapService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2025/7/22
 */
@Tag(name = "地图")
@RestController
@RequestMapping("app/map")
public class MapController {

    @Resource
    private MapService mapService;

    @Operation(summary = "根据经纬度获取地址信息")
    @GetMapping("getByLatAndLng")
    public Result<AddressVo> getByLatAndLng(String lat, String lng) {
        AddressVo vo = mapService.getByLatAndLng(lat, lng);
        return Result.success(vo);
    }
}
