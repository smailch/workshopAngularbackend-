package org.example.exemple.mappers;

import org.example.exemple.DTO.ParticipationDTO;
import org.example.exemple.Entities.Participation;
import org.example.exemple.Entities.Event;
import java.util.List;
import java.util.stream.Collectors;

public class ParticipationMapper {
    public static ParticipationDTO toDTO(Participation participation) {
        if (participation == null) return null;
        ParticipationDTO dto = new ParticipationDTO();
        dto.setId(participation.getId());
        dto.setUserId(participation.getUserId());
        dto.setEventId(participation.getEvent() != null ? participation.getEvent().getId() : null);
        dto.setEmailParticipant(participation.getEmailParticipant());
        dto.setNbPlaces(participation.getNbPlaces());
        dto.setStatus(participation.getStatus());
        dto.setRegistrationDate(participation.getRegistrationDate());
        return dto;
    }

    public static Participation toEntity(ParticipationDTO dto, Event event) {
        if (dto == null) return null;
        Participation participation = new Participation();
        participation.setId(dto.getId());
        participation.setUserId(dto.getUserId());
        participation.setEvent(event);
        participation.setEmailParticipant(dto.getEmailParticipant());
        participation.setNbPlaces(dto.getNbPlaces());
        participation.setStatus(dto.getStatus());
        participation.setRegistrationDate(dto.getRegistrationDate());
        return participation;
    }

    public static List<ParticipationDTO> toDTOList(List<Participation> participations) {
        return participations.stream().map(ParticipationMapper::toDTO).collect(Collectors.toList());
    }
}
