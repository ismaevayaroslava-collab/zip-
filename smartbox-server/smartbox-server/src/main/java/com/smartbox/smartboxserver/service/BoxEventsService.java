package com.smartbox.smartboxserver.service;

import com.smartbox.smartboxserver.entity.BoxEvents;
import com.smartbox.smartboxserver.repository.BoxEventsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BoxEventsService {

    @Autowired
    private BoxEventsRepository boxEventsRepository;

    // Получить все события
    public List<BoxEvents> getAllEvents() {
        return boxEventsRepository.findAll();
    }

    // Получить события бокса
    public List<BoxEvents> getEventsByBox(Integer boxId) {
        return boxEventsRepository.findByBox_BoxId(boxId);
    }

    // Получить последние 10 событий бокса
    public List<BoxEvents> getRecentEvents(Integer boxId) {
        return boxEventsRepository.findTop10ByBox_BoxIdOrderByEventTimeDesc(boxId);
    }

    // Создать событие
    public BoxEvents createEvent(BoxEvents event) {
        return boxEventsRepository.save(event);
    }
}