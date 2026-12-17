package com.smartbox.smartboxserver.repository;

import com.smartbox.smartboxserver.entity.Notifications;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationsRepository extends JpaRepository<Notifications, Integer> {

    // Найти уведомления клиента
    List<Notifications> findByClient_ClientId(Integer clientId);

    // Найти непрочитанные уведомления клиента
    List<Notifications> findByClient_ClientIdAndIsReadFalse(Integer clientId);
}