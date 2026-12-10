package com.fullstackproject.stayscape.repository;

import com.fullstackproject.stayscape.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room,Long> {
}
