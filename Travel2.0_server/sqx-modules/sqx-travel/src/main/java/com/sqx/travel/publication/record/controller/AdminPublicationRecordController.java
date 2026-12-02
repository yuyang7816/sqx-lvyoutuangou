package com.sqx.travel.publication.record.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.travel.publication.record.domain.vo.PublicationRecordVo;
import com.sqx.travel.publication.record.domain.bo.PublicationRecordInfoBo;
import com.sqx.travel.publication.record.domain.bo.PublicationRecordPageBo;
import com.sqx.travel.publication.record.domain.bo.PublicationRecordSaveBo;
import com.sqx.travel.publication.record.domain.bo.PublicationRecordUpdateBo;
import com.sqx.travel.publication.record.service.PublicationRecordService;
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
 * 发布次数明细 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-18 10:35:34
 */
@Tag(name = "管理端-发布次数明细", description = "管理端-发布次数明细")
@RestController
@RequestMapping("/admin/publicationRecord")
public class AdminPublicationRecordController {

    @Resource
    private PublicationRecordService publicationRecordService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated PublicationRecordSaveBo publicationRecordSaveBo) {
        publicationRecordService.saveInfo(publicationRecordSaveBo);
        return Result.success();
    }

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

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = PublicationRecordVo.class)))
    @PostMapping("info")
    public Result<PublicationRecordVo> info(@RequestBody @Validated PublicationRecordInfoBo publicationRecordInfoBo) {
        PublicationRecordVo vo = publicationRecordService.info(publicationRecordInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated PublicationRecordUpdateBo publicationRecordUpdateBo) {
        publicationRecordService.updateInfo(publicationRecordUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated PublicationRecordInfoBo publicationRecordInfoBo) {
        publicationRecordService.delete(publicationRecordInfoBo);
        return Result.success();
    }
}
