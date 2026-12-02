package com.sqx.travel.bannerTour.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.core.domain.Result;
import com.sqx.travel.bannerTour.domain.bo.BannerTourInfoBo;
import com.sqx.travel.bannerTour.domain.bo.BannerTourPageBo;
import com.sqx.travel.bannerTour.domain.bo.BannerTourSaveBo;
import com.sqx.travel.bannerTour.domain.bo.BannerTourUpdateBo;
import com.sqx.travel.bannerTour.domain.vo.BannerTourVo;
import com.sqx.travel.bannerTour.service.BannerTourService;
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
 * banner旅游关联表 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-01-06 15:46:33
 */
@Tag(name = "管理端-banner旅游关联表", description = "管理端-banner旅游关联表")
@RestController
@RequestMapping("/admin/bannerTour")
public class AdminBannerTourController {

    @Resource
    private BannerTourService bannerTourService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated BannerTourSaveBo bannerTourSaveBo) {
        bannerTourService.saveInfo(bannerTourSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = BannerTourVo.class)))
    @PostMapping("page")
    public Result<IPage<BannerTourVo>> page(@RequestBody @Validated BannerTourPageBo bannerTourPageBo) {
        IPage<BannerTourVo> voIPage = bannerTourService.pageInfo(bannerTourPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = BannerTourVo.class)))
    @PostMapping("info")
    public Result<BannerTourVo> info(@RequestBody @Validated BannerTourInfoBo bannerTourInfoBo) {
        BannerTourVo vo = bannerTourService.info(bannerTourInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated BannerTourUpdateBo bannerTourUpdateBo) {
        bannerTourService.updateInfo(bannerTourUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated BannerTourInfoBo bannerTourInfoBo) {
        bannerTourService.delete(bannerTourInfoBo);
        return Result.success();
    }
}
