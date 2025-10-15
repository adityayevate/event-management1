package com.example.event.model;

import jakarta.persistence.*;

@Entity
public class Registration {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String attendeeName;
    private String email;

    @ManyToOne
    private Event event;

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getAttendeeName() { return attendeeName; }
    public void setAttendeeName(String attendeeName) { this.attendeeName = attendeeName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Event getEvent() { return event; }
    public void setEvent(Event event) { this.event = event; }
}
