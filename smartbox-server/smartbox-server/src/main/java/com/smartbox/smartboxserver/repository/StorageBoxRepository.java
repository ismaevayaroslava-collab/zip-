package com.smartbox.smartboxserver.repository;

import com.smartbox.smartboxserver.entity.StorageBox;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StorageBoxRepository extends JpaRepository<StorageBox, Integer> {

    // Найти все свободные боксы
    List<StorageBox> findByStatus_StatusName(String statusName);

    // Найти боксы по типу
    List<StorageBox> findByBoxType(StorageBox.BoxType boxType);

    // Найти бокс по номеру
    StorageBox findByBoxNumber(String boxNumber);
}