
package com.bridgelabz.payroll;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.sql.Statement;
import java.util.LinkedHashSet;
import java.util.Set;

public class EmployeePayrollDBService {

    // ==================================================
    // UC2: Retrieve all employee records from MySQL
    // ==================================================


    // UC2 and UC9: Retrieve employee records with departments
    public List<EmployeePayrollData> readData() {

        List<EmployeePayrollData> employeeList = new ArrayList<>();

        String sql = "SELECT id, name, salary, start " +
                "FROM employee_payroll ORDER BY id";

        try (Connection connection =
                     DatabaseConnection.getConnection()) {

            try (PreparedStatement statement =
                         connection.prepareStatement(sql);
                 ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {

                    EmployeePayrollData employee =
                            new EmployeePayrollData(
                                    resultSet.getInt("id"),
                                    resultSet.getString("name"),
                                    resultSet.getDouble("salary"),
                                    resultSet.getDate("start").toLocalDate()
                            );

                    employeeList.add(employee);
                }
            }

            // Load departments after closing the main ResultSet
            for (EmployeePayrollData employee : employeeList) {

                employee.setDepartments(
                        getDepartments(connection, employee.getId()));
            }

            return employeeList;

        } catch (SQLException e) {

            throw new PayrollDatabaseException(
                    "Unable to retrieve employees with departments", e);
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


    // UC4 and UC9: Retrieve employee by name with departments
    public EmployeePayrollData getEmployeeByName(String employeeName) {

        String sql = "SELECT id, name, salary, start " +
                "FROM employee_payroll WHERE name = ?";

        try (Connection connection =
                     DatabaseConnection.getConnection()) {

            EmployeePayrollData employee;

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setString(1, employeeName);

                try (ResultSet resultSet = statement.executeQuery()) {

                    if (!resultSet.next()) {
                        throw new PayrollDatabaseException(
                                "Employee not found: " + employeeName,
                                null);
                    }

                    employee = new EmployeePayrollData(
                            resultSet.getInt("id"),
                            resultSet.getString("name"),
                            resultSet.getDouble("salary"),
                            resultSet.getDate("start").toLocalDate()
                    );
                }
            }

            employee.setDepartments(
                    getDepartments(connection, employee.getId()));

            return employee;

        } catch (SQLException e) {

            throw new PayrollDatabaseException(
                    "Unable to retrieve employee by name", e);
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


    // Retrieve employee names with their departments using JDBC
    public void displayEmployeeDepartments() {

        String sql =
                "SELECT e.id, e.name, d.department_name " +
                        "FROM employee_payroll e " +
                        "JOIN employee_department ed " +
                        "ON e.id = ed.employee_id " +
                        "JOIN department d " +
                        "ON ed.department_id = d.department_id " +
                        "ORDER BY e.id, d.department_name";

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql);

             ResultSet resultSet =
                     statement.executeQuery()) {

            while (resultSet.next()) {

                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String department =
                        resultSet.getString("department_name");

                System.out.println(
                        "ID: " + id +
                                " | Name: " + name +
                                " | Department: " + department);
            }

        } catch (SQLException e) {
            throw new PayrollDatabaseException(
                    "Unable to retrieve employee departments", e);
        }
    }


    // ==================================================
    // UC7: Add a new employee and retrieve generated ID
    // ==================================================

    public EmployeePayrollData addEmployee(
            String name,
            String gender,
            double salary,
            LocalDate startDate) {

        if (name == null || name.isBlank()
                || gender == null || gender.isBlank()
                || startDate == null || salary < 0) {
            throw new IllegalArgumentException(
                    "Invalid employee details");
        }

        String sql = "INSERT INTO employee_payroll " +
                "(name, gender, salary, start) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(
                             sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, name);
            statement.setString(2, gender);
            statement.setDouble(3, salary);
            statement.setDate(4,
                    java.sql.Date.valueOf(startDate));

            int rowsInserted = statement.executeUpdate();

            if (rowsInserted != 1) {
                throw new PayrollDatabaseException(
                        "Employee insertion failed", null);
            }

            try (ResultSet generatedKeys =
                         statement.getGeneratedKeys()) {

                if (generatedKeys.next()) {

                    int generatedId = generatedKeys.getInt(1);

                    return new EmployeePayrollData(
                            generatedId,
                            name,
                            salary,
                            startDate);
                }

                throw new PayrollDatabaseException(
                        "Unable to retrieve generated employee ID",
                        null);
            }

        } catch (SQLException e) {
            throw new PayrollDatabaseException(
                    "Error adding employee to database", e);
        }
    }


    // ==================================================
    // UC8: Add Employee and Payroll Details
    // Using a single JDBC transaction
    // ==================================================

    public EmployeePayrollData addEmployeeWithPayroll(
            String name,
            String gender,
            double salary,
            LocalDate startDate) {

        if (name == null || name.isBlank()
                || gender == null
                || !List.of("M", "F").contains(gender)
                || startDate == null
                || !Double.isFinite(salary)
                || salary < 0) {

            throw new IllegalArgumentException(
                    "Invalid employee details");
        }

        String employeeSql =
                "INSERT INTO employee_payroll " +
                        "(name, gender, salary, start) VALUES (?, ?, ?, ?)";

        String payrollSql =
                "INSERT INTO payroll_detail " +
                        "(employee_id, basic_pay, deductions, " +
                        "taxable_pay, tax, net_pay) " +
                        "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection =
                     DatabaseConnection.getConnection()) {

            // Start transaction
            connection.setAutoCommit(false);

            try {
                int employeeId;

                // Insert employee and retrieve generated ID
                try (PreparedStatement statement =
                             connection.prepareStatement(
                                     employeeSql,
                                     Statement.RETURN_GENERATED_KEYS)) {

                    statement.setString(1, name);
                    statement.setString(2, gender);
                    statement.setDouble(3, salary);
                    statement.setDate(4,
                            java.sql.Date.valueOf(startDate));

                    if (statement.executeUpdate() != 1) {
                        throw new SQLException(
                                "Employee insertion failed");
                    }

                    try (ResultSet keys =
                                 statement.getGeneratedKeys()) {

                        if (!keys.next()) {
                            throw new SQLException(
                                    "Generated employee ID not found");
                        }

                        employeeId = keys.getInt(1);
                    }
                }

                // Calculate payroll fields
                double basicPay = salary;
                double deductions = salary * 0.20;
                double taxablePay = salary - deductions;
                double tax = taxablePay * 0.10;
                double netPay = salary - tax;

                // Insert corresponding payroll detail
                try (PreparedStatement statement =
                             connection.prepareStatement(payrollSql)) {

                    statement.setInt(1, employeeId);
                    statement.setDouble(2, basicPay);
                    statement.setDouble(3, deductions);
                    statement.setDouble(4, taxablePay);
                    statement.setDouble(5, tax);
                    statement.setDouble(6, netPay);

                    if (statement.executeUpdate() != 1) {
                        throw new SQLException(
                                "Payroll detail insertion failed");
                    }
                }

                // Both inserts successful
                connection.commit();

                // Return Java object only after successful commit
                return new EmployeePayrollData(
                        employeeId, name, salary, startDate);

            } catch (SQLException e) {

                try {
                    connection.rollback();
                } catch (SQLException rollbackError) {
                    e.addSuppressed(rollbackError);
                }

                throw new PayrollDatabaseException(
                        "Transaction failed; employee was not added",
                        e);
            }

        } catch (SQLException e) {
            throw new PayrollDatabaseException(
                    "Unable to complete payroll transaction", e);
        }
    }


    // ==================================================
    // UC9: Add employee with payroll and departments
    // All inserts use one JDBC transaction
    // ==================================================

    public EmployeePayrollData addEmployeeWithDepartments(
            String name,
            String gender,
            double salary,
            LocalDate startDate,
            List<String> departments) {

        if (name == null || name.isBlank()
                || gender == null
                || !List.of("M", "F").contains(gender)
                || !Double.isFinite(salary)
                || salary < 0
                || startDate == null
                || departments == null
                || departments.isEmpty()
                || departments.stream().anyMatch(
                d -> d == null || d.isBlank())) {

            throw new IllegalArgumentException(
                    "Invalid employee or department details");
        }

        // Remove duplicate department names
        Set<String> uniqueDepartments =
                new LinkedHashSet<>(departments);

        String employeeSql =
                "INSERT INTO employee_payroll " +
                        "(name, gender, salary, start) " +
                        "VALUES (?, ?, ?, ?)";

        String payrollSql =
                "INSERT INTO payroll_detail " +
                        "(employee_id, basic_pay, deductions, " +
                        "taxable_pay, tax, net_pay) " +
                        "VALUES (?, ?, ?, ?, ?, ?)";

        String departmentSql =
                "INSERT INTO employee_department " +
                        "(employee_id, department_id) " +
                        "SELECT ?, department_id FROM department " +
                        "WHERE department_name = ?";

        try (Connection connection =
                     DatabaseConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {
                int employeeId;

                // STEP 1: Insert employee
                try (PreparedStatement statement =
                             connection.prepareStatement(
                                     employeeSql,
                                     Statement.RETURN_GENERATED_KEYS)) {

                    statement.setString(1, name);
                    statement.setString(2, gender);
                    statement.setDouble(3, salary);
                    statement.setDate(
                            4, java.sql.Date.valueOf(startDate));

                    if (statement.executeUpdate() != 1) {
                        throw new SQLException(
                                "Employee insertion failed");
                    }

                    try (ResultSet keys =
                                 statement.getGeneratedKeys()) {

                        if (!keys.next()) {
                            throw new SQLException(
                                    "Generated ID not found");
                        }

                        employeeId = keys.getInt(1);
                    }
                }

                // STEP 2: Calculate and insert payroll
                // Classroom formulas, not actual tax rules

                double basicPay = salary;
                double deductions = salary * 0.20;
                double taxablePay = salary - deductions;
                double tax = taxablePay * 0.10;
                double netPay = salary - tax;

                try (PreparedStatement statement =
                             connection.prepareStatement(payrollSql)) {

                    statement.setInt(1, employeeId);
                    statement.setDouble(2, basicPay);
                    statement.setDouble(3, deductions);
                    statement.setDouble(4, taxablePay);
                    statement.setDouble(5, tax);
                    statement.setDouble(6, netPay);

                    if (statement.executeUpdate() != 1) {
                        throw new SQLException(
                                "Payroll insertion failed");
                    }
                }

                // STEP 3: Assign employee to departments
                try (PreparedStatement statement =
                             connection.prepareStatement(departmentSql)) {

                    for (String department : uniqueDepartments) {

                        statement.setInt(1, employeeId);
                        statement.setString(2, department);

                        if (statement.executeUpdate() != 1) {
                            throw new SQLException(
                                    "Department not found: " + department);
                        }
                    }
                }

                // All operations succeeded
                connection.commit();

                return new EmployeePayrollData(
                        employeeId,
                        name,
                        salary,
                        startDate,
                        List.copyOf(uniqueDepartments));

            } catch (Exception e) {

                try {
                    connection.rollback();
                } catch (SQLException rollbackError) {
                    e.addSuppressed(rollbackError);
                }

                throw new PayrollDatabaseException(
                        "UC9 transaction failed", e);
            }

        } catch (SQLException e) {
            throw new PayrollDatabaseException(
                    "Unable to connect to payroll database", e);
        }
    }


    // UC9: Retrieve all departments assigned to an employee
    private List<String> getDepartments(
            Connection connection, int employeeId)
            throws SQLException {

        List<String> departments = new ArrayList<>();

        String sql =
                "SELECT d.department_name " +
                        "FROM department d " +
                        "JOIN employee_department ed " +
                        "ON d.department_id = ed.department_id " +
                        "WHERE ed.employee_id = ? " +
                        "ORDER BY d.department_name";

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, employeeId);

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    departments.add(
                            resultSet.getString("department_name"));
                }
            }
        }

        return departments;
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
