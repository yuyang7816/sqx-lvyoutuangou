package com.sqx.travel.policy.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.core.domain.Result;
import com.sqx.travel.policy.domain.bo.BreachPolicyPageBo;
import com.sqx.travel.policy.domain.vo.BreachPolicyVo;
import com.sqx.travel.policy.service.BreachPolicyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.List;

/**
 * 违约规则 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-12-18 16:07:54
 */
@Tag(name = "用户端-违约规则", description = "用户端-违约规则")
@RestController
@RequestMapping("/app/breachPolicy")
public class AppBreachPolicyController {

    @Resource
    private BreachPolicyService breachPolicyService;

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

    @Operation(summary = "列表(不分页)")
    @ApiResponse(content = @Content(schema = @Schema(implementation = BreachPolicyVo.class)))
    @GetMapping("list")
    public Result<List<BreachPolicyVo>> list(@RequestParam("type") Integer type) {
        List<BreachPolicyVo> voList = breachPolicyService.listInfo(type);
        return Result.success(voList);
    }

    @Operation(summary = "计算违约金费率")
    @GetMapping("getRate")
    public Result<BigDecimal> getRate(@RequestParam("type") Integer type,
                                      @RequestParam("travelStartTime") String travelStartTime) {
        BigDecimal rate = breachPolicyService.getRate(type, travelStartTime);
        return Result.success(rate);
    }
}
