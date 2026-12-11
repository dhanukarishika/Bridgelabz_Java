
package com.bridgelabz.payroll;

import java.time.LocalDate;

public class EmployeePayrollUC7Demo {

    public static void main(String[] args) {

        EmployeePayrollDBService service =
                new EmployeePayrollDBService();

        // Use a unique name so existing Mark is not duplicated
        String name = "UC7_Test_" + System.currentTimeMillis();

        EmployeePayrollData employee =
                service.addEmployee(
                        name,
                        "M",
                        5000000.00,
                        LocalDate.now());

        System.out.println("Employee inserted successfully");
        System.out.println("Generated ID: " + employee.getId());
        System.out.println(employee);
    }
}
