package com.sqx.travel.publication.config.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.core.domain.Result;
import com.sqx.travel.publication.config.domain.bo.PublicationConfigPageBo;
import com.sqx.travel.publication.config.domain.vo.PublicationConfigVo;
import com.sqx.travel.publication.config.service.PublicationConfigService;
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
@Tag(name = "用户端-购买发布次数配置", description = "用户端-购买发布次数配置")
@RestController
@RequestMapping("/app/publicationConfig")
public class AppPublicationConfigController {

    @Resource
    private PublicationConfigService publicationConfigService;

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
}
