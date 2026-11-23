package com.hotel.pms.service;

import com.hotel.pms.model.Folio;
import com.hotel.pms.model.Payment;
import com.hotel.pms.model.Reservation;
import com.hotel.pms.model.Room;
import com.hotel.pms.repository.FolioRepository;
import com.hotel.pms.repository.PaymentRepository;
import com.hotel.pms.repository.ReservationRepository;
import com.hotel.pms.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class AccountingMetricsService {

    private final RoomRepository roomRepository;
    private final ReservationRepository reservationRepository;
    private final FolioRepository folioRepository;
    private final PaymentRepository paymentRepository;

    public AccountingMetricsService(RoomRepository roomRepository,
                                   ReservationRepository reservationRepository,
                                   FolioRepository folioRepository,
                                   PaymentRepository paymentRepository) {
        this.roomRepository = roomRepository;
        this.reservationRepository = reservationRepository;
        this.folioRepository = folioRepository;
        this.paymentRepository = paymentRepository;
    }

    public BigDecimal calculateActualRevenue() {
        BigDecimal total = BigDecimal.ZERO;
        for (Payment payment : paymentRepository.findAll()) {
            if (payment.getAmount() != null) {
                total = total.add(payment.getAmount());
            }
        }
        return total;
    }

    public BigDecimal calculateProjectedRevenue() {
        BigDecimal total = BigDecimal.ZERO;
        for (Reservation reservation : reservationRepository.findAll()) {
            String status = reservation.getStatus();
            if (status != null && ("CONFIRMADA".equalsIgnoreCase(status) || "EN_CURSO".equalsIgnoreCase(status))) {
                if (reservation.getTotalPrice() != null) {
                    total = total.add(reservation.getTotalPrice());
                }
            }
        }
        return total;
    }

    public BigDecimal calculatePendingReceivables() {
        BigDecimal total = BigDecimal.ZERO;
        for (Folio folio : folioRepository.findAll()) {
            if (folio.getStatus() != null && "ABIERTO".equalsIgnoreCase(folio.getStatus())) {
                BigDecimal amount = folio.getTotalAmount() != null ? folio.getTotalAmount() : BigDecimal.ZERO;
                BigDecimal paid = folio.getTotalPaid() != null ? folio.getTotalPaid() : BigDecimal.ZERO;
                total = total.add(amount.subtract(paid));
            }
        }
        return total;
    }

    public BigDecimal calculateOccupancyPercentage() {
        List<Room> rooms = roomRepository.findAll();
        if (rooms.isEmpty()) {
            return BigDecimal.ZERO;
        }
        long occupied = 0;
        for (Room room : rooms) {
            if (room.getStatus() != null && "OCUPADA".equalsIgnoreCase(room.getStatus())) {
                occupied++;
            }
        }
        return BigDecimal.valueOf(occupied)
                .multiply(new BigDecimal("100"))
                .divide(BigDecimal.valueOf(rooms.size()), 2, java.math.RoundingMode.HALF_UP);
    }
}
