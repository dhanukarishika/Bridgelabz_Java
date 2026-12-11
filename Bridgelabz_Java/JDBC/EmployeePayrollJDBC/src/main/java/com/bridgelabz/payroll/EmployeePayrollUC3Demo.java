
package com.bridgelabz.payroll;

import java.util.List;

public class EmployeePayrollUC3Demo {

    public static void main(String[] args) {

        EmployeePayrollDBService service =
                new EmployeePayrollDBService();

        List<EmployeePayrollData> employees =
                service.readData();

        EmployeePayrollData terisa = employees.stream()
                .filter(employee ->
                        employee.getName().equals("Terisa"))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalStateException(
                                "Terisa not found"));

        double newSalary = 3000000.00;

        // Update MySQL
        service.updateEmployeeSalary("Terisa", newSalary);

        // Synchronize Java object
        terisa.setSalary(newSalary);

        // Verify values
        double databaseSalary =
                service.getEmployeeSalary("Terisa");

        System.out.println(
                "Java salary: " + terisa.getSalary());

        System.out.println(
                "Database salary: " + databaseSalary);

        System.out.println(
                "Synchronized: " +
                        (Double.compare(
                                terisa.getSalary(),
                                databaseSalary) == 0));
    }
}
