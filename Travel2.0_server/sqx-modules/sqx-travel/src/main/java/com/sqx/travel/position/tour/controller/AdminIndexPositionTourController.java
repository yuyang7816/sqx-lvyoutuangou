package com.sqx.travel.position.tour.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.core.domain.Result;
import com.sqx.travel.position.tour.domain.bo.PageBaseInfoBo;
import com.sqx.domain.repository.domain.travel.PageBaseInfoVo;
import com.sqx.travel.position.tour.service.IndexPositionTourService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 首页位置团游关联表 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-24 13:29:30
 */
@Tag(name = "管理端-首页位置团游关联表", description = "管理端-首页位置团游关联表")
@RestController
@RequestMapping("/admin/indexPositionTour")
public class AdminIndexPositionTourController {

    @Resource
    private IndexPositionTourService indexPositionTourService;

    @Operation(summary = "获取位置关联的团游列表")
    @PostMapping("pageBaseInfo")
    public Result<IPage<PageBaseInfoVo>> pageBaseInfo(@RequestBody PageBaseInfoBo pageBaseInfoBo) {
        IPage<PageBaseInfoVo> voIPage = indexPositionTourService.pageBaseInfo(pageBaseInfoBo);
        return Result.success(voIPage);
    }
}
