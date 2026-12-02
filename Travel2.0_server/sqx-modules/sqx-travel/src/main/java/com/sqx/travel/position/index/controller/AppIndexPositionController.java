package com.sqx.travel.position.index.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.core.domain.Result;
import com.sqx.travel.position.index.domain.bo.IndexPositionInfoBo;
import com.sqx.travel.position.index.domain.bo.IndexPositionPageBo;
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
@Tag(name = "用户端-首页位置配置", description = "用户端-首页位置配置")
@RestController
@RequestMapping("/app/indexPosition")
public class AppIndexPositionController {

    @Resource
    private IndexPositionService indexPositionService;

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

    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = IndexPositionVo.class)))
    @PostMapping("info")
    public Result<IndexPositionVo> info(@RequestBody @Validated IndexPositionInfoBo indexPositionInfoBo) {
        IndexPositionVo vo = indexPositionService.info(indexPositionInfoBo);
        return Result.success(vo);
    }
}
