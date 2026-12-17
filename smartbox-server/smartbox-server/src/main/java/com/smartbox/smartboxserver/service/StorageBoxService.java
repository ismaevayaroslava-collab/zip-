package com.smartbox.smartboxserver.service;

import com.smartbox.smartboxserver.entity.StorageBox;
import com.smartbox.smartboxserver.repository.StorageBoxRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StorageBoxService {

    @Autowired
    private StorageBoxRepository storageBoxRepository;

    // Получить все боксы
    public List<StorageBox> getAllBoxes() {
        return storageBoxRepository.findAll();
    }

    // Получить бокс по ID
    public Optional<StorageBox> getBoxById(Integer id) {
        return storageBoxRepository.findById(id);
    }

    // Получить свободные боксы
    public List<StorageBox> getAvailableBoxes() {
        return storageBoxRepository.findByStatus_StatusName("Свободен");
    }

    // Получить боксы по типу
    public List<StorageBox> getBoxesByType(StorageBox.BoxType boxType) {
        return storageBoxRepository.findByBoxType(boxType);
    }

    // Найти бокс по номеру
    public StorageBox getBoxByNumber(String boxNumber) {
        return storageBoxRepository.findByBoxNumber(boxNumber);
    }

    // Создать новый бокс
    public StorageBox createBox(StorageBox box) {
        return storageBoxRepository.save(box);
    }

    // Обновить бокс
    public StorageBox updateBox(Integer id, StorageBox boxDetails) {
        StorageBox box = storageBoxRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Бокс не найден"));

        box.setBoxNumber(boxDetails.getBoxNumber());
        box.setBoxType(boxDetails.getBoxType());
        box.setArea(boxDetails.getArea());
        box.setPricePerMonth(boxDetails.getPricePerMonth());
        box.setStatus(boxDetails.getStatus());

        return storageBoxRepository.save(box);
    }

    // Удалить бокс
    public void deleteBox(Integer id) {
        StorageBox box = storageBoxRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Бокс не найден"));
        storageBoxRepository.delete(box);
    }
}