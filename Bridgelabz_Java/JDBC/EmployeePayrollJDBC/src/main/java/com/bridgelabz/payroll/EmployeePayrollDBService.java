
package com.bridgelabz.payroll;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class EmployeePayrollDBService {

    // ==================================================
    // UC2: Retrieve all employee records from MySQL
    // ==================================================

    public List<EmployeePayrollData> readData() {

        List<EmployeePayrollData> employeeList = new ArrayList<>();

        String sql = "SELECT id, name, salary, start " +
                "FROM employee_payroll ORDER BY id";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                double salary = resultSet.getDouble("salary");

                java.time.LocalDate startDate =
                        resultSet.getDate("start").toLocalDate();

                EmployeePayrollData employee =
                        new EmployeePayrollData(
                                id, name, salary, startDate);

                employeeList.add(employee);
            }

            return employeeList;

        } catch (SQLException e) {
            throw new PayrollDatabaseException(
                    "Unable to retrieve employee payroll data", e);
        }
    }


    // ==================================================
    // UC3: Update employee salary in MySQL
    // ==================================================

    public int updateEmployeeSalary(String name, double newSalary) {

        String sql = "UPDATE employee_payroll " +
                "SET salary = ? WHERE name = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setDouble(1, newSalary);
            statement.setString(2, name);

            int rowsUpdated = statement.executeUpdate();

            if (rowsUpdated != 1) {
                throw new PayrollDatabaseException(
                        "Expected one employee to update, found: "
                                + rowsUpdated, null);
            }

            return rowsUpdated;

        } catch (SQLException e) {
            throw new PayrollDatabaseException(
                    "Error updating employee salary", e);
        }
    }


    // ==================================================
    // UC3: Retrieve employee salary for verification
    // ==================================================

    public double getEmployeeSalary(String name) {

        String sql = "SELECT salary FROM employee_payroll " +
                "WHERE name = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, name);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    return resultSet.getDouble("salary");
                }

                throw new PayrollDatabaseException(
                        "Employee not found: " + name, null);
            }

        } catch (SQLException e) {
            throw new PayrollDatabaseException(
                    "Error retrieving employee salary", e);
        }
    }


    // ==================================================
    // Main Method: Display all employee records
    // ==================================================


    // ==================================================
    // UC4: Retrieve Employee Payroll Data by Name
    // Using PreparedStatement
    // ==================================================

    public EmployeePayrollData getEmployeeByName(String employeeName) {

        String sql = "SELECT id, name, salary, start " +
                "FROM employee_payroll WHERE name = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, employeeName);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    int id = resultSet.getInt("id");
                    String name = resultSet.getString("name");
                    double salary = resultSet.getDouble("salary");

                    java.time.LocalDate startDate =
                            resultSet.getDate("start").toLocalDate();

                    return new EmployeePayrollData(
                            id, name, salary, startDate);
                }

                throw new PayrollDatabaseException(
                        "Employee not found: " + employeeName,
                        null);
            }

        } catch (SQLException e) {
            throw new PayrollDatabaseException(
                    "Error retrieving employee by name", e);
        }
    }


    // ==================================================
    // UC5: Retrieve employees within a joining date range
    // ==================================================

    public List<EmployeePayrollData> getEmployeesByDateRange(
            LocalDate startDate, LocalDate endDate) {

        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException(
                    "Start date and end date cannot be null");
        }

        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException(
                    "Start date cannot be after end date");
        }

        List<EmployeePayrollData> employees = new ArrayList<>();

        String sql = "SELECT id, name, salary, start " +
                "FROM employee_payroll " +
                "WHERE start BETWEEN ? AND ? " +
                "ORDER BY start";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setDate(1, java.sql.Date.valueOf(startDate));
            statement.setDate(2, java.sql.Date.valueOf(endDate));

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {

                    EmployeePayrollData employee =
                            new EmployeePayrollData(
                                    resultSet.getInt("id"),
                                    resultSet.getString("name"),
                                    resultSet.getDouble("salary"),
                                    resultSet.getDate("start").toLocalDate()
                            );

                    employees.add(employee);
                }
            }

            return employees;

        } catch (SQLException e) {
            throw new PayrollDatabaseException(
                    "Unable to retrieve employees by date range", e);
        }
    }


    // ==================================================
    // UC6: Calculate salary statistics grouped by gender
    // ==================================================

    public List<EmployeePayrollStatistics> getSalaryStatisticsByGender() {

        List<EmployeePayrollStatistics> statistics =
                new ArrayList<>();

        String sql =
                "SELECT gender, " +
                        "SUM(salary) AS total_salary, " +
                        "AVG(salary) AS average_salary, " +
                        "MIN(salary) AS minimum_salary, " +
                        "MAX(salary) AS maximum_salary, " +
                        "COUNT(*) AS employee_count " +
                        "FROM employee_payroll " +
                        "GROUP BY gender " +
                        "ORDER BY gender";

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql);

             ResultSet resultSet =
                     statement.executeQuery()) {

            while (resultSet.next()) {

                String gender =
                        resultSet.getString("gender");

                double totalSalary =
                        resultSet.getDouble("total_salary");

                double averageSalary =
                        resultSet.getDouble("average_salary");

                double minimumSalary =
                        resultSet.getDouble("minimum_salary");

                double maximumSalary =
                        resultSet.getDouble("maximum_salary");

                int employeeCount =
                        resultSet.getInt("employee_count");

                EmployeePayrollStatistics record =
                        new EmployeePayrollStatistics(
                                gender,
                                totalSalary,
                                averageSalary,
                                minimumSalary,
                                maximumSalary,
                                employeeCount
                        );

                statistics.add(record);
            }

            return statistics;

        } catch (SQLException e) {
            throw new PayrollDatabaseException(
                    "Unable to calculate salary statistics", e);
        }
    }

    public static void main(String[] args) {

        EmployeePayrollDBService service =
                new EmployeePayrollDBService();

        List<EmployeePayrollData> employees =
                service.readData();

        for (EmployeePayrollData employee : employees) {
            System.out.println(employee);
        }
    }
}
