package com.sqx.travel.position.index.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.core.domain.Result;
import com.sqx.travel.position.index.domain.bo.*;
import com.sqx.travel.position.index.domain.vo.IndexPositionVo;
import com.sqx.travel.position.index.service.IndexPositionService;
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
 * 首页位置配置 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-24 13:29:10
 */
@Tag(name = "管理端-首页位置配置", description = "管理端-首页位置配置")
@RestController
@RequestMapping("/admin/indexPosition")
public class AdminIndexPositionController {

    @Resource
    private IndexPositionService indexPositionService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated IndexPositionSaveBo indexPositionSaveBo) {
        indexPositionService.saveInfo(indexPositionSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = IndexPositionVo.class)))
    @PostMapping("page")
    public Result<IPage<IndexPositionVo>> page(@RequestBody @Validated IndexPositionPageBo indexPositionPageBo) {
        IPage<IndexPositionVo> voIPage = indexPositionService.pageInfo(indexPositionPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = IndexPositionVo.class)))
    @PostMapping("info")
    public Result<IndexPositionVo> info(@RequestBody @Validated IndexPositionInfoBo indexPositionInfoBo) {
        IndexPositionVo vo = indexPositionService.info(indexPositionInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated IndexPositionUpdateBo indexPositionUpdateBo) {
        indexPositionService.updateInfo(indexPositionUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated IndexPositionInfoBo indexPositionInfoBo) {
        indexPositionService.delete(indexPositionInfoBo);
        return Result.success();
    }

    @Operation(summary = "关联位置和团游")
    @PostMapping("saveTourAndPosition")
    public Result<Void> saveTourAndPosition(@RequestBody @Validated TourAndPositionSaveBo tourAndPositionSaveBo) {
        indexPositionService.saveTourAndPosition(tourAndPositionSaveBo);
        return Result.success();
    }

    @Operation(summary = "删除位置关联的团游")
    @PostMapping("deleteTourAndPosition")
    public Result<Void> deleteTourAndPosition(@RequestBody @Validated TourAndPositionSaveBo tourAndPositionSaveBo) {
        indexPositionService.deleteTourAndPosition(tourAndPositionSaveBo);
        return Result.success();
    }
}
