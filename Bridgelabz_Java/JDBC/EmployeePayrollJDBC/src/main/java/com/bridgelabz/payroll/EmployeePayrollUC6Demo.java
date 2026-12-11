
package com.bridgelabz.payroll;

import java.util.List;

/**
 * Demonstrates JDBC UC6 using SQL aggregate functions.
 */
public class EmployeePayrollUC6Demo {

    public static void main(String[] args) {

        EmployeePayrollDBService service =
                new EmployeePayrollDBService();

        List<EmployeePayrollStatistics> statistics =
                service.getSalaryStatisticsByGender();

        System.out.println("Employee Salary Statistics by Gender");
        System.out.println("------------------------------------");

        for (EmployeePayrollStatistics record : statistics) {
            System.out.println(record);
        }
    }
}
