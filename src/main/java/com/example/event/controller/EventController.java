package com.example.event.controller;

import com.example.event.model.Event;
import com.example.event.model.Registration;
import com.example.event.repository.EventRepository;
import com.example.event.repository.RegistrationRepository;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/events")
public class EventController {

    private final EventRepository eventRepo;
    private final RegistrationRepository regRepo;

    public EventController(EventRepository eventRepo, RegistrationRepository regRepo) {
        this.eventRepo = eventRepo;
        this.regRepo = regRepo;
    }

    @GetMapping({"", "/" , "/list"})
    public String list(Model model){
        model.addAttribute("events", eventRepo.findAll());
        return "home";
    }

    @GetMapping("/create")
    public String createForm(Model model){
        model.addAttribute("event", new Event());
        return "create-event";
    }

    @PostMapping("/create")
    public String save(@ModelAttribute Event event,
                       @RequestParam("dateTimeStr") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) String dateTimeStr){
        // parse ISO datetime from the form (e.g., 2025-10-15T18:00)
        try {
            event.setDateTime(LocalDateTime.parse(dateTimeStr));
        } catch(Exception e){
            // ignore parse error for now
        }
        eventRepo.save(event);
        return "redirect:/events/";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable Long id, Model model){
        Event e = eventRepo.findById(id).orElse(null);
        model.addAttribute("event", e);
        model.addAttribute("registrations", regRepo.findByEventId(id));
        model.addAttribute("registration", new Registration());
        return "event-details";
    }

    @PostMapping("/{id}/register")
    public String register(@PathVariable Long id, @ModelAttribute Registration registration){
        Event e = eventRepo.findById(id).orElse(null);
        if(e != null){
            registration.setEvent(e);
            regRepo.save(registration);
        }
        return "redirect:/events/" + id;
    }

    @GetMapping("/my-registrations")
    public String myRegs(Model model){
        model.addAttribute("regs", regRepo.findAll());
        return "my-registrations";
    }
}
