package com.sqx.travel.firm.domain.bo;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/8/9
 */
@Data
public class FirmListBo {

    /**
     * 联系方式(登录账号)
     */
    private String phone;

    /**
     * 企业名称
     */
    private String name;

    /**
     * 法人名称
     */
    private String legalPersonName;

    /**
     * 企业状态: 1正常 2禁用 3待审核
     */
    private Integer status;
}
