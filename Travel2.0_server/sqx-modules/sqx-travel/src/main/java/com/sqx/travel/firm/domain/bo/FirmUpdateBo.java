package com.sqx.travel.firm.domain.bo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author chengming
 * @since 2024/8/9
 */
@Data
public class FirmUpdateBo {
    /**
     * 企业id
     */
    private Long firmId;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 联系方式(登录账号)
     */
    private String phone;

    /**
     * 企业名称
     */
    private String name;

    /**
     * 企业所在地
     */
    private String location;

    /**
     * 法人名称
     */
    private String legalPersonName;

    /**
     * 营业时间
     */
    private String businessHours;

    /**
     * 注册资金
     */
    private String registeredCapital;

    /**
     * 注册时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime registrationTime;

    /**
     * 营业执照照片地址
     */
    private String license;

    /**
     * 企业群二维码
     */
    private String qrCode;
}
