package com.sample;

import com.sample.controller.EmployeeController;
import com.sample.model.Employee;
import com.sample.model.User;
import com.sample.service.AuthenticationService;
import com.sample.service.ReportService;

public class Main {

    public static void main(String[] args) throws Exception {
        EmployeeController controller = new EmployeeController();

        Employee employee = new Employee(1, "Chirag", "IT", 85000);
        controller.createEmployee(employee);
        controller.printEmployeeName(employee);

        AuthenticationService authenticationService = new AuthenticationService();
        User user = new User("admin", "admin123", "ADMIN");
        authenticationService.authenticate(user, "admin123");

        ReportService reportService = new ReportService();
        reportService.generateEmployeeReport("employee-report.txt", employee);
    }
}