package com.goutam.ems;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final EmployeeService SERVICE = new EmployeeService();

    public static void main(String[] args) {
        System.out.println("======================================");
        System.out.println("       EMPLOYEE MANAGEMENT SYSTEM");
        System.out.println("======================================");

        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt("Choose an option: ");
            try {
                switch (choice) {
                    case 1 -> addEmployee();
                    case 2 -> displayEmployees(SERVICE.getAll());
                    case 3 -> searchEmployee();
                    case 4 -> updateEmployee();
                    case 5 -> deleteEmployee();
                    case 6 -> displayEmployees(SERVICE.sortedByName());
                    case 0 -> {
                        running = false;
                        System.out.println("Thank you for using the Employee Management System.");
                    }
                    default -> System.out.println("Please choose a valid menu option.");
                }
            } catch (IllegalArgumentException | NoSuchElementException | IllegalStateException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n1. Add employee");
        System.out.println("2. View all employees");
        System.out.println("3. Search employee by name");
        System.out.println("4. Update employee");
        System.out.println("5. Delete employee");
        System.out.println("6. View employees sorted by name");
        System.out.println("0. Exit");
    }

    private static void addEmployee() {
        int id = readInt("Employee ID: ");
        String name = readText("Full name: ");
        String department = readText("Department: ");
        String email = readText("Email: ");
        double salary = readDouble("Salary: ");
        SERVICE.add(new Employee(id, name, department, email, salary));
        System.out.println("Employee added successfully.");
    }

    private static void searchEmployee() {
        String keyword = readText("Enter name to search: ");
        displayEmployees(SERVICE.searchByName(keyword));
    }

    private static void updateEmployee() {
        int id = readInt("Employee ID to update: ");
        String name = readText("New full name: ");
        String department = readText("New department: ");
        String email = readText("New email: ");
        double salary = readDouble("New salary: ");
        SERVICE.update(id, name, department, email, salary);
        System.out.println("Employee updated successfully.");
    }

    private static void deleteEmployee() {
        int id = readInt("Employee ID to delete: ");
        SERVICE.delete(id);
        System.out.println("Employee deleted successfully.");
    }

    private static void displayEmployees(List<Employee> employees) {
        if (employees.isEmpty()) {
            System.out.println("No employee records found.");
            return;
        }
        System.out.printf("%-6s | %-20s | %-16s | %-28s | %s%n",
                "ID", "NAME", "DEPARTMENT", "EMAIL", "SALARY");
        System.out.println("-".repeat(95));
        employees.forEach(System.out::println);
        System.out.println("Total records: " + employees.size());
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        return SCANNER.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readText(prompt));
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            try {
                return Double.parseDouble(readText(prompt));
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
