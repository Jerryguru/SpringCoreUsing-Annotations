package org.ar;

import org.ar.config.AppConfig;
import org.ar.model.Employee;
import org.ar.service.EmployeeService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        EmployeeService service =
                context.getBean(EmployeeService.class);

        List<Employee> employees = service.createEmployee();

        for (Employee employee : employees) {
            employee.getEmployeeDetails();
            System.out.println("--------------------");
        }
    }
}