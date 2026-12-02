package com.sqx.travel.policy.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.core.domain.Result;
import com.sqx.travel.policy.domain.bo.BreachPolicyInfoBo;
import com.sqx.travel.policy.domain.bo.BreachPolicyPageBo;
import com.sqx.travel.policy.domain.bo.BreachPolicySaveBo;
import com.sqx.travel.policy.domain.bo.BreachPolicyUpdateBo;
import com.sqx.travel.policy.domain.vo.BreachPolicyVo;
import com.sqx.travel.policy.service.BreachPolicyService;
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
 * 违约规则 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-12-18 16:07:54
 */
@Tag(name = "管理端-违约规则", description = "管理端-违约规则")
@RestController
@RequestMapping("/admin/breachPolicy")
public class AdminBreachPolicyController {

    @Resource
    private BreachPolicyService breachPolicyService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated BreachPolicySaveBo breachPolicySaveBo) {
        breachPolicyService.saveInfo(breachPolicySaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = BreachPolicyVo.class)))
    @PostMapping("page")
    public Result<IPage<BreachPolicyVo>> page(@RequestBody @Validated BreachPolicyPageBo breachPolicyPageBo) {
        IPage<BreachPolicyVo> voIPage = breachPolicyService.pageInfo(breachPolicyPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = BreachPolicyVo.class)))
    @PostMapping("info")
    public Result<BreachPolicyVo> info(@RequestBody @Validated BreachPolicyInfoBo breachPolicyInfoBo) {
        BreachPolicyVo vo = breachPolicyService.info(breachPolicyInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated BreachPolicyUpdateBo breachPolicyUpdateBo) {
        breachPolicyService.updateInfo(breachPolicyUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated BreachPolicyInfoBo breachPolicyInfoBo) {
        breachPolicyService.delete(breachPolicyInfoBo);
        return Result.success();
    }
}
