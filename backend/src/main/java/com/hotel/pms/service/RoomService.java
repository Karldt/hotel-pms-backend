package com.hotel.pms.service;

import com.hotel.pms.model.Room;
import com.hotel.pms.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoomService {

    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    public Optional<Room> getRoomById(Long id) {
        return roomRepository.findById(id);
    }

    public Room createRoom(Room room) {
        return roomRepository.save(room);
    }

    public Room updateRoom(Long id, Room room) {
        if (!roomRepository.existsById(id)) {
            throw new RuntimeException("Habitación no encontrada con id: " + id);
        }
        room.setId(id);
        return roomRepository.save(room);
    }

    public void deleteRoom(Long id) {
        if (!roomRepository.existsById(id)) {
            throw new RuntimeException("Habitación no encontrada con id: " + id);
        }
        roomRepository.deleteById(id);
    }
}
