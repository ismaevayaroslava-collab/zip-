package com.smartbox.smartboxserver.service;

import com.smartbox.smartboxserver.entity.Notifications;
import com.smartbox.smartboxserver.repository.NotificationsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NotificationsService {

    @Autowired
    private NotificationsRepository notificationsRepository;

    // Получить все уведомления
    public List<Notifications> getAllNotifications() {
        return notificationsRepository.findAll();
    }

    // Получить уведомления клиента
    public List<Notifications> getNotificationsByClient(Integer clientId) {
        return notificationsRepository.findByClient_ClientId(clientId);
    }

    // Получить непрочитанные уведомления клиента
    public List<Notifications> getUnreadNotifications(Integer clientId) {
        return notificationsRepository.findByClient_ClientIdAndIsReadFalse(clientId);
    }

    // Создать уведомление
    public Notifications createNotification(Notifications notification) {
        return notificationsRepository.save(notification);
    }

    // Отметить уведомление как прочитанное
    public Notifications markAsRead(Integer id) {
        Notifications notification = notificationsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Уведомление не найдено"));
        notification.setIsRead(true);
        return notificationsRepository.save(notification);
    }
}