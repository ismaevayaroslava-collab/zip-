
package com.smartbox.smartboxserver.controller;

import com.smartbox.smartboxserver.entity.Client;
import com.smartbox.smartboxserver.dto.ClientResponse;
import com.smartbox.smartboxserver.dto.RegisterRequest;
import com.smartbox.smartboxserver.service.ClientService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/clients")
@CrossOrigin(origins = "*")
public class ClientController {

    @Autowired
    private ClientService clientService;

    // Получить всех клиентов

    @GetMapping
    public List<ClientResponse> getAllClients() {

        return clientService.getAllClients()
                .stream()
                .map(ClientResponse::new)
                .collect(Collectors.toList());
    }

    // Получить клиента по ID

    @GetMapping("/{id}")
    public ResponseEntity<ClientResponse> getClientById(
            @PathVariable Integer id) {

        Optional<Client> client =
                clientService.getClientById(id);

        return client.map(value ->
                ResponseEntity.ok(new ClientResponse(value))
        ).orElseGet(() ->
                ResponseEntity.notFound().build()
        );
    }

    // Регистрация

    @PostMapping("/register")
    public ResponseEntity<ClientResponse> registerClient(
            @RequestBody RegisterRequest request) {

        try {

            Client newClient =
                    clientService.createClient(request);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(new ClientResponse(newClient));

        } catch (IllegalArgumentException e) {

            return ResponseEntity
                    .badRequest()
                    .build();

        }
    }

    // Авторизация

    @PostMapping("/login")
    public ResponseEntity<ClientResponse> loginClient(
            @RequestBody LoginRequest request) {

        if (request == null ||
                request.getEmail() == null ||
                request.getPassword() == null) {

            return ResponseEntity.badRequest().build();
        }

        Optional<Client> client =
                clientService.authenticateClient(
                        request.getEmail(),
                        request.getPassword()
                );

        if (client.isPresent()) {

            return ResponseEntity.ok(
                    new ClientResponse(client.get())
            );
        }

        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .build();
    }

    // Обновление профиля

    @PutMapping("/{id}")
    public ResponseEntity<ClientResponse> updateClient(
            @PathVariable Integer id,
            @RequestBody Client client) {

        try {

            Client updatedClient =
                    clientService.updateClient(id, client);

            return ResponseEntity.ok(
                    new ClientResponse(updatedClient)
            );

        } catch (RuntimeException e) {

            return ResponseEntity.notFound().build();
        }
    }

    // Удаление клиента

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClient(
            @PathVariable Integer id) {

        try {

            clientService.deleteClient(id);

            return ResponseEntity.noContent().build();

        } catch (RuntimeException e) {

            return ResponseEntity.notFound().build();
        }
    }

    // DTO авторизации

    public static class LoginRequest {

        private String email;
        private String password;

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }
    }
}
