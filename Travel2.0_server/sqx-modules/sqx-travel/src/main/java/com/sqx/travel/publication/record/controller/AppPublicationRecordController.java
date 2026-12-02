package com.sqx.travel.publication.record.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.core.domain.Result;
import com.sqx.travel.publication.record.domain.bo.PublicationRecordPageBo;
import com.sqx.travel.publication.record.domain.vo.PublicationRecordVo;
import com.sqx.travel.publication.record.service.PublicationRecordService;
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
 * 发布次数明细 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-18 10:35:34
 */
@Tag(name = "用户端-发布次数明细", description = "用户端-发布次数明细")
@RestController
@RequestMapping("/app/publicationRecord")
public class AppPublicationRecordController {

    @Resource
    private PublicationRecordService publicationRecordService;

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = PublicationRecordVo.class)))
    @PostMapping("page")
    public Result<IPage<PublicationRecordVo>> page(@RequestBody @Validated PublicationRecordPageBo publicationRecordPageBo) {
        IPage<PublicationRecordVo> voIPage = publicationRecordService.pageInfo(publicationRecordPageBo);
        return Result.success(voIPage);
    }
}
