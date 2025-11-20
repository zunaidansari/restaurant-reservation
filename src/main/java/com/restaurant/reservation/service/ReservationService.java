package com.restaurant.reservation.service;

import com.restaurant.reservation.entity.Reservation;
import com.restaurant.reservation.entity.RestaurantTable;
import com.restaurant.reservation.repo.ReservationRepository;
import com.restaurant.reservation.repo.RestaurantTableRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReservationService {

    private final RestaurantTableRepository tableRepo;
    private final ReservationRepository reservationRepo;

    public ReservationService(RestaurantTableRepository tableRepo,
                              ReservationRepository reservationRepo) {
        this.tableRepo = tableRepo;
        this.reservationRepo = reservationRepo;
    }

    public List<RestaurantTable> getAllTables() {
        return tableRepo.findAll();
    }

    public List<Reservation> getAllReservations() {
        return reservationRepo.findAll();
    }

    @Transactional
    public Reservation createReservation(Long tableId,
                                         String customerName,
                                         String customerEmail,
                                         int guests,
                                         LocalDateTime time) {
        RestaurantTable table = tableRepo.findById(tableId)
                .orElseThrow(() -> new RuntimeException("Table not found"));

        if (guests > table.getCapacity()) {
            throw new RuntimeException("Guests exceed table capacity");
        }

        boolean exists = reservationRepo.existsByTableIdAndReservationTime(tableId, time);
        if (exists) {
            throw new RuntimeException("Table already reserved at this time");
        }

        Reservation reservation = new Reservation();
        reservation.setTable(table);
        reservation.setCustomerName(customerName);
        reservation.setCustomerEmail(customerEmail);
        reservation.setNumberOfGuests(guests);
        reservation.setReservationTime(time);

        return reservationRepo.save(reservation);
    }
}
