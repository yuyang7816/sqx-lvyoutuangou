package com.sqx.travel.demand.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.travel.demand.domain.vo.TravelDemandVo;
import com.sqx.travel.demand.domain.bo.TravelDemandInfoBo;
import com.sqx.travel.demand.domain.bo.TravelDemandPageBo;
import com.sqx.travel.demand.domain.bo.TravelDemandSaveBo;
import com.sqx.travel.demand.domain.bo.TravelDemandUpdateBo;
import com.sqx.travel.demand.service.TravelDemandService;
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
 * 用户路线需求 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-07 15:48:42
 */
@Tag(name = "管理端-用户路线需求", description = "管理端-用户路线需求")
@RestController
@RequestMapping("/admin/travelDemand")
public class AdminTravelDemandController {

    @Resource
    private TravelDemandService travelDemandService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated TravelDemandSaveBo travelDemandSaveBo) {
        travelDemandService.saveInfo(travelDemandSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = TravelDemandVo.class)))
    @PostMapping("page")
    public Result<IPage<TravelDemandVo>> page(@RequestBody @Validated TravelDemandPageBo travelDemandPageBo) {
        IPage<TravelDemandVo> voIPage = travelDemandService.pageInfo(travelDemandPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = TravelDemandVo.class)))
    @PostMapping("info")
    public Result<TravelDemandVo> info(@RequestBody @Validated TravelDemandInfoBo travelDemandInfoBo) {
        TravelDemandVo vo = travelDemandService.info(travelDemandInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated TravelDemandUpdateBo travelDemandUpdateBo) {
        travelDemandService.updateInfo(travelDemandUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated TravelDemandInfoBo travelDemandInfoBo) {
        travelDemandService.delete(travelDemandInfoBo);
        return Result.success();
    }
}
