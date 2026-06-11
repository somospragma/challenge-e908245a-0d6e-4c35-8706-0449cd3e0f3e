package com.pragma.application;

import com.pragma.events.Event;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class EventProcessor {
    public Flux<Event> processEvents(Flux<Event> events) {
        return events.filter(event ->!event.getStatus().equals("error"))
                     .map(event -> {
                          event.setStatus("processed");
                          return event;
                      })
                     .onErrorResume(throwable -> Flux.empty());
    }
}