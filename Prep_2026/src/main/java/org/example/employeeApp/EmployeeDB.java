package org.example;

import java.util.List;

public class EmployeeDB {

    public static List<Employee> employeeList(){
        return List.of(new Employee(100,"sara","IT","50000","pune"),
                new Employee(101,"john","HR","550000","mumbai"),
                new Employee(102,"clare","IT","560000","pune"),
                new Employee(103,"mariya","sales","580000","delhi"));
    }
}
