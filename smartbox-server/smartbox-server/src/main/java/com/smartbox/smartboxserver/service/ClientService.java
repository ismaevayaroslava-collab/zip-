
package com.smartbox.smartboxserver.service;

import com.smartbox.smartboxserver.entity.Client;
import com.smartbox.smartboxserver.dto.RegisterRequest;
import com.smartbox.smartboxserver.repository.ClientRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Получить всех клиентов

    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    // Получить клиента по ID

    public Optional<Client> getClientById(Integer id) {
        return clientRepository.findById(id);
    }

    // Найти клиента по email

    public Optional<Client> getClientByEmail(String email) {
        return clientRepository.findByEmail(email);
    }

    // Найти клиента по телефону

    public Optional<Client> getClientByPhone(String phone) {
        return clientRepository.findByPhone(phone);
    }

    // Регистрация нового клиента

    public Client createClient(RegisterRequest request) {

        if (request.getFullName() == null ||
                request.getFullName().isBlank()) {
            throw new IllegalArgumentException("Введите ФИО");
        }

        if (request.getEmail() == null ||
                request.getEmail().isBlank()) {
            throw new IllegalArgumentException("Введите email");
        }

        if (request.getPhone() == null ||
                request.getPhone().isBlank()) {
            throw new IllegalArgumentException("Введите телефон");
        }

        if (request.getPassword() == null ||
                request.getPassword().length() < 8) {
            throw new IllegalArgumentException("Некорректный пароль");
        }

        String email = request.getEmail().trim().toLowerCase();
        String phone = request.getPhone().trim();

        if (clientRepository.existsByEmail(email)) {
            throw new IllegalArgumentException(
                    "Клиент с таким email уже существует"
            );
        }

        if (clientRepository.existsByPhone(phone)) {
            throw new IllegalArgumentException(
                    "Клиент с таким телефоном уже существует"
            );
        }

        Client client = new Client();

        client.setFullName(request.getFullName().trim());
        client.setEmail(email);
        client.setPhone(phone);
        client.setAddress(request.getAddress());

        // Сохранение паспортных данных
        client.setPassportData(request.getPassportData());

        // Хранение только BCrypt-хеша
        client.setPasswordHash(
                passwordEncoder.encode(request.getPassword())
        );

        return clientRepository.save(client);
    }

    // Авторизация клиента

    public Optional<Client> authenticateClient(
            String email,
            String password
    ) {

        if (email == null || password == null) {
            return Optional.empty();
        }

        Optional<Client> client =
                clientRepository.findByEmail(
                        email.trim().toLowerCase()
                );

        if (client.isPresent()) {

            String passwordHash =
                    client.get().getPasswordHash();

            if (passwordHash != null &&
                    passwordEncoder.matches(password, passwordHash)) {
                return client;
            }
        }

        return Optional.empty();
    }

    // Обновление клиента

    public Client updateClient(
            Integer id,
            Client clientDetails
    ) {

        Client client = clientRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Клиент не найден"));

        client.setFullName(clientDetails.getFullName());
        client.setEmail(clientDetails.getEmail());
        client.setPhone(clientDetails.getPhone());
        client.setAddress(clientDetails.getAddress());

        return clientRepository.save(client);
    }

    // Удаление клиента

    public void deleteClient(Integer id) {

        Client client = clientRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Клиент не найден"));

        clientRepository.delete(client);
    }
}
