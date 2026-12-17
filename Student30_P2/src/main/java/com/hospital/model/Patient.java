package com.hospital.model;

public class Patient {
    private int id;
    private String name;
    private int age;
    private String phone;

    public Patient(int id, String name, int age, String phone) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.phone = phone;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getPhone() { return phone; }

    @Override
    public String toString() {
        return String.format("%-4d %-20s %-4d %-12s", id, name, age, phone);
    }
}
