package org.example.exemple.Controller;

import org.example.exemple.DTO.ParticipationDTO;
import org.example.exemple.Service.ParticipationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/participations")
@CrossOrigin
public class ParticipationController {
    @Autowired
    private ParticipationService participationService;

    @GetMapping
    public List<ParticipationDTO> getAllParticipations() {
        return participationService.getAllParticipations();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ParticipationDTO> getParticipationById(@PathVariable Long id) {
        ParticipationDTO participation = participationService.getParticipationById(id);
        return participation != null ? ResponseEntity.ok(participation) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<ParticipationDTO> createParticipation(@RequestBody ParticipationDTO participationDTO) {
        ParticipationDTO created = participationService.createParticipation(participationDTO);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ParticipationDTO> updateParticipation(@PathVariable Long id, @RequestBody ParticipationDTO participationDTO) {
        ParticipationDTO updated = participationService.updateParticipation(id, participationDTO);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteParticipation(@PathVariable Long id) {
        participationService.deleteParticipation(id);
        return ResponseEntity.noContent().build();
    }
}

