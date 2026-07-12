package com.sample.service;

import com.sample.model.Employee;

import java.io.FileWriter;
import java.io.IOException;

public class ReportService {

    public void generateEmployeeReport(String filePath, Employee employee) throws IOException {
        FileWriter writer = new FileWriter(filePath);

        writer.write("Employee Report\n");
        writer.write("================\n");
        writer.write("ID: " + employee.getId() + "\n");
        writer.write("Name: " + employee.getName() + "\n");
        writer.write("Department: " + employee.getDepartment() + "\n");
        writer.write("Salary: " + employee.getSalary() + "\n");

        // Writer intentionally not closed
    }

    public String formatEmployee(Employee employee) {
        // Possible null pointer
        return employee.getName().trim().toUpperCase();
    }
}