package com.foyer.foyer_system.services;

import com.foyer.foyer_system.dto.AffectationDTO;
import com.foyer.foyer_system.entities.Affectation;
import com.foyer.foyer_system.entities.Room;
import com.foyer.foyer_system.entities.Status;
import com.foyer.foyer_system.entities.Student;
import com.foyer.foyer_system.exceptions.BusinessException;
import com.foyer.foyer_system.repositories.AffectationRepository;
import com.foyer.foyer_system.repositories.RoomRepository;
import com.foyer.foyer_system.repositories.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AffectationServiceImpl implements AffectationService {

    private final AffectationRepository affectationRepository;
    private final StudentRepository studentRepository;
    private final RoomRepository roomRepository;

    private AffectationDTO mapToDTO(Affectation a) {

        AffectationDTO dto = new AffectationDTO();

        dto.setId(a.getId());

        if (a.getStudent() != null) {
            dto.setStudentId(a.getStudent().getId());
            dto.setStudentName(
                    a.getStudent().getFirstName() + " " + a.getStudent().getLastName()
            );
        }

        if (a.getRoom() != null) {
            dto.setRoomId(a.getRoom().getId());
            dto.setRoomNumber(a.getRoom().getRoomNumber());
        }

        dto.setStatus(a.getStatus());

        return dto;
    }

    @Override
    public AffectationDTO addAffectation(AffectationDTO dto) {

        Student student = studentRepository.findById(dto.getStudentId())
                .orElseThrow(() -> new BusinessException("Student not found"));

        Room room = roomRepository.findById(dto.getRoomId())
                .orElseThrow(() -> new BusinessException("Room not found"));

        if (affectationRepository.existsByStudentId(student.getId())) {
            throw new BusinessException(
                    "This student already has a room assignment"
            );
        }

        long currentOccupants =
                affectationRepository.countByRoomId(room.getId());

        if (currentOccupants >= room.getCapacity()) {
            throw new BusinessException(
                    "This room is already full"
            );
        }

        Affectation a = new Affectation();

        a.setStudent(student);
        a.setRoom(room);
        a.setStatus(Status.PENDING);

        return mapToDTO(affectationRepository.save(a));
    }

    @Override
    public List<AffectationDTO> getAllAffectations() {
        return affectationRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public AffectationDTO getAffectationById(Long id) {

        Affectation a = affectationRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Affectation not found"));

        return mapToDTO(a);
    }

    @Override
    public void deleteAffectation(Long id) {
        affectationRepository.deleteById(id);
    }

    @Override
    public AffectationDTO approveAffectation(Long id) {

        Affectation a = affectationRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Affectation not found"));

        a.setStatus(Status.APPROVED);

        return mapToDTO(affectationRepository.save(a));
    }

    @Override
    public AffectationDTO rejectAffectation(Long id) {

        Affectation a = affectationRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Affectation not found"));

        a.setStatus(Status.REJECTED);

        return mapToDTO(affectationRepository.save(a));
    }

    @Override
    public AffectationDTO setPending(Long id) {

        Affectation a = affectationRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Affectation not found"));

        a.setStatus(Status.PENDING);

        return mapToDTO(affectationRepository.save(a));
    }
    @Override
    public AffectationDTO updateAffectation(Long id, AffectationDTO dto) {

        Affectation a = affectationRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Affectation not found"));

        Student student = studentRepository.findById(dto.getStudentId())
                .orElseThrow(() -> new BusinessException("Student not found"));

        Room room = roomRepository.findById(dto.getRoomId())
                .orElseThrow(() -> new BusinessException("Room not found"));

        a.setStudent(student);
        a.setRoom(room);
        a.setStatus(dto.getStatus());

        return mapToDTO(affectationRepository.save(a));
    }
}