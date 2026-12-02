package com.sqx.travel.mail;

import com.sqx.common.redis.utils.ConfigUtil;
import org.springframework.stereotype.Component;

/**
 * @author chengming
 * @since 2025/4/29
 * 邮件发送服务
 */
@Component
public class MailService {

    /**
     * 发送文本邮件
     * @param to 收件方
     * @param subject 主题
     * @param content 邮件内容
     */
    public void sendTextMail(String to, String subject, String content) {
        String host = ConfigUtil.getConfigValue(MailCodeConstant.MAIL_HOST);
        String port = ConfigUtil.getConfigValue(MailCodeConstant.MAIL_PORT);
        String fromUser = ConfigUtil.getConfigValue(MailCodeConstant.MAIL_SEND_MAIL);
        String password = ConfigUtil.getConfigValue(MailCodeConstant.MAIL_AUTH_CODE);

        EmailUtil.sendTextEmail(host, port, fromUser, password, to, subject, content);
    }
}
