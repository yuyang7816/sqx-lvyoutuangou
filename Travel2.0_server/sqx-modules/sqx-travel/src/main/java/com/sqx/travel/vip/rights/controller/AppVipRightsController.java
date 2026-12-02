package com.sqx.travel.vip.rights.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.core.domain.Result;
import com.sqx.travel.vip.rights.domain.bo.VipRightsPageBo;
import com.sqx.travel.vip.rights.domain.vo.VipRightsVo;
import com.sqx.travel.vip.rights.service.VipRightsService;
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
import java.util.List;

/**
 * 会员特权 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-07 16:56:11
 */
@Tag(name = "用户端-会员特权", description = "用户端-会员特权")
@RestController
@RequestMapping("/app/vipRights")
public class AppVipRightsController {

    @Resource
    private VipRightsService vipRightsService;

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = VipRightsVo.class)))
    @PostMapping("list")
    public Result<List<VipRightsVo>> list() {
        List<VipRightsVo> voList = vipRightsService.list();
        return Result.success(voList);
    }
}
