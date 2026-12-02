package com.sqx.travel.tour.controller.admin;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.auth.app.annotation.Login;
import com.sqx.common.core.domain.Result;
import com.sqx.domain.repository.domain.travel.BaseInfoApplyListBo;
import com.sqx.domain.repository.domain.travel.BaseInfoApplyListVo;
import com.sqx.domain.repository.domain.travel.UnRefPageBo;
import com.sqx.travel.tour.domain.bo.*;
import com.sqx.travel.tour.service.TravelBaseInfoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/8/6
 */
@Api(value = "管理端-旅游基本信息", tags = {"管理端-旅游基本信息"})
@RequestMapping("/admin/baseInfo/")
@RestController
public class AdminTravelBaseInfoController {
    @Resource
    private TravelBaseInfoService travelBaseInfoService;

    @ApiOperation("保存旅游基本信息")
    @PostMapping("save")
    public Result save(@RequestBody @Validated TravelBaseInfoSaveBo travelBaseInfoSaveBo) {
        return travelBaseInfoService.save(travelBaseInfoSaveBo);
    }

    @ApiOperation("管理端保存旅游基本信息")
    @PostMapping("adminSave")
    public Result adminSave(@RequestBody @Validated TravelBaseInfoAdminSaveBo travelBaseInfoAdminSaveBo) {
        return travelBaseInfoService.adminSave(travelBaseInfoAdminSaveBo);
    }

    @ApiOperation("旅游信息列表")
    @PostMapping("page")
    public Result page(Integer page, Integer limit, @RequestBody @Validated TravelBaseInfoListBo travelBaseInfoListBo) {
        return travelBaseInfoService.page(page, limit, travelBaseInfoListBo);
    }

    @ApiOperation("旅游信息")
    @GetMapping("info")
    public Result info(Long baseInfoId) {
        return travelBaseInfoService.info(null, baseInfoId);
    }

    @ApiOperation("修改旅游信息")
    @PostMapping("update")
    public Result update(@RequestBody @Validated TravelBaseInfoUpdateBo travelBaseInfoUpdateBo) {
        return travelBaseInfoService.update(travelBaseInfoUpdateBo);
    }

    @ApiOperation("删除旅游信息")
    @GetMapping("delete")
    public Result delete(Long baseInfoId) {
        return travelBaseInfoService.delete(baseInfoId);
    }

    @ApiOperation("未关联的旅游信息列表")
    @PostMapping("unRefPage")
    public Result unRefPage(@RequestBody @Validated UnRefPageBo unRefPageBo) {
        return travelBaseInfoService.unRefPage(unRefPageBo);
    }

    @ApiOperation("导出旅游信息下的报名信息")
    @PostMapping("exportApplyList")
    public Result exportApplyList(@RequestBody BaseInfoApplyListBo baseInfoApplyListBo){
        return travelBaseInfoService.exportApplyList(baseInfoApplyListBo);
    }

    @Login
    @ApiOperation("旅游信息下的报名信息")
    @PostMapping("applyList")
    public Result<IPage<BaseInfoApplyListVo>> applyList(@RequestBody BaseInfoApplyListBo baseInfoApplyListBo){
        return travelBaseInfoService.applyList(baseInfoApplyListBo);
    }

    @ApiOperation("上下架")
    @PostMapping("updateStatus")
    public Result updateStatus(@RequestBody UpdateBaseInfoStatusBo updateBaseInfoStatusBo){
        return travelBaseInfoService.updateStatus(updateBaseInfoStatusBo);
    }
}
