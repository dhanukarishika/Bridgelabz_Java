
package com.bridgelabz.payroll;

import java.time.LocalDate;
import java.util.List;

public class EmployeePayrollUC5Demo {

    public static void main(String[] args) {

        EmployeePayrollDBService service =
                new EmployeePayrollDBService();

        LocalDate startDate = LocalDate.of(2018, 1, 1);
        LocalDate endDate = LocalDate.of(2020, 12, 31);

        List<EmployeePayrollData> employees =
                service.getEmployeesByDateRange(
                        startDate, endDate);

        System.out.println(
                "Employees who joined between " +
                        startDate + " and " + endDate + ":");

        for (EmployeePayrollData employee : employees) {
            System.out.println(employee);
        }

        System.out.println(
                "Total matching employees: " + employees.size());
    }
}
