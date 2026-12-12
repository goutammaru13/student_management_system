package com.goutam.ems;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

/** Handles employee operations and CSV persistence. */
public class EmployeeService {
    private final Map<Integer, Employee> employees = new LinkedHashMap<>();
    private final Path dataFile;

    public EmployeeService() {
        this(Paths.get("data", "employees.csv"));
    }

    EmployeeService(Path dataFile) {
        this.dataFile = dataFile;
        load();
    }

    public void add(Employee employee) {
        if (employees.containsKey(employee.getId())) {
            throw new IllegalArgumentException("An employee with this ID already exists.");
        }
        employees.put(employee.getId(), employee);
        save();
    }

    public List<Employee> getAll() {
        return employees.values().stream()
                .sorted(Comparator.comparingInt(Employee::getId))
                .collect(Collectors.toList());
    }

    public Optional<Employee> findById(int id) {
        return Optional.ofNullable(employees.get(id));
    }

    public List<Employee> searchByName(String keyword) {
        String query = keyword.toLowerCase(Locale.ROOT);
        return employees.values().stream()
                .filter(e -> e.getName().toLowerCase(Locale.ROOT).contains(query))
                .sorted(Comparator.comparing(Employee::getName, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    public List<Employee> sortedByName() {
        return employees.values().stream()
                .sorted(Comparator.comparing(Employee::getName, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    public void update(int id, String name, String department, String email, double salary) {
        Employee employee = employees.get(id);
        if (employee == null) throw new NoSuchElementException("Employee not found.");
        employee.setName(name);
        employee.setDepartment(department);
        employee.setEmail(email);
        employee.setSalary(salary);
        save();
    }

    public void delete(int id) {
        if (employees.remove(id) == null) throw new NoSuchElementException("Employee not found.");
        save();
    }

    private void load() {
        if (!Files.exists(dataFile)) return;
        try {
            for (String line : Files.readAllLines(dataFile)) {
                if (!line.isBlank()) {
                    Employee employee = Employee.fromCsv(line);
                    employees.put(employee.getId(), employee);
                }
            }
        } catch (IOException | RuntimeException ex) {
            System.err.println("Warning: Could not load employee data: " + ex.getMessage());
        }
    }

    private void save() {
        try {
            Files.createDirectories(dataFile.getParent());
            List<String> lines = employees.values().stream()
                    .map(Employee::toCsv).collect(Collectors.toList());
            Files.write(dataFile, lines);
        } catch (IOException ex) {
            throw new IllegalStateException("Could not save employee data: " + ex.getMessage(), ex);
        }
    }
}
