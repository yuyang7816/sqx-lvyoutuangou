package com.sqx.travel.firm.controller;

import com.sqx.common.core.domain.Result;
import com.sqx.travel.firm.domain.bo.*;
import com.sqx.travel.firm.service.FirmService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/8/9
 */
@Api(value = "管理端-企业", tags = {"管理端-企业"})
@RequestMapping("/admin/firm/")
@RestController
public class AdminFirmController {
    @Resource
    private FirmService firmService;

    @ApiOperation("新增企业")
    @PostMapping("save")
    public Result save(@RequestBody FirmSaveBo firmSaveBo) {
        return firmService.saveAdmin(firmSaveBo);
    }

    @ApiOperation("企业列表")
    @PostMapping("page")
    public Result page(Integer page, Integer limit, FirmListBo firmListBo) {
        return firmService.page(page, limit, firmListBo);
    }

    @ApiOperation("企业信息")
    @GetMapping("info")
    public Result info(Long firmId) {
        return firmService.info(null, firmId);
    }

    @ApiOperation("修改企业")
    @PostMapping("update")
    public Result update(@RequestBody FirmUpdateBo firmUpdateBo) {
        return firmService.update(firmUpdateBo);
    }

    @ApiOperation("修改企业状态")
    @PostMapping("updateStatus")
    public Result updateStatus(@RequestBody FirmUpdateStatusBo firmUpdateStatusBo) {
        return firmService.updateStatus(firmUpdateStatusBo);
    }

    @ApiOperation("审核企业")
    @PostMapping("examine")
    public Result examine(@RequestBody FirmExamineBo firmExamineBo) {
        return firmService.examine(firmExamineBo);
    }
}
