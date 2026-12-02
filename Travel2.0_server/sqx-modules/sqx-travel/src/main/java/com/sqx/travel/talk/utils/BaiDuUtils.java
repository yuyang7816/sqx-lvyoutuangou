package com.sqx.travel.talk.utils;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.sqx.common.core.exception.SqxException;
import com.sqx.common.core.utils.SpringContextHolder;
import com.sqx.domain.repository.service.sys.CommonInfoService;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Objects;

@Slf4j
@Component
public class BaiDuUtils {

    private static CommonInfoService commonInfoService;

    // 注入的时候，给类的 service 注入
    @Autowired
    public void setBaiDuUtils(CommonInfoService commonInfoService) {
        BaiDuUtils.commonInfoService = commonInfoService;
    }

    public static JSONObject auditBaiDuText(String content) {
        String apiKey = commonInfoService.getCommonValue(90);
        String secretKey = commonInfoService.getCommonValue(91);
        String accessToken = getAccessToken(apiKey, secretKey);
        if (StringUtils.isEmpty(accessToken)) {
            return null;
        }
        OkHttpClient HTTP_CLIENT = new OkHttpClient().newBuilder().build();
        MediaType mediaType = MediaType.parse("application/x-www-form-urlencoded");
        okhttp3.RequestBody body = RequestBody.create(mediaType, "text=" + content);
        Request request = new Request.Builder()
                .url("https://aip.baidubce.com/rest/2.0/solution/v1/text_censor/v2/user_defined?access_token=" + accessToken)
                .method("POST", body)
                .addHeader("Content-Type", "application/x-www-form-urlencoded")
                .addHeader("Accept", "application/json")
                .build();
        Response response = null;
        try {
            response = HTTP_CLIENT.newCall(request).execute();
            String string = response.body().string();
            JSONObject jsonObject = JSONObject.parseObject(string);
            return jsonObject;
        } catch (Exception e) {
            e.printStackTrace();
            log.error("百度审核内容失败：" + e.getMessage(), e);
        }
        return null;
    }

    /**
     * 从用户的AK，SK生成鉴权签名（Access Token）
     *
     * @return 鉴权签名（Access Token）
     * @throws IOException IO异常
     */
    public static String getAccessToken(String apiKey, String secretKey) {
        OkHttpClient HTTP_CLIENT = new OkHttpClient().newBuilder().build();
        MediaType mediaType = MediaType.parse("application/x-www-form-urlencoded");
        RequestBody body = RequestBody.create(mediaType, "grant_type=client_credentials&client_id=" + apiKey
                + "&client_secret=" + secretKey);
        Request request = new Request.Builder()
                .url("https://aip.baidubce.com/oauth/2.0/token")
                .method("POST", body)
                .addHeader("Content-Type", "application/x-www-form-urlencoded")
                .build();
        Response response = null;
        try {
            response = HTTP_CLIENT.newCall(request).execute();
            return new JSONObject(Integer.parseInt(response.body().string())).getString("access_token");
        } catch (IOException e) {
            e.printStackTrace();
            log.error("获取百度token失败：" + e.getMessage(), e);
        }
        return null;
    }

    /**
     * 校验ai审核结果
     * @param content
     */
    public static void checkAiExamineRes(String content) {
        JSONObject baiDuText = BaiDuUtils.auditBaiDuText(content);
        if (Objects.isNull(baiDuText)) {
            throw new SqxException("文本审核失败");
        }

        log.info("百度云审核动态内容返回值：" + baiDuText.toJSONString());

        String conclusionType = baiDuText.getString("conclusionType");
        if (!"1".equals(conclusionType)) {
            JSONArray data = baiDuText.getJSONArray("data");
            JSONArray hits = data.getJSONObject(0).getJSONArray("hits");
            JSONArray words = hits.getJSONObject(0).getJSONArray("words");
            if (!words.isEmpty()) {
                String string = words.getString(0);
                throw new SqxException("内容不合规关键词: " + string);
            } else {
                throw new SqxException("内容不合规");
            }
        }
    }
}
