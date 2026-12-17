package com.smartbox.smartboxserver.controller;

import com.smartbox.smartboxserver.entity.StorageBox;
import com.smartbox.smartboxserver.service.StorageBoxService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/boxes")
@CrossOrigin(origins = "*")
public class StorageBoxController {

    @Autowired
    private StorageBoxService storageBoxService;

    // Получить все боксы
    @GetMapping
    public List<StorageBox> getAllBoxes() {
        return storageBoxService.getAllBoxes();
    }

    // Получить бокс по ID
    @GetMapping("/{id}")
    public ResponseEntity<StorageBox> getBoxById(@PathVariable Integer id) {
        Optional<StorageBox> box = storageBoxService.getBoxById(id);
        return box.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Получить свободные боксы
    @GetMapping("/available")
    public List<StorageBox> getAvailableBoxes() {
        return storageBoxService.getAvailableBoxes();
    }

    // Получить боксы по типу
    @GetMapping("/type/{boxType}")
    public List<StorageBox> getBoxesByType(@PathVariable StorageBox.BoxType boxType) {
        return storageBoxService.getBoxesByType(boxType);
    }

    // Найти бокс по номеру
    @GetMapping("/number/{boxNumber}")
    public ResponseEntity<StorageBox> getBoxByNumber(@PathVariable String boxNumber) {
        StorageBox box = storageBoxService.getBoxByNumber(boxNumber);
        if (box != null) {
            return ResponseEntity.ok(box);
        }
        return ResponseEntity.notFound().build();
    }

    // Создать новый бокс
    @PostMapping
    public ResponseEntity<StorageBox> createBox(@RequestBody StorageBox box) {
        StorageBox newBox = storageBoxService.createBox(box);
        return ResponseEntity.ok(newBox);
    }

    // Обновить бокс
    @PutMapping("/{id}")
    public ResponseEntity<StorageBox> updateBox(@PathVariable Integer id, @RequestBody StorageBox box) {
        try {
            StorageBox updatedBox = storageBoxService.updateBox(id, box);
            return ResponseEntity.ok(updatedBox);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Удалить бокс
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBox(@PathVariable Integer id) {
        try {
            storageBoxService.deleteBox(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}