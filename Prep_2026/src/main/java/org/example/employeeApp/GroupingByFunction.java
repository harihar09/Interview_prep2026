package org.example;

import org.w3c.dom.ls.LSOutput;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupingByFunction {
    public static void main(String[] args) {
        //group based on department

        Map<String, List<Employee>> empGroupedByDept = EmployeeDB.employeeList().stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
        System.out.println(empGroupedByDept);

    }
}