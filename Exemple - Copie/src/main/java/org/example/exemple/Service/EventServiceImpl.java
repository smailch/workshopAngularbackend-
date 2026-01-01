package org.example.exemple.Service;

import org.example.exemple.DTO.EventDTO;
import org.example.exemple.Entities.Event;
import org.example.exemple.mappers.EventMapper;
import org.example.exemple.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EventServiceImpl implements EventService {
    @Autowired
    private EventRepository eventRepository;

    @Override
    public List<EventDTO> getAllEvents() {
        return EventMapper.toDTOList(eventRepository.findAll());
    }

    @Override
    public EventDTO getEventById(Long id) {
        Optional<Event> event = eventRepository.findById(id);
        return event.map(EventMapper::toDTO).orElse(null);
    }

    @Override
    public EventDTO createEvent(EventDTO eventDTO) {
        Event event = EventMapper.toEntity(eventDTO);
        Event saved = eventRepository.save(event);
        return EventMapper.toDTO(saved);
    }

    @Override
    public EventDTO updateEvent(Long id, EventDTO eventDTO) {
        Optional<Event> existing = eventRepository.findById(id);
        if (existing.isPresent()) {
            Event event = EventMapper.toEntity(eventDTO);
            event.setId(id);
            Event updated = eventRepository.save(event);
            return EventMapper.toDTO(updated);
        }
        return null;
    }

    @Override
    public void deleteEvent(Long id) {
        eventRepository.deleteById(id);
    }
}
