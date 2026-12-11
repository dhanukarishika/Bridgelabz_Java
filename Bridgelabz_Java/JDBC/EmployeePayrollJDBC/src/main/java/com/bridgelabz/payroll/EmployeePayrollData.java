
package com.bridgelabz.payroll;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Employee Payroll Data Model.
 * Supports multiple departments per employee.
 */
public class EmployeePayrollData {

    private int id;
    private String name;
    private double salary;
    private LocalDate startDate;
    private List<String> departments;

    // Existing constructor for backward compatibility
    public EmployeePayrollData(
            int id,
            String name,
            double salary,
            LocalDate startDate) {

        this(id, name, salary, startDate,
                new ArrayList<>());
    }

    // UC9: Constructor with departments
    public EmployeePayrollData(
            int id,
            String name,
            double salary,
            LocalDate startDate,
            List<String> departments) {

        this.id = id;
        this.name = name;
        this.salary = salary;
        this.startDate = startDate;
        this.departments = new ArrayList<>(departments);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public List<String> getDepartments() {
        return new ArrayList<>(departments);
    }

    public void setDepartments(List<String> departments) {
        this.departments = new ArrayList<>(departments);
    }

    @Override
    public String toString() {
        return "EmployeePayrollData{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                ", startDate=" + startDate +
                ", departments=" + departments +
                '}';
    }
}
