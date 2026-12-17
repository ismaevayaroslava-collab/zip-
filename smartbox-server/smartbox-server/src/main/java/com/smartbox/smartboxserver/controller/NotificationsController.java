package com.smartbox.smartboxserver.controller;

import com.smartbox.smartboxserver.entity.Notifications;
import com.smartbox.smartboxserver.service.NotificationsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin(origins = "*")
public class NotificationsController {

    @Autowired
    private NotificationsService notificationsService;

    // Получить все уведомления
    @GetMapping
    public List<Notifications> getAllNotifications() {
        return notificationsService.getAllNotifications();
    }

    // Получить уведомления клиента
    @GetMapping("/client/{clientId}")
    public List<Notifications> getNotificationsByClient(@PathVariable Integer clientId) {
        return notificationsService.getNotificationsByClient(clientId);
    }

    // Получить непрочитанные уведомления клиента
    @GetMapping("/client/{clientId}/unread")
    public List<Notifications> getUnreadNotifications(@PathVariable Integer clientId) {
        return notificationsService.getUnreadNotifications(clientId);
    }

    // Создать уведомление
    @PostMapping
    public ResponseEntity<Notifications> createNotification(@RequestBody Notifications notification) {
        Notifications newNotification = notificationsService.createNotification(notification);
        return ResponseEntity.ok(newNotification);
    }

    // Отметить уведомление как прочитанное
    @PutMapping("/{id}/read")
    public ResponseEntity<Notifications> markAsRead(@PathVariable Integer id) {
        try {
            Notifications notification = notificationsService.markAsRead(id);
            return ResponseEntity.ok(notification);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}