package com.fullstack.controller;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor // compulsory when using @Builder
class Employee {

    private int empId;

    private String empName;

    private double empSalary;

}

public class BuilderDesignPattern {

    static void main() {

        Employee employee= Employee.builder().empId(121).empName("Mihir").empSalary(96000.64).build();
        IO.println(employee);
    }
}
