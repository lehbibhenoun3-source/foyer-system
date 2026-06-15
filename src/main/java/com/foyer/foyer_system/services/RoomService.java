package com.foyer.foyer_system.services;

import com.foyer.foyer_system.dto.RoomDTO;
import com.foyer.foyer_system.entities.Room;
import com.foyer.foyer_system.entities.RoomType;

import java.util.List;

public interface RoomService {

   List<Room> search(RoomType type, Integer floor);

   RoomDTO addRoom(Room room);

   List<RoomDTO> getAllRooms();

   RoomDTO getRoomById(Long id);

   Room getRoomByIdEntity(Long id);

   RoomDTO updateRoom(Long id, Room room);

   void deleteRoom(Long id);
}