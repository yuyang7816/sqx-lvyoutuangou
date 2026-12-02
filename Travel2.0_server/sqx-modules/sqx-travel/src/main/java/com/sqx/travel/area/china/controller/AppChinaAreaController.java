package com.sqx.travel.area.china.controller;

import com.sqx.common.core.domain.Result;
import com.sqx.travel.area.china.domain.bo.ChinaAreaCityBo;
import com.sqx.travel.area.china.domain.vo.ChinaAreaVo;
import com.sqx.travel.area.china.service.ChinaAreaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * 中国行政地区表 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-25 10:31:16
 */
@Tag(name = "用户端-中国行政地区表", description = "用户端-中国行政地区表")
@RestController
@RequestMapping("/app/chinaArea")
public class AppChinaAreaController {

    @Resource
    private ChinaAreaService chinaAreaService;

    /**
     * 城市列表
     */
    @Operation(summary = "城市列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = ChinaAreaVo.class)))
    @PostMapping("city")
    public Result<List<ChinaAreaVo>> city(ChinaAreaCityBo chinaAreaCityBo) {
        List<ChinaAreaVo> voList = chinaAreaService.city(chinaAreaCityBo);
        return Result.success(voList);
    }
}
