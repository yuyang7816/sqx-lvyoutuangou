package com.sqx.travel.notification.sender;


import com.sqx.travel.notification.core.model.NotificationRequest;

/**
 * @author chengming
 * @since 2025/9/9
 */
public interface INotificationSender {

    boolean support(String code);

    void send(NotificationRequest request);
}
