package com.smartbox.smartboxserver.controller;

import com.smartbox.smartboxserver.entity.BoxEvents;
import com.smartbox.smartboxserver.service.BoxEventsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
@CrossOrigin(origins = "*")
public class BoxEventsController {

    @Autowired
    private BoxEventsService boxEventsService;

    // Получить все события
    @GetMapping
    public List<BoxEvents> getAllEvents() {
        return boxEventsService.getAllEvents();
    }

    // Получить события бокса
    @GetMapping("/box/{boxId}")
    public List<BoxEvents> getEventsByBox(@PathVariable Integer boxId) {
        return boxEventsService.getEventsByBox(boxId);
    }

    // Получить последние 10 событий бокса
    @GetMapping("/box/{boxId}/recent")
    public List<BoxEvents> getRecentEvents(@PathVariable Integer boxId) {
        return boxEventsService.getRecentEvents(boxId);
    }

    // Создать событие
    @PostMapping
    public ResponseEntity<BoxEvents> createEvent(@RequestBody BoxEvents event) {
        BoxEvents newEvent = boxEventsService.createEvent(event);
        return ResponseEntity.ok(newEvent);
    }
}