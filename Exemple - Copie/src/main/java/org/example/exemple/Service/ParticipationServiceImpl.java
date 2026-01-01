package org.example.exemple.Service;

import org.example.exemple.DTO.ParticipationDTO;
import org.example.exemple.Entities.Participation;
import org.example.exemple.Entities.Event;
import org.example.exemple.mappers.ParticipationMapper;
import org.example.exemple.repository.ParticipationRepository;
import org.example.exemple.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ParticipationServiceImpl implements ParticipationService {
    @Autowired
    private ParticipationRepository participationRepository;
    @Autowired
    private EventRepository eventRepository;

    @Override
    public List<ParticipationDTO> getAllParticipations() {
        return ParticipationMapper.toDTOList(participationRepository.findAll());
    }

    @Override
    public ParticipationDTO getParticipationById(Long id) {
        Optional<Participation> participation = participationRepository.findById(id);
        return participation.map(ParticipationMapper::toDTO).orElse(null);
    }

    @Override
    public ParticipationDTO createParticipation(ParticipationDTO participationDTO) {
        Event event = eventRepository.findById(participationDTO.getEventId()).orElse(null);
        Participation participation = ParticipationMapper.toEntity(participationDTO, event);
        Participation saved = participationRepository.save(participation);
        return ParticipationMapper.toDTO(saved);
    }

    @Override
    public ParticipationDTO updateParticipation(Long id, ParticipationDTO participationDTO) {
        Optional<Participation> existing = participationRepository.findById(id);
        if (existing.isPresent()) {
            Event event = eventRepository.findById(participationDTO.getEventId()).orElse(null);
            Participation participation = ParticipationMapper.toEntity(participationDTO, event);
            participation.setId(id);
            Participation updated = participationRepository.save(participation);
            return ParticipationMapper.toDTO(updated);
        }
        return null;
    }

    @Override
    public void deleteParticipation(Long id) {
        participationRepository.deleteById(id);
    }
}

