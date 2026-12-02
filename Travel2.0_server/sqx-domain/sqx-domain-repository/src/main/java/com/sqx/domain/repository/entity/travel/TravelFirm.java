package com.sqx.domain.repository.entity.travel;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 企业/领队信息
 * @TableName travel_firm
 */
@TableName(value ="travel_firm")
@Data
public class TravelFirm implements Serializable {
    /**
     * 企业id
     */
    @TableId(value = "firm_id", type = IdType.AUTO)
    private Long firmId;

    /**
     * 用户id
     */
    @TableField(value = "user_id")
    private Long userId;

    /**
     * 联系方式(登录账号)
     */
    @TableField(value = "phone")
    private String phone;

    /**
     * 企业名称
     */
    @TableField(value = "name")
    private String name;

    /**
     * 企业所在地
     */
    @TableField(value = "location")
    private String location;

    /**
     * 法人名称
     */
    @TableField(value = "legal_person_name")
    private String legalPersonName;

    /**
     * 营业时间
     */
    @TableField(value = "business_hours")
    private String businessHours;

    /**
     * 注册资金
     */
    @TableField(value = "registered_capital")
    private String registeredCapital;

    /**
     * 注册时间
     */
    @TableField(value = "registration_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime registrationTime;

    /**
     * 营业执照照片地址
     */
    @TableField(value = "license")
    private String license;

    /**
     * 企业状态: 1正常 2禁用 3待审核
     */
    private Integer status;

    /**
     * 企业群二维码
     */
    private String qrCode;

    /**
     * 审核理由
     */
    private String reason;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.UPDATE)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}