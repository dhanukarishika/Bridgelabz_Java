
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
