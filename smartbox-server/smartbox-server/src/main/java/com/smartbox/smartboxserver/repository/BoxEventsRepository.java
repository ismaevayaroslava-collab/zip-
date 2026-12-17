package com.smartbox.smartboxserver.repository;

import com.smartbox.smartboxserver.entity.BoxEvents;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BoxEventsRepository extends JpaRepository<BoxEvents, Integer> {

    // Найти события бокса
    List<BoxEvents> findByBox_BoxId(Integer boxId);

    // Найти последние события бокса
    List<BoxEvents> findTop10ByBox_BoxIdOrderByEventTimeDesc(Integer boxId);
}