package com.sqx.common.redis.utils;

import com.alibaba.fastjson2.JSONObject;
import com.sqx.common.core.exception.BizException;
import lombok.extern.slf4j.Slf4j;

/**
 * @author chengming
 * @since 2025/5/14
 */
@Slf4j
public class ConfigUtil {
    public static String getConfigValue(String paramKey) {
        String key = RedisKeys.COMMON_INFO_KEY + paramKey;
        if (!RedisUtil.hasKey(key)) {
            log.error("配置【{}】不存在", paramKey);
            throw new BizException("配置不存在");
        }

        String config = RedisUtil.getCacheObject(key);
        JSONObject configJson = JSONObject.parseObject(config);
        return configJson.getString("value");
    }
}
