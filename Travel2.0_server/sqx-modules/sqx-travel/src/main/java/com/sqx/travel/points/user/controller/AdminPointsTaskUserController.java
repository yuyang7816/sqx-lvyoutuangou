package com.sqx.travel.points.user.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.core.domain.Result;
import com.sqx.travel.points.user.domain.bo.PointsTaskUserInfoBo;
import com.sqx.travel.points.user.domain.bo.PointsTaskUserPageBo;
import com.sqx.travel.points.user.domain.bo.PointsTaskUserSaveBo;
import com.sqx.travel.points.user.domain.bo.PointsTaskUserUpdateBo;
import com.sqx.travel.points.user.domain.vo.PointsTaskUserVo;
import com.sqx.travel.points.user.service.PointsTaskUserService;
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
 * 用户完成积分任务记录 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-23 10:11:01
 */
@Tag(name = "管理端-用户完成积分任务记录", description = "管理端-用户完成积分任务记录")
@RestController
@RequestMapping("/admin/pointsTaskUser")
public class AdminPointsTaskUserController {

    @Resource
    private PointsTaskUserService pointsTaskUserService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated PointsTaskUserSaveBo pointsTaskUserSaveBo) {
        pointsTaskUserService.saveInfo(pointsTaskUserSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = PointsTaskUserVo.class)))
    @PostMapping("page")
    public Result<IPage<PointsTaskUserVo>> page(@RequestBody @Validated PointsTaskUserPageBo pointsTaskUserPageBo) {
        IPage<PointsTaskUserVo> voIPage = pointsTaskUserService.pageInfo(pointsTaskUserPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = PointsTaskUserVo.class)))
    @PostMapping("info")
    public Result<PointsTaskUserVo> info(@RequestBody @Validated PointsTaskUserInfoBo pointsTaskUserInfoBo) {
        PointsTaskUserVo vo = pointsTaskUserService.info(pointsTaskUserInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated PointsTaskUserUpdateBo pointsTaskUserUpdateBo) {
        pointsTaskUserService.updateInfo(pointsTaskUserUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated PointsTaskUserInfoBo pointsTaskUserInfoBo) {
        pointsTaskUserService.delete(pointsTaskUserInfoBo);
        return Result.success();
    }
}
