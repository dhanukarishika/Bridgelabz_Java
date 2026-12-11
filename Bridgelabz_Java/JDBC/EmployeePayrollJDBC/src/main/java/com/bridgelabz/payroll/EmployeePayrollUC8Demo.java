
package com.bridgelabz.payroll;

import java.time.LocalDate;

public class EmployeePayrollUC8Demo {

    public static void main(String[] args) {

        EmployeePayrollDBService service =
                new EmployeePayrollDBService();

        String name = "UC8_Test_" +
                System.currentTimeMillis();

        EmployeePayrollData employee =
                service.addEmployeeWithPayroll(
                        name,
                        "M",
                        5000000.00,
                        LocalDate.now());

        System.out.println(
                "Employee and payroll details added successfully");

        System.out.println(
                "Generated Employee ID: " + employee.getId());

        System.out.println(employee);
    }
}
