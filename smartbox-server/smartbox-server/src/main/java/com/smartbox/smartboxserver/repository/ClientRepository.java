package com.smartbox.smartboxserver.repository;

import com.smartbox.smartboxserver.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<Client, Integer> {

    // Найти клиента по email
    Optional<Client> findByEmail(String email);

    // Найти клиента по телефону
    Optional<Client> findByPhone(String phone);

    // Проверить, существует ли клиент с таким email
    boolean existsByEmail(String email);

    // Проверить, существует ли клиент с таким телефоном
    boolean existsByPhone(String phone);
}