package com.sqx.travel.area.country.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.travel.area.country.domain.vo.CountryAreaVo;
import com.sqx.travel.area.country.domain.bo.CountryAreaInfoBo;
import com.sqx.travel.area.country.domain.bo.CountryAreaPageBo;
import com.sqx.travel.area.country.domain.bo.CountryAreaSaveBo;
import com.sqx.travel.area.country.domain.bo.CountryAreaUpdateBo;
import com.sqx.travel.area.country.service.CountryAreaService;
import com.sqx.common.core.domain.Result;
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

/**
 * 国家表 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-07 14:23:27
 */
@Tag(name = "管理端-国家表", description = "管理端-国家表")
@RestController
@RequestMapping("/admin/countryArea")
public class AdminCountryAreaController {

    @Resource
    private CountryAreaService countryAreaService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated CountryAreaSaveBo countryAreaSaveBo) {
        countryAreaService.saveInfo(countryAreaSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = CountryAreaVo.class)))
    @PostMapping("page")
    public Result<IPage<CountryAreaVo>> page(@RequestBody @Validated CountryAreaPageBo countryAreaPageBo) {
        IPage<CountryAreaVo> voIPage = countryAreaService.pageInfo(countryAreaPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = CountryAreaVo.class)))
    @PostMapping("info")
    public Result<CountryAreaVo> info(@RequestBody @Validated CountryAreaInfoBo countryAreaInfoBo) {
        CountryAreaVo vo = countryAreaService.info(countryAreaInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated CountryAreaUpdateBo countryAreaUpdateBo) {
        countryAreaService.updateInfo(countryAreaUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated CountryAreaInfoBo countryAreaInfoBo) {
        countryAreaService.delete(countryAreaInfoBo);
        return Result.success();
    }
}
