package com.sqx.domain.repository.entity.app;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;


/**
 * 用户
 *
 */
@Data
@ApiModel("用户")
@TableName("tb_user")
public class UserEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * 用户ID
	 */
	@ApiModelProperty("用户id")
	@TableId(type = IdType.AUTO,value = "user_id")
	private Long userId;
	/**
	 * 用户名
	 */
	@ApiModelProperty("用户名")
	@TableField("user_name")
	private String userName;

	/**
	 * 手机号
	 */
	@ApiModelProperty("手机号")
	private String phone;

	/**
	 * 头像
	 */
	@ApiModelProperty("头像")
	private String avatar;

	/**
	 * 性别 1男 2女
	 */
	@ApiModelProperty("性别 1男 2女")
	private Integer sex;
	/**
	 * 年龄
	 */
	@ApiModelProperty("年龄")
	private Integer age;

	/**
	 * 微信小程序openid
	 */
	@ApiModelProperty("微信小程序openid")
	@TableField("open_id")
	private String openId;

	/**
	 * 微信app openid
	 */
	@ApiModelProperty("微信公众号openid")
	@TableField("wx_open_id")
	private String wxOpenId;

	/**
	 * 密码
	 */
	private String password;

	/**
	 * 创建时间
	 */
	@TableField("create_time")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private LocalDateTime createTime;

	/**
	 * 更新时间
	 */
	@TableField("update_time")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private LocalDateTime updateTime;

	/**
	 * 苹果id
	 */
	@TableField("apple_id")
	private String appleId;

	/**
	 * 手机类型 1安卓 2ios
	 */
	@TableField("sys_phone")
	private Integer sysPhone;

	/**
	 * 状态 1正常 2禁用
	 */
	private Integer status;

	/**
	 * 来源 app 小程序 公众号
	 */
	private String platform;

	/**
	 * 积分
	 */
	@TableField(exist = false)
	private Integer jifen;

	/**
	 * 邀请码
	 */
	@TableField("invitation_code")
	private String invitationCode;

	@Schema(description = "用户积分")
	private Integer points;

	@Schema(description = "团游发布次数")
	private Integer publishNum;

	@Schema(description = "背景图")
	private String photo;

	@Schema(description = "个人签名")
	private String signature;

	@Schema(description = "app推送id")
	private String clientid;

	@Schema(description = "佣金比例")
	private BigDecimal commissionRate;

	@Schema(description = "邀请人用户id")
	private Long inviterUserId;

	@Schema(description = "上级邀请码")
	@TableField("superior_invitation_code")
	private String superiorInvitationCode;

	@Schema(description = "保证金")
	private BigDecimal deposit;

	@TableField(exist = false)
	private Integer isAuthentication;

	@TableField(exist = false)
	private Integer isEnterpriseAuthentication;

	/**
	 * 是否接受消息推送 1是 2否
	 */
	private Integer isSendMsg;


	private String wxImg;

	@TableField(exist = false)
	private BigDecimal money;

	@Schema(description = "是否是会员(0不是 1是)")
	private Integer isVip;

	@TableField(exist = false)
	private Integer followCount;

	private LocalDateTime vipEndTime;
	@TableField(exist = false)
	private Integer statuss;
	@TableField(exist = false)
	private boolean real;
	/**
	 * 用户类型 0未认证 1普通用户 2企业用户
	 */
	@TableField(exist = false)
	private Integer userType;

	@TableField(exist = false)
	private String salt;


}
