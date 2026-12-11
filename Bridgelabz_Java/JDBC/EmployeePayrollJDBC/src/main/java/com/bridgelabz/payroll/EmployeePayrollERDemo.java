
package com.bridgelabz.payroll;

public class EmployeePayrollERDemo {

    public static void main(String[] args) {

        EmployeePayrollDBService service =
                new EmployeePayrollDBService();

        System.out.println(
                "Employee Department Details:");

        service.displayEmployeeDepartments();
    }
}
