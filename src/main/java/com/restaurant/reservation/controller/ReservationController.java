package com.restaurant.reservation.controller;

import com.restaurant.reservation.entity.Reservation;
import com.restaurant.reservation.entity.RestaurantTable;
import com.restaurant.reservation.service.ReservationService;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ReservationController {

    private final ReservationService service;

    public ReservationController(ReservationService service) {
        this.service = service;
    }

    @GetMapping("/tables")
    public List<RestaurantTable> getTables() {
        return service.getAllTables();
    }

    @GetMapping("/reservations")
    public List<Reservation> getReservations() {
        return service.getAllReservations();
    }

    @PostMapping("/reservations")
    public ResponseEntity<?> createReservation(
            @RequestParam Long tableId,
            @RequestParam @NotBlank String customerName,
            @RequestParam @Email String customerEmail,
            @RequestParam @Min(1) int guests,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime reservationTime
    ) {
        Reservation r = service.createReservation(
                tableId, customerName, customerEmail, guests, reservationTime);
        return ResponseEntity.ok(r);
    }
}
