package com.sqx.travel.sms;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.aliyuncs.CommonRequest;
import com.aliyuncs.CommonResponse;
import com.aliyuncs.DefaultAcsClient;
import com.aliyuncs.IAcsClient;
import com.aliyuncs.exceptions.ClientException;
import com.aliyuncs.http.MethodType;
import com.aliyuncs.profile.DefaultProfile;
import com.github.qcloudsms.SmsSingleSender;
import com.github.qcloudsms.SmsSingleSenderResult;
import com.github.qcloudsms.httpclient.HTTPException;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.exception.SqxException;
import com.sqx.common.core.utils.Md5Utils;
import com.sqx.common.redis.utils.ConfigUtil;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Objects;

/**
 * @author chengming
 * @since 2025/4/23
 *
 * 短信工具类
 */
@Slf4j
public class SmsUtil {

    /**
     * 发送手机验证码, 只支持中文
     * @param phone 手机号
     * @param content 短信内容
     * @return
     */
    public static void sendSms(String phone, String content) {
        String smsPlatform = ConfigUtil.getConfigValue("423");

        if (Objects.equals("1", smsPlatform)) {
            //腾讯云短信发送
            smsTencentSendCode(phone, content);
        } else if (Objects.equals("2", smsPlatform)) {
            //阿里云短信发送
            smsAlibabaSendCode(phone, content);
        } else if (Objects.equals("3", smsPlatform)) {
            // 短信宝短信发送
            smsDXBSendCode(phone, content);
        } else {
            throw new SqxException("不支持的短信平台"); // 不支持的短信平台
        }
    }


    /**
     * 短信宝短信发送
     * @param phone 手机号
     * @param content 短信内容
     * @return
     */
    private static void smsDXBSendCode(String phone, String content) {
        String chinaUrl = "https://api.smsbao.com/sms";
        String internationalUrl = "https://api.smsbao.com/wsms";

        String username = ConfigUtil.getConfigValue("164"); //在短信宝注册的用户名
        String password = ConfigUtil.getConfigValue("165"); //在短信宝注册的密码

        boolean isChina = false;
        String target_phone = "";
        if (phone.contains("+86")) {
            target_phone = phone.replace("+86", "");
            isChina = true;
        } else {
            try {
                target_phone = URLEncoder.encode(phone, "UTF-8");
                log.info("编码后的号码：" + target_phone);
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
                throw new BizException("发送失败");
            }
        }

        StringBuilder httpArg = new StringBuilder();
        httpArg.append("u=").append(username).append("&");
        httpArg.append("p=").append(Md5Utils.md5s(password)).append("&");
        httpArg.append("m=").append(target_phone).append("&");
        httpArg.append("c=").append(Md5Utils.encodeUrlString(content, "UTF-8"));
        String result;
        if (isChina) {
            result = Md5Utils.request(chinaUrl, httpArg.toString());
        } else {
            result = Md5Utils.request(internationalUrl, httpArg.toString());
        }

        log.info("短信包返回值：" + result);

        if ("30".equals(result)) {
            log.error("短信宝密码错误");
            throw new BizException("短信宝密码错误");
        }

        if ("40".equals(result)) {
            log.error("短信宝账号不存在");
            throw new BizException("短信宝账号不存在");
        }

        if ("41".equals(result)) {
            log.error("短信宝余额不足");
            throw new BizException("短信宝余额不足");
        }

        if ("43".equals(result)) {
            log.error("短信宝IP地址限制");
            throw new BizException("短信宝IP地址限制");
        }

        if ("50".equals(result)) {
            log.error("短信内容含有敏感词");
            throw new BizException("短信内容含有敏感词");
        }

        if ("51".equals(result)) {
            log.error("短信手机号码不正确");
            throw new BizException("短信手机号码不正确");
        }
    }

    /**
     * 阿里云短信发送
     * @param phone 手机号
     * @param content 短信内容
     * @return
     */
    private static Result<Object> smsAlibabaSendCode(String phone, String content) {
        //阿里云短信accessKeyId
        String accessKeyId = ConfigUtil.getConfigValue("93");
        //阿里云短信accessSecret
        String accessSecret = ConfigUtil.getConfigValue("94");
        DefaultProfile profile = DefaultProfile.getProfile("cn-hangzhou", accessKeyId, accessSecret);
        IAcsClient client = new DefaultAcsClient(profile);
        String baseName = ConfigUtil.getConfigValue("12");
        CommonRequest request = new CommonRequest();
        request.setSysMethod(MethodType.POST);
        request.setSysDomain("dysmsapi.aliyuncs.com");
        request.setSysVersion("2017-05-25");
        request.setSysAction("SendSms");
        request.putQueryParameter("RegionId", "cn-hangzhou");
        request.putQueryParameter("PhoneNumbers", phone);
        request.putQueryParameter("SignName", baseName);
        request.putQueryParameter("TemplateCode", content);
        //if (!"autosend".equals(state) && !"chenggong".equals(state) && !"shibai".equals(state) && !"jieguo".equals(state) && !"weigui".equals(state)) {
        //    request.putQueryParameter("TemplateParam", "{\"code\":\"" + code + "\"}");
        //}

        try {
            CommonResponse response = client.getCommonResponse(request);
            log.error(response.getData());
            String data = response.getData();
            JSONObject jsonObject = JSON.parseObject(data);
            if ("OK".equals(jsonObject.get("Code"))) {
           /*     UserEntity userByPhone = queryByPhone(phone);
                if (userByPhone != null) {
                    return Result.success("login");
                } else {
                    return Result.success("register");
                }*/
                return Result.success("login");
            } else {
                if (jsonObject.get("Message").toString().contains("分钟")) {
                    return Result.failed("10023");
                } else if (jsonObject.get("Message").toString().contains("小时")) {
                    return Result.failed("10024");
                } else if (jsonObject.get("Message").toString().contains("天")) {
                    return Result.failed("10025");
                }
                log.info(jsonObject.get("Message").toString());
                return Result.failed("10026");
            }
        } catch (ClientException e) {
            e.printStackTrace();
        }
        return Result.failed("10027");
    }

    /**
     * 腾讯云短信发送
     * @param phone 手机号
     * @param content 短信内容
     * @return
     */
    private static Result<Object> smsTencentSendCode(String phone, String content) {
        SmsSingleSenderResult result;
        try {
            String clientId = ConfigUtil.getConfigValue("31");
            String clientSecret = ConfigUtil.getConfigValue("32");

            /*
             * 发送短信验证码的状态、
             *
             * 在h5登录环境中 传的状态不是以下三种状态
             */
            SmsSingleSender ssender = new SmsSingleSender(Integer.parseInt(clientId), clientSecret);
            result = ssender.send(0, "86", phone, content, "", "");

            log.info("腾讯短信平台返回结果: {}", result);
            if (0 == result.result) {
                return Result.success();
            } else {
                log.error("短信发送失败：{}", result.errMsg);
                return Result.failed();
            }
        } catch (HTTPException | IOException e) {
            // HTTP 响应码错误
            e.printStackTrace();
            return Result.failed();
        }
    }
}
