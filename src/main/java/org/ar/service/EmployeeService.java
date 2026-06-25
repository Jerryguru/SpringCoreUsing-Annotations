package org.ar.service;

import org.ar.model.Employee;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {
    @Value("${employee.id}")
private int empId1;
@Value("${employee.name}")
    private String empName1;
@Value("${employee.salary}")
private  double empSalary1;

public List<Employee> createEmployee(){
    List<Employee> emploees = new ArrayList<>();
    emploees.add(new Employee(empId1,empName1,empSalary1));
    return emploees;

}
}
