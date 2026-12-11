
package com.bridgelabz.payroll;

/**
 * Stores salary statistics for a particular gender.
 * Used in JDBC UC6.
 */
public class EmployeePayrollStatistics {

    private final String gender;
    private final double totalSalary;
    private final double averageSalary;
    private final double minimumSalary;
    private final double maximumSalary;
    private final int employeeCount;

    public EmployeePayrollStatistics(
            String gender,
            double totalSalary,
            double averageSalary,
            double minimumSalary,
            double maximumSalary,
            int employeeCount) {

        this.gender = gender;
        this.totalSalary = totalSalary;
        this.averageSalary = averageSalary;
        this.minimumSalary = minimumSalary;
        this.maximumSalary = maximumSalary;
        this.employeeCount = employeeCount;
    }

    public String getGender() {
        return gender;
    }

    public double getTotalSalary() {
        return totalSalary;
    }

    public double getAverageSalary() {
        return averageSalary;
    }

    public double getMinimumSalary() {
        return minimumSalary;
    }

    public double getMaximumSalary() {
        return maximumSalary;
    }

    public int getEmployeeCount() {
        return employeeCount;
    }

    @Override
    public String toString() {
        return "EmployeePayrollStatistics{" +
                "gender='" + gender + '\'' +
                ", totalSalary=" + totalSalary +
                ", averageSalary=" + averageSalary +
                ", minimumSalary=" + minimumSalary +
                ", maximumSalary=" + maximumSalary +
                ", employeeCount=" + employeeCount +
                '}';
    }
}
