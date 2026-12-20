package com.example.lab6views;

public class Student {
    private final String roll;
    private final String name;
    private final String address;

    public Student(String roll, String name, String address) {
        this.roll = roll;
        this.name = name;
        this.address = address;
    }

    public String getRoll() { return roll; }
    public String getName() { return name; }
    public String getAddress() { return address; }
}
