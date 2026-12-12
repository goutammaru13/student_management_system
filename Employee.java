package com.goutam.ems;

/** Represents one employee record. */
public class Employee {
    private final int id;
    private String name;
    private String department;
    private String email;
    private double salary;

    public Employee(int id, String name, String department, String email, double salary) {
        if (id <= 0) throw new IllegalArgumentException("Employee ID must be positive.");
        this.id = id;
        setName(name);
        setDepartment(department);
        setEmail(email);
        setSalary(salary);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public String getEmail() { return email; }
    public double getSalary() { return salary; }

    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name cannot be empty.");
        this.name = name.trim();
    }

    public void setDepartment(String department) {
        if (department == null || department.isBlank()) throw new IllegalArgumentException("Department cannot be empty.");
        this.department = department.trim();
    }

    public void setEmail(String email) {
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("Enter a valid email address.");
        }
        this.email = email.trim();
    }

    public void setSalary(double salary) {
        if (!Double.isFinite(salary) || salary <= 0) throw new IllegalArgumentException("Salary must be greater than zero.");
        this.salary = salary;
    }

    @Override
    public String toString() {
        return String.format("%-6d | %-20s | %-16s | %-28s | %.2f",
                id, name, department, email, salary);
    }

    public String toCsv() {
        return String.join(",", String.valueOf(id), escape(name), escape(department),
                escape(email), String.valueOf(salary));
    }

    private static String escape(String value) {
        return value.replace("\\", "\\\\").replace(",", "\\,");
    }

    public static Employee fromCsv(String line) {
        String[] parts = line.split("(?<!\\\\),", -1);
        if (parts.length != 5) throw new IllegalArgumentException("Invalid employee data.");
        return new Employee(Integer.parseInt(parts[0]), unescape(parts[1]), unescape(parts[2]),
                unescape(parts[3]), Double.parseDouble(parts[4]));
    }

    private static String unescape(String value) {
        return value.replace("\\,", ",").replace("\\\\", "\\");
    }
}
