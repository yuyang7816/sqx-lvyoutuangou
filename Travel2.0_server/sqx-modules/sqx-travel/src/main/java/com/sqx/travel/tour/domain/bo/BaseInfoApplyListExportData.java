package com.sqx.travel.tour.domain.bo;

import cn.idev.excel.annotation.ExcelProperty;
import cn.idev.excel.converters.localdatetime.LocalDateTimeStringConverter;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author chengming
 * @since 2025/12/18
 */
@Data
public class BaseInfoApplyListExportData {

    @ExcelProperty("旅游标题")
    private String title;

    @ExcelProperty(value = "开始时间", converter = LocalDateTimeStringConverter.class)
    private LocalDateTime startTime;

    @ExcelProperty(value = "结束时间", converter = LocalDateTimeStringConverter.class)
    private LocalDateTime endTime;

    @ExcelProperty(value = "预约时间", converter = LocalDateTimeStringConverter.class)
    private LocalDateTime applyTime;

    @ExcelProperty("姓名")
    private String userName;

    @ExcelProperty("手机号")
    private String phone;

    @ExcelProperty("身份证号")
    private String idCard;

    @ExcelProperty("预定人")
    private String consignee;

    @ExcelProperty("预定人手机号")
    private String mobile;

    @ExcelProperty("订单编号")
    private String orderNum;
}
