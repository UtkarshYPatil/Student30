package com.hospital;

import com.hospital.dao.AppointmentDAO;
import com.hospital.dao.DoctorDAO;
import com.hospital.dao.PatientDAO;
import com.hospital.model.Appointment;
import com.hospital.model.Patient;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class HospitalApp {
    private static final Scanner sc = new Scanner(System.in);
    private static final PatientDAO patientDAO = new PatientDAO();
    private static final DoctorDAO doctorDAO = new DoctorDAO();
    private static final AppointmentDAO appointmentDAO = new AppointmentDAO();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== Hospital Administration =====");
            System.out.println("1. Add patient");
            System.out.println("2. List patients");
            System.out.println("3. Add doctor");
            System.out.println("4. List doctors");
            System.out.println("5. Book appointment");
            System.out.println("6. Search patient by ID");
            System.out.println("7. List appointments of a patient");
            System.out.println("8. Exit");
            System.out.print("Choice: ");

            try {
                switch (sc.nextLine().trim()) {
                    case "1" -> {
                        String name = read("Name: ");
                        int age = readInt("Age: ");
                        String phone = read("Phone: ");
                        if (age <= 0 || age > 120) System.out.println("Age must be between 1 and 120.");
                        else if (!phone.matches("[0-9]{10}")) System.out.println("Phone must be 10 digits.");
                        else {
                            patientDAO.add(name, age, phone);
                            System.out.println("Patient added.");
                        }
                    }
                    case "2" -> printAll(patientDAO.findAll(), "No patients found.");
                    case "3" -> {
                        doctorDAO.add(read("Name: "), read("Specialization: "));
                        System.out.println("Doctor added.");
                    }
                    case "4" -> printAll(doctorDAO.findAll(), "No doctors found.");
                    case "5" -> book();
                    case "6" -> {
                        Patient p = patientDAO.findById(readInt("Patient ID: "));
                        System.out.println(p == null ? "Patient not found." : p);
                    }
                    case "7" -> listAppointments();
                    case "8" -> {
                        System.out.println("Bye!");
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }
        }
    }

    private static void book() throws SQLException {
        int patientId = readInt("Patient ID: ");
        if (patientDAO.findById(patientId) == null) {
            System.out.println("Patient " + patientId + " does not exist.");
            return;
        }
        int doctorId = readInt("Doctor ID: ");
        if (!doctorDAO.exists(doctorId)) {
            System.out.println("Doctor " + doctorId + " does not exist.");
            return;
        }
        LocalDate date;
        try {
            date = LocalDate.parse(read("Date (yyyy-mm-dd): "));
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format.");
            return;
        }
        if (date.isBefore(LocalDate.now())) {
            System.out.println("Appointment date cannot be in the past.");
            return;
        }
        try {
            appointmentDAO.book(patientId, doctorId, date);
            System.out.println("Appointment booked.");
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("This patient already has an appointment with this doctor on " + date);
        }
    }

    private static void listAppointments() throws SQLException {
        int patientId = readInt("Patient ID: ");
        Patient p = patientDAO.findById(patientId);
        if (p == null) {
            System.out.println("Patient not found.");
            return;
        }
        System.out.println("Appointments of " + p.getName() + ":");
        List<Appointment> list = appointmentDAO.findByPatient(patientId);
        printAll(list, "No appointments.");
    }

    private static void printAll(List<?> list, String emptyMessage) {
        if (list.isEmpty()) System.out.println(emptyMessage);
        for (Object item : list) System.out.println(item);
    }

    private static String read(String label) {
        while (true) {
            System.out.print(label);
            String value = sc.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field is required.");
        }
    }

    private static int readInt(String label) {
        while (true) {
            try {
                return Integer.parseInt(read(label));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
}
