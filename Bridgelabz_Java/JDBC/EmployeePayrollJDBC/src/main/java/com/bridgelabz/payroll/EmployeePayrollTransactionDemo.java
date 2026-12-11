
package com.bridgelabz.payroll;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Demonstrates JDBC transactions and rollback.
 */
public class EmployeePayrollTransactionDemo {

    public static void main(String[] args) {

        String sql = "UPDATE employee_payroll " +
                "SET salary = salary + ? WHERE name = ?";

        try (Connection connection =
                     DatabaseConnection.getConnection()) {

            connection.setAutoCommit(false);

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                // First update: Bill
                statement.setDouble(1, 1000.00);
                statement.setString(2, "Bill");

                int firstUpdate = statement.executeUpdate();

                // Second update: Charlie
                statement.setDouble(1, 1000.00);
                statement.setString(2, "Charlie");

                int secondUpdate = statement.executeUpdate();

                if (firstUpdate != 1 || secondUpdate != 1) {
                    throw new SQLException(
                            "Both employees must exist exactly once");
                }

                System.out.println(
                        "Both updates executed successfully.");

                // Demonstrate rollback safely
                connection.rollback();

                System.out.println(
                        "Transaction rolled back.");

                System.out.println(
                        "Original salaries are preserved.");

            } catch (SQLException e) {

                connection.rollback();

                throw new PayrollDatabaseException(
                        "Transaction failed and was rolled back", e);
            }

        } catch (SQLException e) {

            throw new PayrollDatabaseException(
                    "Database transaction error", e);
        }
    }
}
