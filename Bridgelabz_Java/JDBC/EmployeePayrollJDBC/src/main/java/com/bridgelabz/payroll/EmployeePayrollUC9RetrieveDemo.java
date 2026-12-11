
package com.bridgelabz.payroll;

import java.util.List;

public class EmployeePayrollUC9RetrieveDemo {

    public static void main(String[] args) {

        EmployeePayrollDBService service =
                new EmployeePayrollDBService();

        List<EmployeePayrollData> employees =
                service.readData();

        System.out.println(
                "Employees with Department Details:");

        for (EmployeePayrollData employee : employees) {
            System.out.println(employee);
        }
    }
}
