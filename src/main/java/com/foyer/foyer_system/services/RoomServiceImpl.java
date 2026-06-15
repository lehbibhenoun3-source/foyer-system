package com.foyer.foyer_system.services;

import com.foyer.foyer_system.dto.RoomDTO;
import com.foyer.foyer_system.entities.Room;
import com.foyer.foyer_system.entities.RoomType;
import com.foyer.foyer_system.repositories.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;

    private RoomDTO mapToDTO(Room room) {

        return new RoomDTO(
                room.getId(),
                room.getRoomNumber(),
                room.getType().name(),
                room.getFloor(),
                room.getCapacity()
        );
    }

    @Override
    public List<Room> search(RoomType type, Integer floor) {

        if(type != null && floor != null) {
            return roomRepository.findByTypeAndFloor(type, floor);
        }

        if(type != null) {
            return roomRepository.findByType(type);
        }

        if(floor != null) {
            return roomRepository.findByFloor(floor);
        }

        return roomRepository.findAll();
    }

    @Override
    public RoomDTO addRoom(Room room) {

        Room saved = roomRepository.save(room);

        return mapToDTO(saved);
    }

    @Override
    public List<RoomDTO> getAllRooms() {

        return roomRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public RoomDTO getRoomById(Long id) {

        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        return mapToDTO(room);
    }

    @Override
    public RoomDTO updateRoom(Long id, Room room) {

        Room existing = roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        existing.setRoomNumber(room.getRoomNumber());
        existing.setType(room.getType());
        existing.setCapacity(room.getCapacity());

        Room updated = roomRepository.save(existing);

        return mapToDTO(updated);
    }

    @Override
    public void deleteRoom(Long id) {

        roomRepository.deleteById(id);
    }
    @Override
    public Room getRoomByIdEntity(Long id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found"));
    }
}