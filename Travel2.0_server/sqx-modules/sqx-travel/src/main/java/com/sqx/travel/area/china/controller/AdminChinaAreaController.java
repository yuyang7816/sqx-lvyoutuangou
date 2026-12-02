package com.sqx.travel.area.china.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.core.domain.Result;
import com.sqx.travel.area.china.domain.bo.*;
import com.sqx.travel.area.china.domain.vo.ChinaAreaVo;
import com.sqx.travel.area.china.service.ChinaAreaService;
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
 * 中国行政地区表 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-25 10:31:16
 */
@Tag(name = "管理端-中国行政地区表", description = "管理端-中国行政地区表")
@RestController
@RequestMapping("/admin/chinaArea")
public class AdminChinaAreaController {

    @Resource
    private ChinaAreaService chinaAreaService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated ChinaAreaSaveBo chinaAreaSaveBo) {
        chinaAreaService.saveInfo(chinaAreaSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = ChinaAreaVo.class)))
    @PostMapping("page")
    public Result<IPage<ChinaAreaVo>> page(@RequestBody @Validated ChinaAreaPageBo chinaAreaPageBo) {
        IPage<ChinaAreaVo> voIPage = chinaAreaService.pageInfo(chinaAreaPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = ChinaAreaVo.class)))
    @PostMapping("info")
    public Result<ChinaAreaVo> info(@RequestBody @Validated ChinaAreaInfoBo chinaAreaInfoBo) {
        ChinaAreaVo vo = chinaAreaService.info(chinaAreaInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated ChinaAreaUpdateBo chinaAreaUpdateBo) {
        chinaAreaService.updateInfo(chinaAreaUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated ChinaAreaInfoBo chinaAreaInfoBo) {
        chinaAreaService.delete(chinaAreaInfoBo);
        return Result.success();
    }

    @Operation(summary = "上传相册图")
    @PostMapping("addAlbum")
    public Result<Void> addAlbum(AddAlbumBo addAlbumBo) {
        chinaAreaService.addAlbum(addAlbumBo);
        return Result.success();
    }
}
