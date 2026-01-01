package org.example.exemple.mappers;

import org.example.exemple.DTO.EventDTO;
import org.example.exemple.Entities.Event;
import java.util.List;
import java.util.stream.Collectors;

public class EventMapper {
    public static EventDTO toDTO(Event event) {
        if (event == null) return null;
        EventDTO dto = new EventDTO();
        dto.setId(event.getId());
        dto.setTitle(event.getTitle());
        dto.setDescription(event.getDescription());
        dto.setDate(event.getDate());
        dto.setPlace(event.getPlace());
        dto.setPrice(event.getPrice());
        dto.setOrganizerId(event.getOrganizerId());
        dto.setImageUrl(event.getImageUrl());
        dto.setNbPlaces(event.getNbPlaces());
        dto.setNbLikes(event.getNbLikes());
        dto.setDomaines(event.getDomaines());
        return dto;
    }

    public static Event toEntity(EventDTO dto) {
        if (dto == null) return null;
        Event event = new Event();
        event.setId(dto.getId());
        event.setTitle(dto.getTitle());
        event.setDescription(dto.getDescription());
        event.setDate(dto.getDate());
        event.setPlace(dto.getPlace());
        event.setPrice(dto.getPrice());
        event.setOrganizerId(dto.getOrganizerId());
        event.setImageUrl(dto.getImageUrl());
        event.setNbPlaces(dto.getNbPlaces());
        event.setNbLikes(dto.getNbLikes());
        event.setDomaines(dto.getDomaines());
        return event;
    }

    public static List<EventDTO> toDTOList(List<Event> events) {
        return events.stream().map(EventMapper::toDTO).collect(Collectors.toList());
    }
}

