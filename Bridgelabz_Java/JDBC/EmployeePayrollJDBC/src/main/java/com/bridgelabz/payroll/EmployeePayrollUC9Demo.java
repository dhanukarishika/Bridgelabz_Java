
package com.bridgelabz.payroll;

import java.time.LocalDate;
import java.util.List;

public class EmployeePayrollUC9Demo {

    public static void main(String[] args) {

        EmployeePayrollDBService service =
                new EmployeePayrollDBService();

        String name = "UC9_Test_" +
                System.currentTimeMillis();

        EmployeePayrollData employee =
                service.addEmployeeWithDepartments(
                        name,
                        "F",
                        5000000.00,
                        LocalDate.now(),
                        List.of("Sales", "Marketing")
                );

        System.out.println("UC9 completed successfully");
        System.out.println("Employee ID: " + employee.getId());
        System.out.println("Employee: " + employee.getName());
        System.out.println("Departments: "
                + employee.getDepartments());
    }
}
