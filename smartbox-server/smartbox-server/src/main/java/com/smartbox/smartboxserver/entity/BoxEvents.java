package com.smartbox.smartboxserver.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "boxevents")
public class BoxEvents {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Event_ID")
    private Integer eventId;

    @ManyToOne
    @JoinColumn(name = "Box_ID", nullable = false)
    private StorageBox box;

    @Enumerated(EnumType.STRING)
    @Column(name = "EventType", nullable = false)
    private EventType eventType;

    @Column(name = "EventDescription", columnDefinition = "TEXT")
    private String eventDescription;

    @Column(name = "EventTime")
    private LocalDateTime eventTime;

    @Column(name = "CreatedAt")
    private LocalDateTime createdAt;

    public enum EventType {
        door_opened, door_closed, motion_detected, temperature_alert
    }

    public BoxEvents() {
    }

    // Геттеры и сеттеры
    public Integer getEventId() { return eventId; }
    public void setEventId(Integer eventId) { this.eventId = eventId; }

    public StorageBox getBox() { return box; }
    public void setBox(StorageBox box) { this.box = box; }

    public EventType getEventType() { return eventType; }
    public void setEventType(EventType eventType) { this.eventType = eventType; }

    public String getEventDescription() { return eventDescription; }
    public void setEventDescription(String eventDescription) { this.eventDescription = eventDescription; }

    public LocalDateTime getEventTime() { return eventTime; }
    public void setEventTime(LocalDateTime eventTime) { this.eventTime = eventTime; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}