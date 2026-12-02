package com.sqx.travel.points.task.controller;

import com.sqx.auth.app.annotation.Login;
import com.sqx.common.core.domain.Result;
import com.sqx.travel.points.task.domain.vo.PointsTaskVo;
import com.sqx.travel.points.task.service.PointsTaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * 积分任务 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-23 10:10:36
 */
@Tag(name = "用户端-积分任务", description = "用户端-积分任务")
@RestController
@RequestMapping("/app/pointsTask")
public class AppPointsTaskController {

    @Resource
    private PointsTaskService pointsTaskService;

    /**
     * 列表
     */
    @Login
    @Operation(summary = "任务列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = PointsTaskVo.class)))
    @PostMapping("userTaskList")
    public Result<List<PointsTaskVo>> userTaskList(@RequestAttribute Long userId) {
        List<PointsTaskVo> voList = pointsTaskService.userTaskList(userId);
        return Result.success(voList);
    }

    @Operation(summary = "完成任务")
    @PostMapping("completedTask")
    public Result<Void> completedTask(Long userId, Long taskId) {
        pointsTaskService.completedTask(userId, taskId);
        return Result.success();
    }
}
