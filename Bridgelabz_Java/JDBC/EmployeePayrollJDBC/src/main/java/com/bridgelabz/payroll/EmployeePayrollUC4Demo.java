
package com.bridgelabz.payroll;

public class EmployeePayrollUC4Demo {

    public static void main(String[] args) {

        EmployeePayrollDBService service =
                new EmployeePayrollDBService();

        // Retrieve employee before salary update
        EmployeePayrollData employee =
                service.getEmployeeByName("Terisa");

        System.out.println("Before Update:");
        System.out.println(employee);

        // Update salary using PreparedStatement
        service.updateEmployeeSalary("Terisa", 3000000.00);

        // Synchronize Java object
        employee.setSalary(3000000.00);

        // Retrieve updated employee from MySQL
        EmployeePayrollData updatedEmployee =
                service.getEmployeeByName("Terisa");

        System.out.println("\nAfter Update:");
        System.out.println(updatedEmployee);

        // Verify database and Java values
        boolean isSynchronized =
                Double.compare(employee.getSalary(),
                        updatedEmployee.getSalary()) == 0;

        System.out.println(
                "Java and Database Synchronized: "
                        + isSynchronized);
    }
}
