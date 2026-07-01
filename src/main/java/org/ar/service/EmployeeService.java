package org.ar.service;

import org.ar.model.Employee;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {

    @Value("${employee.id}")
    private int empId;

    @Value("${employee.name}")
    private String empName;

    @Value("${employee.salary}")
    private double empSalary;

    public List<Employee> createEmployee() {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee(empId, empName, empSalary));

        return employees;
    }

}