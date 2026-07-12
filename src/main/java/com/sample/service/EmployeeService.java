package com.sample.service;

import com.sample.model.Employee;
import com.sample.repository.EmployeeRepository;

import java.util.List;

public class EmployeeService {

    private EmployeeRepository employeeRepository = new EmployeeRepository();

    public void saveEmployee(Employee employee) {
        employeeRepository.save(employee);
    }

    public String getEmployeeName(int id) {
        Employee employee = employeeRepository.findById(id);

        // Possible null pointer if employee not found
        return employee.getName();
    }

    public boolean belongsToDepartment(Employee employee, String department) {
        // Bad string comparison
        return employee.getDepartment() == department;
    }

    public double calculateTax(Employee employee) {
        double taxRate = 0.10;
        taxRate = 0.20; // dead store

        return employee.getSalary() * taxRate;
    }

    public int countEmployeesByDepartment(String department) {
        List<Employee> employees = employeeRepository.findByDepartment(department);
        return employees.size();
    }
}