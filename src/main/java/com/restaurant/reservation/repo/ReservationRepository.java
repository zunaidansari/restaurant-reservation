package com.restaurant.reservation.repo;

import com.restaurant.reservation.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    boolean existsByTableIdAndReservationTime(Long tableId, LocalDateTime reservationTime);
}
