package com.hospital.model;

import java.time.LocalDate;

public class Appointment {
    private int id;
    private String doctorName;
    private LocalDate date;

    public Appointment(int id, String doctorName, LocalDate date) {
        this.id = id;
        this.doctorName = doctorName;
        this.date = date;
    }

    public int getId() { return id; }
    public String getDoctorName() { return doctorName; }
    public LocalDate getDate() { return date; }

    @Override
    public String toString() {
        return String.format("%-4d %-20s %s", id, doctorName, date);
    }
}
