package com.sqx.travel.points.task.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.core.domain.Result;
import com.sqx.travel.points.task.domain.bo.PointsTaskInfoBo;
import com.sqx.travel.points.task.domain.bo.PointsTaskPageBo;
import com.sqx.travel.points.task.domain.bo.PointsTaskSaveBo;
import com.sqx.travel.points.task.domain.bo.PointsTaskUpdateBo;
import com.sqx.travel.points.task.domain.vo.PointsTaskVo;
import com.sqx.travel.points.task.service.PointsTaskService;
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
 * 积分任务 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-23 10:10:36
 */
@Tag(name = "管理端-积分任务", description = "管理端-积分任务")
@RestController
@RequestMapping("/admin/pointsTask")
public class AdminPointsTaskController {

    @Resource
    private PointsTaskService pointsTaskService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated PointsTaskSaveBo pointsTaskSaveBo) {
        pointsTaskService.saveInfo(pointsTaskSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = PointsTaskVo.class)))
    @PostMapping("page")
    public Result<IPage<PointsTaskVo>> page(@RequestBody @Validated PointsTaskPageBo pointsTaskPageBo) {
        IPage<PointsTaskVo> voIPage = pointsTaskService.pageInfo(pointsTaskPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = PointsTaskVo.class)))
    @PostMapping("info")
    public Result<PointsTaskVo> info(@RequestBody @Validated PointsTaskInfoBo pointsTaskInfoBo) {
        PointsTaskVo vo = pointsTaskService.info(pointsTaskInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated PointsTaskUpdateBo pointsTaskUpdateBo) {
        pointsTaskService.updateInfo(pointsTaskUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated PointsTaskInfoBo pointsTaskInfoBo) {
        pointsTaskService.delete(pointsTaskInfoBo);
        return Result.success();
    }
}
