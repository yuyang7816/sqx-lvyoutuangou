package com.sqx.travel.area.country.controller;

import com.sqx.common.core.domain.Result;
import com.sqx.travel.area.country.domain.bo.CountryAreaListBo;
import com.sqx.travel.area.country.domain.vo.CountryAreaVo;
import com.sqx.travel.area.country.service.CountryAreaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * 国家表 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-07 14:23:27
 */
@Tag(name = "用户端-国家表", description = "用户端-国家表")
@RestController
@RequestMapping("/app/countryArea")
public class AppCountryAreaController {

    @Resource
    private CountryAreaService countryAreaService;

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = CountryAreaVo.class)))
    @PostMapping("list")
    public Result<List<CountryAreaVo>> list(@RequestBody @Validated CountryAreaListBo countryAreaListBo) {
        List<CountryAreaVo> voList = countryAreaService.list(countryAreaListBo);
        return Result.success(voList);
    }
}
