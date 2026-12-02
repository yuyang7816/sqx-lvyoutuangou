package com.sqx.travel.publication.config.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.travel.publication.config.domain.vo.PublicationConfigVo;
import com.sqx.travel.publication.config.domain.bo.PublicationConfigInfoBo;
import com.sqx.travel.publication.config.domain.bo.PublicationConfigPageBo;
import com.sqx.travel.publication.config.domain.bo.PublicationConfigSaveBo;
import com.sqx.travel.publication.config.domain.bo.PublicationConfigUpdateBo;
import com.sqx.travel.publication.config.service.PublicationConfigService;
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
 * 购买发布次数配置 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-18 10:35:20
 */
@Tag(name = "管理端-购买发布次数配置", description = "管理端-购买发布次数配置")
@RestController
@RequestMapping("/admin/publicationConfig")
public class AdminPublicationConfigController {

    @Resource
    private PublicationConfigService publicationConfigService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated PublicationConfigSaveBo publicationConfigSaveBo) {
        publicationConfigService.saveInfo(publicationConfigSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = PublicationConfigVo.class)))
    @PostMapping("page")
    public Result<IPage<PublicationConfigVo>> page(@RequestBody @Validated PublicationConfigPageBo publicationConfigPageBo) {
        IPage<PublicationConfigVo> voIPage = publicationConfigService.pageInfo(publicationConfigPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = PublicationConfigVo.class)))
    @PostMapping("info")
    public Result<PublicationConfigVo> info(@RequestBody @Validated PublicationConfigInfoBo publicationConfigInfoBo) {
        PublicationConfigVo vo = publicationConfigService.info(publicationConfigInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated PublicationConfigUpdateBo publicationConfigUpdateBo) {
        publicationConfigService.updateInfo(publicationConfigUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated PublicationConfigInfoBo publicationConfigInfoBo) {
        publicationConfigService.delete(publicationConfigInfoBo);
        return Result.success();
    }
}
