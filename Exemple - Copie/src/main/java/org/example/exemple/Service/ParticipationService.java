package org.example.exemple.Service;

import org.example.exemple.DTO.ParticipationDTO;
import java.util.List;

public interface ParticipationService {
    List<ParticipationDTO> getAllParticipations();
    ParticipationDTO getParticipationById(Long id);
    ParticipationDTO createParticipation(ParticipationDTO participationDTO);
    ParticipationDTO updateParticipation(Long id, ParticipationDTO participationDTO);
    void deleteParticipation(Long id);
}

