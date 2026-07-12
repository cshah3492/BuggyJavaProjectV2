package com.sample.repository;

import com.sample.model.Employee;

import java.util.ArrayList;
import java.util.List;

public class EmployeeRepository {

    private List<Employee> employees = new ArrayList<Employee>();

    public void save(Employee employee) {
        employees.add(employee);
    }

    public Employee findById(int id) {
        for (Employee employee : employees) {
            if (employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }

    public List<Employee> findByDepartment(String department) {
        List<Employee> result = new ArrayList<Employee>();

        for (Employee employee : employees) {
            // Bad string comparison
            if (employee.getDepartment() == department) {
                result.add(employee);
            }
        }

        return result;
    }

    public int calculateBonus(Employee employee) {
        int bonus = 1000;
        bonus = 2000; // dead store
        if (employee.isHighSalary()) {
            return bonus;
        }
        return 500;
    }
}