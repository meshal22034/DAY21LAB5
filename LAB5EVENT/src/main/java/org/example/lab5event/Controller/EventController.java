package org.example.lab5event.Controller;

import org.example.lab5event.Api.ApiResponse;
import org.example.lab5event.Modle.Event;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/event")
public class EventController {
    ArrayList<Event> events = new ArrayList<>();

    @PostMapping("/add")
    public ApiResponse add(@RequestBody Event event) {
        events.add(event);
        return new ApiResponse("Event added successfully");
    }

    @GetMapping("/get")
    public ArrayList<Event> getEvents() {
        return events;
    }

    @PutMapping("/update/{index}")
    public ApiResponse update(@PathVariable int index, @RequestBody Event event) {
        events.set(index, event);
        return new ApiResponse("Event updated successfully");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse delete(@PathVariable int index) {
        events.remove(index);
        return new ApiResponse("Event deleted successfully");
    }

    @PutMapping("/capacity/{index}")
    public ApiResponse changeCapacity(@PathVariable int index, @RequestBody int capacity) {
        Event e = events.get(index);
        e.setCapacity(capacity);
        return new ApiResponse("Capacity updated successfully");
    }

    @GetMapping("/search/{id}")
    public Event searchById(@PathVariable int id) {
        for (Event e : events) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }

}
