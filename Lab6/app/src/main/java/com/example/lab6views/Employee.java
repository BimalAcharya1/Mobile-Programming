package com.example.lab6views;

public class Employee {
    private final String id;
    private final String name;
    private final String address;
    private final double salary;

    public Employee(String id, String name, String address, double salary) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.salary = salary;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public double getSalary() { return salary; }
}
