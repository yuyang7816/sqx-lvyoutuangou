package com.sqx.travel.tour.controller.app;

import com.sqx.auth.app.annotation.Login;
import com.sqx.common.core.domain.Result;
import com.sqx.domain.repository.domain.travel.BaseInfoApplyListBo;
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
@Api(value = "用户端-旅游基本信息", tags = {"用户端-旅游基本信息"})
@RequestMapping("/app/baseInfo/")
@RestController
public class AppTravelBaseInfoController {
    @Resource
    private TravelBaseInfoService travelBaseInfoService;

    @Login
    @ApiOperation("保存旅游基本信息")
    @PostMapping("save")
    public Result save(@RequestAttribute Long userId, @RequestBody @Validated TravelBaseInfoSaveBo travelBaseInfoSaveBo) {
        travelBaseInfoSaveBo.setPublisherId(userId);
        return travelBaseInfoService.save(travelBaseInfoSaveBo);
    }

    @ApiOperation("旅游信息列表")
    @PostMapping("page")
    public Result page(Integer page, Integer limit, @RequestBody @Validated TravelBaseInfoListBo travelBaseInfoListBo) {
        return travelBaseInfoService.page(page, limit, travelBaseInfoListBo);
    }

    @ApiOperation("旅游信息")
    @GetMapping("info")
    public Result info(Long userId, Long baseInfoId) {
        return travelBaseInfoService.info(userId, baseInfoId);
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

    @ApiOperation("目的地旅游信息")
    @PostMapping("destination")
    public Result destination(@RequestBody DestinationBo destinationBo) {
        return travelBaseInfoService.destination(destinationBo);
    }

    @ApiOperation("分类查询")
    @PostMapping("classify")
    public Result classify(@RequestBody TravelBaseInfoClassifyBo travelBaseInfoClassifyBo) {
        return travelBaseInfoService.classify(travelBaseInfoClassifyBo);
    }

    @ApiOperation("出境游类型查询")
    @PostMapping("overseaType")
    public Result overseaType(@RequestBody TravelBaseInfoOverseaTypeBo travelBaseInfoOverseaTypeBo) {
        return travelBaseInfoService.overseaType(travelBaseInfoOverseaTypeBo);
    }

    @Login
    @ApiOperation("旅游信息下的报名信息")
    @PostMapping("applyList")
    public Result applyList(@RequestBody BaseInfoApplyListBo baseInfoApplyListBo){
        return travelBaseInfoService.applyList(baseInfoApplyListBo);
    }

    @Login
    @ApiOperation("导出旅游信息下的报名信息")
    @PostMapping("exportApplyList")
    public Result exportApplyList(@RequestBody BaseInfoApplyListBo baseInfoApplyListBo){
        return travelBaseInfoService.exportApplyList(baseInfoApplyListBo);
    }

    @ApiOperation("上下架")
    @PostMapping("updateStatus")
    public Result updateStatus(@RequestBody UpdateBaseInfoStatusBo updateBaseInfoStatusBo){
        return travelBaseInfoService.updateStatus(updateBaseInfoStatusBo);
    }
}
