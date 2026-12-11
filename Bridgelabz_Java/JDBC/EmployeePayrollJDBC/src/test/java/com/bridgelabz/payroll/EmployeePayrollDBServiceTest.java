
package com.bridgelabz.payroll;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class EmployeePayrollDBServiceTest {



    // UC5: Test employee retrieval by joining date
    @Test
    void givenDateRange_whenRetrieved_shouldReturnMatchingEmployees() {

        EmployeePayrollDBService service =
                new EmployeePayrollDBService();

        LocalDate start = LocalDate.of(2018, 1, 1);
        LocalDate end = LocalDate.of(2020, 12, 31);

        List<EmployeePayrollData> employees =
                service.getEmployeesByDateRange(start, end);

        assertFalse(employees.isEmpty());

        for (EmployeePayrollData employee : employees) {
            assertFalse(employee.getStartDate().isBefore(start));
            assertFalse(employee.getStartDate().isAfter(end));
        }
    }


    // UC5: Test invalid date range
    @Test
    void givenInvalidDateRange_shouldThrowException() {

        EmployeePayrollDBService service =
                new EmployeePayrollDBService();

        LocalDate start = LocalDate.of(2021, 1, 1);
        LocalDate end = LocalDate.of(2020, 1, 1);

        assertThrows(
                IllegalArgumentException.class,
                () -> service.getEmployeesByDateRange(start, end)
        );
    }


    // UC6: Test salary statistics by gender

    @Test
    void givenEmployeePayrollDB_whenGroupedByGender_shouldReturnStatistics() {

        EmployeePayrollDBService service =
                new EmployeePayrollDBService();

        List<EmployeePayrollStatistics> statistics =
                service.getSalaryStatisticsByGender();

        assertNotNull(statistics);
        assertFalse(statistics.isEmpty());

        int totalEmployees = 0;

        for (EmployeePayrollStatistics record : statistics) {

            assertNotNull(record.getGender());

            assertTrue(record.getEmployeeCount() > 0);

            assertTrue(
                    record.getMinimumSalary()
                            <= record.getMaximumSalary()
            );

            totalEmployees += record.getEmployeeCount();
        }

        assertEquals(service.readData().size(), totalEmployees);
    }


    @Test
    void givenNewEmployee_whenAdded_shouldMatchDatabase() {

        EmployeePayrollDBService service =
                new EmployeePayrollDBService();

        String name = "UC7_Test_" +
                java.util.UUID.randomUUID();

        EmployeePayrollData employee =
                service.addEmployee(
                        name,
                        "M",
                        5000000.00,
                        java.time.LocalDate.now());

        assertTrue(employee.getId() > 0);

        EmployeePayrollData databaseEmployee =
                service.getEmployeeByName(name);

        assertEquals(employee.getId(),
                databaseEmployee.getId());

        assertEquals(employee.getName(),
                databaseEmployee.getName());

        assertEquals(employee.getSalary(),
                databaseEmployee.getSalary(), 0.001);
    }


    @Test
    void givenNewEmployee_whenAddedWithPayroll_shouldCreateBothRecords()
            throws Exception {

        EmployeePayrollDBService service =
                new EmployeePayrollDBService();

        String name = "UC8_Test_" +
                java.util.UUID.randomUUID();

        EmployeePayrollData employee =
                service.addEmployeeWithPayroll(
                        name,
                        "M",
                        5000000.00,
                        java.time.LocalDate.now());

        assertTrue(employee.getId() > 0);

        String sql =
                "SELECT basic_pay, deductions, taxable_pay, " +
                        "tax, net_pay FROM payroll_detail " +
                        "WHERE employee_id = ?";

        try (java.sql.Connection connection =
                     DatabaseConnection.getConnection();

             java.sql.PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, employee.getId());

            try (java.sql.ResultSet result =
                         statement.executeQuery()) {

                assertTrue(result.next());

                assertEquals(5000000.00,
                        result.getDouble("basic_pay"), 0.01);

                assertEquals(1000000.00,
                        result.getDouble("deductions"), 0.01);

                assertEquals(4000000.00,
                        result.getDouble("taxable_pay"), 0.01);

                assertEquals(400000.00,
                        result.getDouble("tax"), 0.01);

                assertEquals(4600000.00,
                        result.getDouble("net_pay"), 0.01);
            }
        }
    }


    @Test
    void givenEmployeeWithDepartments_shouldCreateAllRecords() {

        EmployeePayrollDBService service =
                new EmployeePayrollDBService();

        String name = "UC9_Test_" +
                java.util.UUID.randomUUID();

        EmployeePayrollData employee =
                service.addEmployeeWithDepartments(
                        name,
                        "F",
                        5000000.00,
                        java.time.LocalDate.now(),
                        java.util.List.of("Sales", "Marketing"));

        assertTrue(employee.getId() > 0);
        assertEquals(2, employee.getDepartments().size());

        String sql =
                "SELECT COUNT(*) FROM employee_department " +
                        "WHERE employee_id = ?";

        try (java.sql.Connection connection =
                     DatabaseConnection.getConnection();

             java.sql.PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, employee.getId());

            try (java.sql.ResultSet result =
                         statement.executeQuery()) {

                assertTrue(result.next());
                assertEquals(2, result.getInt(1));
            }

        } catch (java.sql.SQLException e) {
            fail("Database verification failed: " + e.getMessage());
        }
    }


    @Test
    void givenEmployeeWithDepartments_whenRetrieved_shouldLoadDepartments() {

        EmployeePayrollDBService service =
                new EmployeePayrollDBService();

        String name = "UC9_Retrieve_" +
                java.util.UUID.randomUUID();

        EmployeePayrollData inserted =
                service.addEmployeeWithDepartments(
                        name,
                        "F",
                        5000000.00,
                        java.time.LocalDate.now(),
                        java.util.List.of("Sales", "Marketing")
                );

        EmployeePayrollData retrieved =
                service.getEmployeeByName(name);

        assertEquals(inserted.getId(), retrieved.getId());
        assertTrue(retrieved.getDepartments().contains("Sales"));
        assertTrue(retrieved.getDepartments().contains("Marketing"));
        assertEquals(2, retrieved.getDepartments().size());
    }

    @Test
    void givenTerisa_whenSalaryUpdated_shouldMatchDatabase() {

        EmployeePayrollDBService service =
                new EmployeePayrollDBService();

        List<EmployeePayrollData> employees =
                service.readData();

        EmployeePayrollData terisa = employees.stream()
                .filter(e -> e.getName().equals("Terisa"))
                .findFirst()
                .orElseThrow();

        double newSalary = 3000000.00;

        service.updateEmployeeSalary("Terisa", newSalary);
        terisa.setSalary(newSalary);

        double databaseSalary =
                service.getEmployeeSalary("Terisa");

        assertEquals(newSalary, databaseSalary, 0.001);
        assertEquals(
                terisa.getSalary(),
                databaseSalary,
                0.001);
    }


    @Test
    void givenEmployeeName_whenRetrieved_shouldReturnCorrectEmployee() {

        EmployeePayrollDBService service =
                new EmployeePayrollDBService();

        EmployeePayrollData employee =
                service.getEmployeeByName("Terisa");

        assertNotNull(employee);
        assertEquals("Terisa", employee.getName());
        assertEquals(3000000.00, employee.getSalary(), 0.001);
    }

    @Test
    void givenEmployeePayrollDB_whenRetrieved_shouldReturnEmployees() {

        EmployeePayrollDBService service =
                new EmployeePayrollDBService();

        List<EmployeePayrollData> employees = service.readData();

        assertNotNull(employees);
        assertFalse(employees.isEmpty());

        assertTrue(
                employees.stream()
                        .anyMatch(e -> e.getName().equals("Bill"))
        );

    }
}
