package com.sqx.travel.tour.controller.admin;

import com.sqx.common.core.domain.Result;
import com.sqx.travel.tour.domain.bo.TravelTimePeriodPageBo;
import com.sqx.travel.tour.domain.bo.TravelTimePeriodSaveBo;
import com.sqx.travel.tour.domain.bo.TravelTimePeriodUpdateBo;
import com.sqx.travel.tour.service.TravelTimePeriodService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/8/6
 */
@Api(value = "管理端-旅游时间段", tags = {"管理端-旅游时间段"})
@RequestMapping("/admin/timePeriod/")
@RestController
public class AdminTravelTimePeriodController {
    @Resource
    private TravelTimePeriodService travelTimePeriodService;

    @ApiOperation("保存")
    @PostMapping("save")
    public Result save(@RequestBody @Validated TravelTimePeriodSaveBo travelTimePeriodSaveBo) {
        return travelTimePeriodService.save(travelTimePeriodSaveBo);
    }

    @ApiOperation("修改")
    @PostMapping("update")
    public Result update(@RequestBody @Validated TravelTimePeriodUpdateBo travelTimePeriodUpdateBo) {
        return travelTimePeriodService.update(travelTimePeriodUpdateBo);
    }

    @ApiOperation("删除")
    @GetMapping("delete")
    public Result delete(Long id) {
        return travelTimePeriodService.delete(id);
    }

    @ApiOperation("列表")
    @PostMapping("page")
    public Result page(@RequestBody @Validated TravelTimePeriodPageBo travelTimePeriodPageBo) {
        return travelTimePeriodService.page(travelTimePeriodPageBo);
    }
}
