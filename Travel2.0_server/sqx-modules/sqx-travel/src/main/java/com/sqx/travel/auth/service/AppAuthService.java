package com.sqx.travel.auth.service;

import com.sqx.common.core.domain.Result;
import com.sqx.travel.auth.domain.bo.*;
import com.sqx.travel.auth.domain.vo.LoginVO;
import com.sqx.travel.auth.domain.vo.WxLoginVo;
import com.sqx.travel.utils.wx.WxUserPhone;

/**
 * @author chengming
 * @since 2025/4/22
 */
public interface AppAuthService {
    Result<LoginVO> phonePasswordLogin(PhonePasswordLoginBO phonePasswordLoginBO);

    Result<LoginVO> phoneCodeLogin(PhoneCodeLoginBO phoneCodeLoginBO);

    Result<LoginVO> phoneRegister(PhoneRegisterBO phoneRegisterBO);

    Result<WxLoginVo> wxLogin(String code);

    Result<LoginVO> wxJsRegister(WxJsRegisterBo wxJsRegisterBo);

    Result<Object> decryptPhone(DecryptPhoneBo decryptPhoneBo);

    WxUserPhone getWxUserPhoneNumber(String code, String openId);
}
