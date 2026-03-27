package com.example.hotelreservation.service;

import com.example.hotelreservation.dao.ReservationDAO;
import com.example.hotelreservation.model.Reservation;

import java.time.LocalDate;
import java.util.List;

public class ReservationService {

    private final ReservationDAO dao = new ReservationDAO();

    // =========================
    // ADD
    // =========================
    public boolean addReservation(Reservation r) {

        String validation = validate(r);
        if (validation != null) {
            System.out.println(validation);
            return false;
        }
        r.setTotalAmount(calculateBill(r));
        return dao.save(r);
    }

    // =========================
    // UPDATE
    // =========================
    public boolean updateReservation(Reservation r) {

        if (r.getReservationId() == 0) return false;

        String validation = validate(r);
        if (validation != null) return false;

        return dao.update(r);
    }

    // =========================
    // DELETE
    // =========================
    public boolean deleteReservation(int id) {
        if (id <= 0) return false;
        return dao.delete(id);
    }

    // =========================
    // GET ALL
    // =========================
    public List<Reservation> getAllReservations() {
        return dao.getAll();
    }

    // =========================
    // VALIDATION (CORE LOGIC)
    // =========================
    private String validate(Reservation r) {

        if (r == null) return "Reservation is null";

        if (r.getGuestName() == null || r.getGuestName().isBlank())
            return "Guest name is required";

        if (r.getContactNumber() == null || r.getContactNumber().isBlank())
            return "Contact number is required";

        if (r.getRoomTypeId() <= 0)
            return "Invalid room type";

        if (r.getCheckInDate() == null || r.getCheckOutDate() == null)
            return "Dates are required";

        if (r.getCheckOutDate().isBefore(r.getCheckInDate()))
            return "Check-out must be after check-in";

        if (r.getCheckInDate().isBefore(LocalDate.now()))
            return "Check-in date cannot be in the past";

        return null;
    }
    public double calculateBill(Reservation r) {
        long nights = java.time.temporal.ChronoUnit.DAYS
                .between(r.getCheckInDate(), r.getCheckOutDate());

        double price = dao.getRoomPrice(r.getRoomTypeId());

        return nights * price;
    }
    public List<Reservation> getReservationsByDate(LocalDate date) {
        return dao.getByDate(date);
    }

    public double getTotalRevenue() {
        return dao.getTotalRevenue();
    }
}
