package com.foyer.foyer_system.repositories;

import com.foyer.foyer_system.entities.Room;
import com.foyer.foyer_system.entities.RoomType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findByTypeAndFloor(RoomType type, Integer floor);

    List<Room> findByType(RoomType type);

    List<Room> findByFloor(Integer floor);

}
