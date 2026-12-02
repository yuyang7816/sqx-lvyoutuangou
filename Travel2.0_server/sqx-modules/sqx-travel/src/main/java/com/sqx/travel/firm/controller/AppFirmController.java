package com.sqx.travel.firm.controller;

import com.sqx.auth.app.annotation.Login;
import com.sqx.common.core.domain.Result;
import com.sqx.travel.firm.domain.bo.FirmSaveBo;
import com.sqx.travel.firm.domain.bo.FirmUpdateBo;
import com.sqx.travel.firm.domain.bo.FirmUpdateQrcodeBo;
import com.sqx.travel.firm.domain.vo.FirmCenterVO;
import com.sqx.travel.firm.service.FirmService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/8/9
 */
@Api(value = "用户端-企业", tags = {"用户端-企业"})
@RequestMapping("/app/firm/")
@RestController
public class AppFirmController {
    @Resource
    private FirmService firmService;

    @Login
    @ApiOperation("企业入驻")
    @PostMapping("save")
    public Result save(@RequestAttribute Long userId, @RequestBody FirmSaveBo firmSaveBo) {
        firmSaveBo.setUserId(userId);
        return firmService.save(firmSaveBo);
    }

    @Login
    @ApiOperation("企业信息")
    @GetMapping("info")
    public Result info(@RequestAttribute Long userId, Long firmId) {
        return firmService.info(userId, firmId);
    }

    @Login
    @ApiOperation("用户关联的企业")
    @GetMapping("getInfoByUserId")
    public Result getInfoByUserId(Long userId) {
        return firmService.getInfoByUserId(userId);
    }

    @Login
    @Operation(summary = "企业中心")
    @GetMapping("firmCenter")
    public Result<FirmCenterVO> firmCenter(@RequestAttribute Long userId) {
        FirmCenterVO firmCenterVO =  firmService.firmCenter(userId);
        return Result.success(firmCenterVO);
    }

    @ApiOperation("修改企业")
    @PostMapping("update")
    public Result update(@RequestBody FirmUpdateBo firmUpdateBo) {
        return firmService.update(firmUpdateBo);
    }

    @ApiOperation("修改企业群二维码")
    @PostMapping("updateQrcode")
    public Result updateQrcode(@RequestBody FirmUpdateQrcodeBo firmUpdateQrcodeBo) {
        return firmService.updateQrcode(firmUpdateQrcodeBo);
    }
}
