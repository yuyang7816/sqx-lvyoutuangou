package com.sqx.travel.tour.controller.admin;

import com.sqx.common.core.domain.Result;
import com.sqx.travel.tour.domain.bo.TravelJourneyPageBo;
import com.sqx.travel.tour.domain.bo.TravelJourneySaveBo;
import com.sqx.travel.tour.domain.bo.TravelJourneyUpdateBo;
import com.sqx.travel.tour.service.TravelJourneyService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/8/6
 */

@Api(value = "管理端-旅游行程", tags = {"管理端-旅游行程"})
@RequestMapping("/admin/journey/")
@RestController
public class AdminTravelJourneyController {
    @Resource
    private TravelJourneyService travelJourneyService;

    @ApiOperation("保存")
    @PostMapping("save")
    public Result save(@RequestBody @Validated TravelJourneySaveBo travelJourneySaveBo) {
        return travelJourneyService.save(travelJourneySaveBo);
    }

    @ApiOperation("修改")
    @PostMapping("update")
    public Result update(@RequestBody @Validated TravelJourneyUpdateBo travelJourneyUpdateBo) {
        return travelJourneyService.update(travelJourneyUpdateBo);
    }

    @ApiOperation("详情")
    @GetMapping("info")
    public Result info(Long id) {
        return travelJourneyService.info(id);
    }

    @ApiOperation("根据时间段id查询行程列表")
    @GetMapping("getInfoByTimePeriodId")
    public Result getInfoByTimePeriodId(Long timePeriodId) {
        return travelJourneyService.getInfoByTimePeriodId(timePeriodId);
    }

    @ApiOperation("删除")
    @GetMapping("delete")
    public Result delete(Long id) {
        return travelJourneyService.delete(id);
    }

    @ApiOperation("根据时间段id删除行程列表")
    @GetMapping("deleteInfoByTimePeriodId")
    public Result deleteInfoByTimePeriodId(Long timePeriodId) {
        return travelJourneyService.deleteInfoByTimePeriodId(timePeriodId);
    }

    @ApiOperation("列表")
    @PostMapping("page")
    public Result page(@RequestBody @Validated TravelJourneyPageBo travelJourneyPageBo) {
        return travelJourneyService.page(travelJourneyPageBo);
    }
}
