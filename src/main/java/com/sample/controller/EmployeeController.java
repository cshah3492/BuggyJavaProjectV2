package com.sample.controller;

import com.sample.model.Employee;
import com.sample.service.EmployeeService;

public class EmployeeController {

    private EmployeeService employeeService = new EmployeeService();

    public void createEmployee(Employee employee) {
        employeeService.saveEmployee(employee);
    }

    public void printEmployeeName(Employee employee) {
        // Possible null pointer if employee is null
        System.out.println(employee.getName().toUpperCase());
    }

    public boolean isITDepartment(Employee employee) {
        // Bad string comparison
        return employee.getDepartment() == "IT";
    }
}