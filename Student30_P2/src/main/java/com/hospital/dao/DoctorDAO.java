package com.hospital.dao;

import com.hospital.db.DBConnection;
import com.hospital.model.Doctor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DoctorDAO {

    public void add(String name, String specialization) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("INSERT INTO doctor (name, specialization) VALUES (?, ?)")) {
            ps.setString(1, name);
            ps.setString(2, specialization);
            ps.executeUpdate();
        }
    }

    public List<Doctor> findAll() throws SQLException {
        List<Doctor> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM doctor ORDER BY id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(new Doctor(rs.getInt("id"), rs.getString("name"), rs.getString("specialization")));
        }
        return list;
    }

    public boolean exists(int id) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT 1 FROM doctor WHERE id = ?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }
}
