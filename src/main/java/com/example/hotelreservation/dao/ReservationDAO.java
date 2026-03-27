package com.example.hotelreservation.dao;

import com.example.hotelreservation.model.Reservation;
import com.example.hotelreservation.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservationDAO {

    public boolean save(Reservation r) {
        String sql = "INSERT INTO reservations (guest_name,address,contact_number,room_type_id,user_id,check_in_date,check_out_date) VALUES (?,?,?,?,?,?,?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement s = c.prepareStatement(sql)) {

            s.setString(1, r.getGuestName());
            s.setString(2, r.getAddress());
            s.setString(3, r.getContactNumber());
            s.setInt(4, r.getRoomTypeId());
            s.setInt(5, r.getUserId());
            s.setDate(6, Date.valueOf(r.getCheckInDate()));
            s.setDate(7, Date.valueOf(r.getCheckOutDate()));

            return s.executeUpdate() > 0;

        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    public List<Reservation> getAll() {
        List<Reservation> list = new ArrayList<>();

        try (Connection c = DBConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT * FROM reservations")) {

            while (rs.next()) {
                Reservation r = new Reservation();
                r.setReservationId(rs.getInt("reservation_id"));
                r.setGuestName(rs.getString("guest_name"));
                r.setRoomTypeId(rs.getInt("room_type_id"));
                r.setCheckInDate(rs.getDate("check_in_date").toLocalDate());
                r.setCheckOutDate(rs.getDate("check_out_date").toLocalDate());
                list.add(r);
            }

        } catch (Exception e) { e.printStackTrace(); }

        return list;
    }

    public boolean update(Reservation r) {
        String sql = "UPDATE reservations SET guest_name=?,room_type_id=?,check_in_date=?,check_out_date=? WHERE reservation_id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement s = c.prepareStatement(sql)) {

            s.setString(1, r.getGuestName());
            s.setInt(2, r.getRoomTypeId());
            s.setDate(3, Date.valueOf(r.getCheckInDate()));
            s.setDate(4, Date.valueOf(r.getCheckOutDate()));
            s.setInt(5, r.getReservationId());

            return s.executeUpdate() > 0;

        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    public boolean delete(int id) {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement s = c.prepareStatement("DELETE FROM reservations WHERE reservation_id=?")) {

            s.setInt(1, id);
            return s.executeUpdate() > 0;

        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }
    public double getRoomPrice(int roomTypeId) {

        String sql = "SELECT price_per_night FROM room_types WHERE room_type_id = ?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement s = c.prepareStatement(sql)) {

            s.setInt(1, roomTypeId);

            ResultSet rs = s.executeQuery();

            if (rs.next()) {
                return rs.getDouble("price_per_night");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }
    public List<Reservation> getByDate(java.time.LocalDate date) {

        List<Reservation> list = new ArrayList<>();

        String sql = "SELECT * FROM reservations WHERE check_in_date = ?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement s = c.prepareStatement(sql)) {

            s.setDate(1, java.sql.Date.valueOf(date));

            ResultSet rs = s.executeQuery();

            while (rs.next()) {
                Reservation r = new Reservation();
                r.setReservationId(rs.getInt("reservation_id"));
                r.setGuestName(rs.getString("guest_name"));
                r.setRoomTypeId(rs.getInt("room_type_id"));
                r.setCheckInDate(rs.getDate("check_in_date").toLocalDate());
                r.setCheckOutDate(rs.getDate("check_out_date").toLocalDate());
                list.add(r);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    public double getTotalRevenue() {

        String sql = "SELECT SUM(total_amount) AS total FROM reservations";

        try (Connection c = DBConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery(sql)) {

            if (rs.next()) {
                return rs.getDouble("total");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

}