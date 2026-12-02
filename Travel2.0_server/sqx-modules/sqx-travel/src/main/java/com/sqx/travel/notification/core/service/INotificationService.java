package com.sqx.travel.notification.core.service;


import com.sqx.travel.notification.core.model.NotificationRequest;

/**
 * @author chengming
 * @since 2025/9/9
 */
public interface INotificationService {

    void send(NotificationRequest request);

    void send(NotificationRequest request, String type);

    void send(NotificationRequest request, String... notificationTypes);
}
