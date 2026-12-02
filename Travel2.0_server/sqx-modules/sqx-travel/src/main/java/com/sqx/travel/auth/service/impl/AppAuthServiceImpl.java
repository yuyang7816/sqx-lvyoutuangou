package com.sqx.travel.auth.service.impl;

import cn.hutool.core.util.DesensitizedUtil;
import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.auth.utils.JwtUtils;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.utils.GenUtil;
import com.sqx.domain.repository.entity.app.UserEntity;
import com.sqx.domain.repository.entity.app.UserMoney;
import com.sqx.domain.repository.mapper.app.UserMoneyDao;
import com.sqx.domain.repository.service.sys.CommonInfoService;
import com.sqx.domain.repository.service.sys.IUserService;
import com.sqx.travel.auth.domain.bo.*;
import com.sqx.travel.auth.domain.vo.LoginVO;
import com.sqx.travel.auth.domain.vo.WxLoginVo;
import com.sqx.travel.auth.service.AppAuthService;
import com.sqx.travel.enums.AppError;
import com.sqx.travel.referral.user.db.service.IReferralUserCommissionService;
import com.sqx.travel.referral.user.domain.entity.ReferralUserCommission;
import com.sqx.travel.utils.wx.WxJsLoginRes;
import com.sqx.travel.utils.wx.WxUserPhone;
import com.sqx.travel.utils.wx.WxUtil;
import com.sqx.travel.verifyCode.service.VerifyCodeService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * @author chengming
 * @since 2025/4/22
 */
@Slf4j
@Service
public class AppAuthServiceImpl implements AppAuthService {

    @Autowired
    private IUserService iUserService;
    @Autowired
    private JwtUtils jwtUtil;
    @Autowired
    private VerifyCodeService verifyCodeService;
    @Autowired
    private UserMoneyDao userMoneyDao;
    @Autowired
    private CommonInfoService commonInfoService;
    @Autowired
    private WxUtil wxUtil;
    @Autowired
    private IReferralUserCommissionService iReferralUserCommissionService;

    @Override
    public Result<LoginVO> phonePasswordLogin(PhonePasswordLoginBO phonePasswordLoginBO) {
        UserEntity userEntity = getUserByPhone(phonePasswordLoginBO.getPhoneNo());
        if (Objects.isNull(userEntity)) {
            throw new BizException(AppError.PHONE_NOT_REGISTER);
        }

        if (1 != userEntity.getStatus()) {
            throw new BizException(AppError.ACCOUNT_ABNORMAL);
        }

        if (!Objects.equals(DigestUtils.md5Hex(phonePasswordLoginBO.getPassword()), userEntity.getPassword())) {
            throw new BizException(AppError.PHONE_OR_PASSWORD_ERROR);
        }

        LoginVO vo = buildLoginResult(userEntity);
        return Result.success(vo);
    }

    @Override
    public Result<LoginVO> phoneCodeLogin(PhoneCodeLoginBO phoneCodeLoginBO) {
        // 校验验证码
        if (!verifyCodeService.verify(phoneCodeLoginBO.getPhoneNo(), phoneCodeLoginBO.getVerifyCode())) {
            throw new BizException(AppError.VERIFY_CODE_ERROR);
        }

        UserEntity userEntity = getUserByPhone(phoneCodeLoginBO.getPhoneNo());
        if (Objects.isNull(userEntity)) {
            // 注册流程
            UserEntity userInfo = registerPhone(null, phoneCodeLoginBO.getPhoneNo(), null, null, null, null);
            LoginVO vo = buildLoginResult(userInfo);
            return Result.success(vo);
        }

        if (1 != userEntity.getStatus()) {
            throw new BizException(AppError.ACCOUNT_ABNORMAL);
        }

        LoginVO vo = buildLoginResult(userEntity);
        return Result.success(vo);
    }

    @Override
    public Result<LoginVO> phoneRegister(PhoneRegisterBO phoneRegisterBO) {
        if (!verifyCodeService.verify(phoneRegisterBO.getPhoneNo(), phoneRegisterBO.getCode())) {
            throw new BizException(AppError.VERIFY_CODE_ERROR);
        }

        UserEntity userInfo = registerPhone(phoneRegisterBO.getUsername(), phoneRegisterBO.getPhoneNo(), phoneRegisterBO.getSysPhone(), phoneRegisterBO.getPlatform(), phoneRegisterBO.getSuperiorInvitationCode(), phoneRegisterBO.getPassword());

        LoginVO vo = buildLoginResult(userInfo);
        return Result.success(vo);
    }

    @Override
    public Result<WxLoginVo> wxLogin(String code) {
        String appId = commonInfoService.getCommonValue(45);
        String secret = commonInfoService.getCommonValue(46);

        WxJsLoginRes wxJsLoginRes = wxUtil.wxJsLogin(appId, secret, code);

        // 是否绑定手机号
        boolean bindPhone = true;
        UserEntity userEntity = iUserService.getByOpenId(wxJsLoginRes.getOpenid());
        if (Objects.isNull(userEntity) || StringUtils.isBlank(userEntity.getPhone())) {
            bindPhone = false;
        }

        WxLoginVo vo = new WxLoginVo();
        vo.setSessionKey(wxJsLoginRes.getSessionKey());
        vo.setUnionid(wxJsLoginRes.getUnionid());
        vo.setErrmsg(wxJsLoginRes.getErrmsg());
        vo.setOpenid(wxJsLoginRes.getOpenid());
        vo.setErrmsg(wxJsLoginRes.getErrmsg());
        vo.setBindPhone(bindPhone);
        vo.setUserEntity(userEntity);

        LoginVO loginVO = buildLoginResult(userEntity);
        vo.setLoginVO(loginVO);
        return Result.success(vo);
    }

    @Override
    public Result<LoginVO> wxJsRegister(WxJsRegisterBo wxJsRegisterBo) {
        UserEntity userEntity = iUserService.getByOpenId(wxJsRegisterBo.getOpenId());
        if (Objects.nonNull(userEntity)) {
            if (StringUtils.isBlank(userEntity.getPhone())) {
                userEntity.setPhone(wxJsRegisterBo.getPhone());
                iUserService.updateById(userEntity);
            }

            // 已注册过, 直接登录
            LoginVO vo = buildLoginResult(userEntity);
            return Result.success(vo);
        }

        UserEntity userByPhone = getUserByPhone(wxJsRegisterBo.getPhone());
        if (Objects.nonNull(userByPhone)) {

            if (StringUtils.isBlank(userByPhone.getOpenId())) {
                userByPhone.setOpenId(wxJsRegisterBo.getOpenId());
                iUserService.updateById(userByPhone);
            }

            // 已注册过, 直接登录
            LoginVO vo = buildLoginResult(userByPhone);
            return Result.success(vo);
        }

        UserEntity userInfo = new UserEntity();
        userInfo.setUserName(wxJsRegisterBo.getUsername());
        userInfo.setAvatar(wxJsRegisterBo.getAvatar());
        userInfo.setPhone(wxJsRegisterBo.getPhone());
        userInfo.setStatus(1);
        userInfo.setPlatform("JS");
        userInfo.setInvitationCode(GenUtil.genInviteCode(wxJsRegisterBo.getPhone()));
        userInfo.setOpenId(wxJsRegisterBo.getOpenId());
        userInfo.setCreateTime(LocalDateTime.now());
        // 保证金默认0
        userInfo.setDeposit(BigDecimal.ZERO);

        // 邀请码
        if (StringUtils.isNotBlank(wxJsRegisterBo.getSuperiorInvitationCode())) {
            String defaultCode = commonInfoService.getCommonValue(438);
            if (wxJsRegisterBo.getSuperiorInvitationCode().equals(defaultCode)) {
                log.info("官方邀请码");
                userInfo.setInviterUserId(0L);
                userInfo.setSuperiorInvitationCode(wxJsRegisterBo.getSuperiorInvitationCode());
            } else {
                UserEntity invitationUser = iUserService.getByInvitationCode(wxJsRegisterBo.getSuperiorInvitationCode());
                if (Objects.isNull(invitationUser)) {
                    throw new BizException("邀请码不存在，请检查");
                }

                userInfo.setInviterUserId(invitationUser.getUserId());
                userInfo.setSuperiorInvitationCode(wxJsRegisterBo.getSuperiorInvitationCode());
            }
        }

        iUserService.save(userInfo);

        /* 其他业务 */
        // 用户钱包
        UserMoney userMoney = new UserMoney();
        userMoney.setUserId(userInfo.getUserId());
        userMoney.setMoney(BigDecimal.ZERO);
        userMoneyDao.insert(userMoney);

        ReferralUserCommission referralUserCommission = new ReferralUserCommission();
        referralUserCommission.setUserId(userInfo.getUserId());
        referralUserCommission.setCommission(BigDecimal.ZERO);
        iReferralUserCommissionService.save(referralUserCommission);

        LoginVO vo = buildLoginResult(userInfo);
        return Result.success(vo);
    }

    @Override
    public Result<Object> decryptPhone(DecryptPhoneBo decryptPhoneBo) {
        String decryptS5 = wxUtil.decryptS5(decryptPhoneBo.getDecryptData(), decryptPhoneBo.getKey(), decryptPhoneBo.getIv());
        return Result.success(JSONObject.parseObject(decryptS5));
    }

    @Override
    public WxUserPhone getWxUserPhoneNumber(String code, String openId) {
        WxUserPhone wxUserPhone = wxUtil.getUserPhoneNumber(code, openId);

        return wxUserPhone;
    }

    /**
     * 手机号注册
     * @param phoneNo
     * @param sysPhone
     * @param platform
     * @param superiorInvitationCode
     * @return
     */
    private UserEntity registerPhone(String username, String phoneNo, Integer sysPhone, String platform, String superiorInvitationCode, String password) {
        UserEntity userEntity = getUserByPhone(phoneNo);
        if (Objects.nonNull(userEntity)) {
            throw new BizException(AppError.PHONE_REGISTERED);
        }

        UserEntity userInfo = new UserEntity();
        userInfo.setPhone(phoneNo);
        userInfo.setSysPhone(sysPhone);
        userInfo.setStatus(1);
        userInfo.setPlatform(platform);
        userInfo.setUserType(1);
        userInfo.setIsVip(0);
        userInfo.setInvitationCode(GenUtil.genInviteCode(phoneNo));
        userInfo.setCreateTime(LocalDateTime.now());

        // 保证金默认0
        userInfo.setDeposit(BigDecimal.ZERO);

        // 用户名
        if (StringUtils.isNotBlank(username)) {
            userInfo.setUserName(username);
        } else {
            userInfo.setUserName(DesensitizedUtil.mobilePhone(phoneNo));
        }

        // 密码
        if (Objects.nonNull(password)) {
            userInfo.setPassword(DigestUtils.md5Hex(password));
        }

        if (StringUtils.isNotBlank(superiorInvitationCode)) {
            String defaultCode = commonInfoService.getCommonValue(438);
            if (superiorInvitationCode.equals(defaultCode)) {
                log.info("官方邀请码");
                userInfo.setInviterUserId(0L);
                userInfo.setSuperiorInvitationCode(superiorInvitationCode);
            } else {
                UserEntity invitationUser = iUserService.getByInvitationCode(superiorInvitationCode);
                if (Objects.isNull(invitationUser)) {
                    throw new BizException("邀请码不存在，请检查");
                }

                userInfo.setInviterUserId(invitationUser.getUserId());
                userInfo.setSuperiorInvitationCode(superiorInvitationCode);
            }
        }

        iUserService.save(userInfo);

        /* 其他业务 */
        UserMoney userMoney = new UserMoney();
        userMoney.setUserId(userInfo.getUserId());
        userMoney.setMoney(BigDecimal.ZERO);
        userMoneyDao.insert(userMoney);

        // 佣金钱包
        ReferralUserCommission referralUserCommission = new ReferralUserCommission();
        referralUserCommission.setUserId(userInfo.getUserId());
        referralUserCommission.setCommission(BigDecimal.ZERO);
        iReferralUserCommissionService.save(referralUserCommission);

        return userInfo;
    }

    /**
     * 构建登录返回值
     * @param userEntity 用户信息
     * @return
     */
    private LoginVO buildLoginResult(UserEntity userEntity) {
        LoginVO vo = new LoginVO();

        //生成token
        String token = jwtUtil.generateToken(userEntity.getUserId());
        vo.setToken(token);
        vo.setExpire(jwtUtil.getExpire());
        vo.setUser(userEntity);
        return vo;
    }

    /**
     * 手机号获取用户信息
     * @param phoneNo 手机号
     * @return
     */
    private UserEntity getUserByPhone(String phoneNo) {
        QueryWrapper<UserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserEntity::getPhone, phoneNo);

        return iUserService.getOne(queryWrapper);
    }
}
