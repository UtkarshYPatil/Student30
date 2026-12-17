package com.hospital.dao;

import com.hospital.db.DBConnection;
import com.hospital.model.Appointment;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDAO {

    public void book(int patientId, int doctorId, LocalDate date) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "INSERT INTO appointment (patient_id, doctor_id, appointment_date) VALUES (?, ?, ?)")) {
            ps.setInt(1, patientId);
            ps.setInt(2, doctorId);
            ps.setDate(3, Date.valueOf(date));
            ps.executeUpdate();
        }
    }

    public List<Appointment> findByPatient(int patientId) throws SQLException {
        List<Appointment> list = new ArrayList<>();
        String sql = "SELECT a.id, d.name, a.appointment_date FROM appointment a "
                + "JOIN doctor d ON a.doctor_id = d.id WHERE a.patient_id = ? ORDER BY a.appointment_date";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, patientId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Appointment(rs.getInt(1), rs.getString(2), rs.getDate(3).toLocalDate()));
                }
            }
        }
        return list;
    }
}
