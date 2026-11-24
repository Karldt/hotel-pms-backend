package com.hotel.pms.service;

import com.hotel.pms.model.Reservation;
import com.hotel.pms.model.Room;
import com.hotel.pms.repository.ReservationRepository;
import com.hotel.pms.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final RoomRepository roomRepository;

    public ReservationService(ReservationRepository reservationRepository, RoomRepository roomRepository) {
        this.reservationRepository = reservationRepository;
        this.roomRepository = roomRepository;
    }

    public Reservation createReservation(Reservation reservation) {
        LocalDate checkInDate = reservation.getCheckInDate();
        LocalDate checkOutDate = reservation.getCheckOutDate();

        if (checkInDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de check-in no puede ser una fecha en el pasado.");
        }

        if (!checkOutDate.isAfter(checkInDate)) {
            throw new IllegalArgumentException("La fecha de check-out debe ser posterior a la fecha de check-in.");
        }

        Long roomId = reservation.getRoom().getId();
        if (reservationRepository.existsOverlapping(roomId, checkInDate, checkOutDate)) {
            throw new IllegalArgumentException("La habitación ya está ocupada en las fechas seleccionadas.");
        }

        return reservationRepository.save(reservation);
    }

    public void processCheckIn(Long reservationId) {
        Optional<Reservation> optionalReservation = reservationRepository.findById(reservationId);
        if (optionalReservation.isEmpty()) {
            throw new IllegalArgumentException("No se encontró la reserva con id: " + reservationId);
        }

        Reservation reservation = optionalReservation.get();
        reservation.setStatus("EN_CURSO");

        Room room = reservation.getRoom();
        room.setStatus(Room.RoomStatus.OCUPADA);

        reservationRepository.save(reservation);
        roomRepository.save(room);
    }

    public void processCheckOut(Long reservationId) {
        Optional<Reservation> optionalReservation = reservationRepository.findById(reservationId);
        if (optionalReservation.isEmpty()) {
            throw new IllegalArgumentException("No se encontró la reserva con id: " + reservationId);
        }

        Reservation reservation = optionalReservation.get();
        reservation.setStatus("COMPLETADA");

        Room room = reservation.getRoom();
        room.setStatus(Room.RoomStatus.LIMPIEZA);

        reservationRepository.save(reservation);
        roomRepository.save(room);
    }
}
