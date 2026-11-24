package com.hotel.pms.service;

import com.hotel.pms.model.Room;
import com.hotel.pms.repository.RoomRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Tests unitarios para RoomService.
 * Verifica la lógica de negocio de gestión de habitaciones.
 */
@ExtendWith(MockitoExtension.class)
class RoomServiceTest {

    @Mock
    private RoomRepository roomRepository;

    @InjectMocks
    private RoomService roomService;

    private Room sampleRoom;

    @BeforeEach
    void setUp() {
        // Configuración inicial antes de cada test
        sampleRoom = new Room();
        sampleRoom.setId(1L);
        sampleRoom.setRoomNumber("101");
        sampleRoom.setRoomType(Room.RoomType.INDIVIDUAL);
        sampleRoom.setFloor(1);
        sampleRoom.setCapacity(2);
        sampleRoom.setPricePerNight(new BigDecimal("150000.00"));
        sampleRoom.setStatus(Room.RoomStatus.DISPONIBLE);
        sampleRoom.setDescription("Habitación con vista al jardín");
    }

    @Test
    void getAllRooms_ShouldReturnListOfRooms() {
        // Arrange
        when(roomRepository.findAll()).thenReturn(Arrays.asList(sampleRoom));

        // Act
        List<Room> rooms = roomService.getAllRooms();

        // Assert
        assertNotNull(rooms);
        assertEquals(1, rooms.size());
        assertEquals("101", rooms.get(0).getRoomNumber());
        verify(roomRepository, times(1)).findAll();
    }

    @Test
    void getRoomById_WhenRoomExists_ShouldReturnRoom() {
        // Arrange
        when(roomRepository.findById(1L)).thenReturn(Optional.of(sampleRoom));

        // Act
        Optional<Room> foundRoom = roomService.getRoomById(1L);

        // Assert
        assertTrue(foundRoom.isPresent());
        assertEquals("101", foundRoom.get().getRoomNumber());
        verify(roomRepository, times(1)).findById(1L);
    }

    @Test
    void getRoomById_WhenRoomDoesNotExist_ShouldReturnEmpty() {
        // Arrange
        when(roomRepository.findById(99L)).thenReturn(Optional.empty());

        // Act
        Optional<Room> foundRoom = roomService.getRoomById(99L);

        // Assert
        assertFalse(foundRoom.isPresent());
        verify(roomRepository, times(1)).findById(99L);
    }

    @Test
    void createRoom_ShouldSaveAndReturnRoom() {
        // Arrange
        when(roomRepository.save(any(Room.class))).thenReturn(sampleRoom);

        // Act
        Room createdRoom = roomService.createRoom(sampleRoom);

        // Assert
        assertNotNull(createdRoom);
        assertEquals("101", createdRoom.getRoomNumber());
        verify(roomRepository, times(1)).save(sampleRoom);
    }

    @Test
    void updateRoom_WhenRoomExists_ShouldUpdateAndReturnRoom() {
        // Arrange
        when(roomRepository.existsById(1L)).thenReturn(true);
        when(roomRepository.save(any(Room.class))).thenReturn(sampleRoom);

        // Act
        Room updatedRoom = roomService.updateRoom(1L, sampleRoom);

        // Assert
        assertNotNull(updatedRoom);
        assertEquals(1L, updatedRoom.getId());
        verify(roomRepository, times(1)).existsById(1L);
        verify(roomRepository, times(1)).save(sampleRoom);
    }

    @Test
    void updateRoom_WhenRoomDoesNotExist_ShouldThrowException() {
        // Arrange
        when(roomRepository.existsById(99L)).thenReturn(false);

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            roomService.updateRoom(99L, sampleRoom);
        });

        assertEquals("Habitación no encontrada con id: 99", exception.getMessage());
        verify(roomRepository, times(1)).existsById(99L);
        verify(roomRepository, never()).save(any(Room.class));
    }

    @Test
    void deleteRoom_WhenRoomExists_ShouldDeleteRoom() {
        // Arrange
        when(roomRepository.existsById(1L)).thenReturn(true);
        doNothing().when(roomRepository).deleteById(1L);

        // Act
        roomService.deleteRoom(1L);

        // Assert
        verify(roomRepository, times(1)).existsById(1L);
        verify(roomRepository, times(1)).deleteById(1L);
    }

    @Test
    void deleteRoom_WhenRoomDoesNotExist_ShouldThrowException() {
        // Arrange
        when(roomRepository.existsById(99L)).thenReturn(false);

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            roomService.deleteRoom(99L);
        });

        assertEquals("Habitación no encontrada con id: 99", exception.getMessage());
        verify(roomRepository, times(1)).existsById(99L);
        verify(roomRepository, never()).deleteById(99L);
    }
}
