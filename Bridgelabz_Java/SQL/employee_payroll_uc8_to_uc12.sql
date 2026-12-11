USE payroll_service;
DESCRIBE employee_payroll;

USE payroll_service;

-- UC8: Extend Employee Payroll Table

ALTER TABLE employee_payroll
ADD COLUMN phone VARCHAR(20),
ADD COLUMN address VARCHAR(255)
    DEFAULT 'Not Provided',
ADD COLUMN department VARCHAR(100)
    NOT NULL DEFAULT 'Unassigned';

-- Update employee details using primary keys

UPDATE employee_payroll
SET phone = '9000000001',
    address = 'Mumbai',
    department = 'Sales'
WHERE id = 1;

UPDATE employee_payroll
SET phone = '9000000002',
    address = 'Delhi',
    department = 'Marketing'
WHERE id = 2;

UPDATE employee_payroll
SET phone = '9000000003',
    address = 'Bangalore',
    department = 'Finance'
WHERE id = 3;

-- Verify UC8
SELECT * FROM employee_payroll;

USE payroll_service;

-- UC9: Add payroll-related columns

ALTER TABLE employee_payroll
ADD COLUMN basic_pay DECIMAL(12,2),
ADD COLUMN deductions DECIMAL(12,2),
ADD COLUMN taxable_pay DECIMAL(12,2),
ADD COLUMN income_tax DECIMAL(12,2),
ADD COLUMN net_pay DECIMAL(12,2);

-- Set basic pay and deductions
UPDATE employee_payroll
SET basic_pay = salary,
    deductions = ROUND(salary * 0.10, 2)
WHERE id IN (1, 2, 3);

-- Calculate taxable pay
UPDATE employee_payroll
SET taxable_pay = basic_pay - deductions
WHERE id IN (1, 2, 3);

-- Calculate illustrative income tax
UPDATE employee_payroll
SET income_tax = ROUND(taxable_pay * 0.10, 2)
WHERE id IN (1, 2, 3);

-- Calculate final net pay
UPDATE employee_payroll
SET net_pay = taxable_pay - income_tax
WHERE id IN (1, 2, 3);

SELECT
    id,
    name,
    salary,
    basic_pay,
    deductions,
    taxable_pay,
    income_tax,
    net_pay
FROM employee_payroll
ORDER BY id;


-- =====================================================
-- UC11: IMPLEMENT EMPLOYEE PAYROLL RELATIONSHIPS
-- =====================================================

USE payroll_service;

-- 1. Create Department Table

CREATE TABLE IF NOT EXISTS department (
    department_id INT AUTO_INCREMENT PRIMARY KEY,
    department_name VARCHAR(100) NOT NULL UNIQUE
);

-- 2. Insert Departments

INSERT IGNORE INTO department (department_name)
VALUES
('Sales'),
('Marketing'),
('Finance');

-- 3. Create Employee-Department Junction Table

CREATE TABLE IF NOT EXISTS employee_department (
    employee_id INT UNSIGNED NOT NULL,
    department_id INT NOT NULL,

    PRIMARY KEY (employee_id, department_id),

    FOREIGN KEY (employee_id)
        REFERENCES employee_payroll(id),

    FOREIGN KEY (department_id)
        REFERENCES department(department_id)
);

-- 4. Link employees to their existing departments
-- (based on the department values from UC8)

INSERT IGNORE INTO employee_department
    (employee_id, department_id)
SELECT e.id, d.department_id
FROM employee_payroll e
JOIN department d
    ON e.department = d.department_name;

-- 5. Assign Bill to an additional department
-- Demonstrates many-to-many relationship

INSERT IGNORE INTO employee_department
    (employee_id, department_id)
SELECT e.id, d.department_id
FROM employee_payroll e
CROSS JOIN department d
WHERE e.name = 'Bill'
AND d.department_name = 'Marketing';

-- 6. Verify Employee-Department Relationships

SELECT
    e.id,
    e.name,
    d.department_name
FROM employee_payroll e
JOIN employee_department ed
    ON e.id = ed.employee_id
JOIN department d
    ON ed.department_id = d.department_id
ORDER BY e.id, d.department_name;

-- 7. Verify UC7 salary aggregations still work

SELECT
    gender,
    SUM(salary) AS total_salary,
    AVG(salary) AS average_salary,
    MIN(salary) AS minimum_salary,
    MAX(salary) AS maximum_salary,
    COUNT(*) AS employee_count
FROM employee_payroll
GROUP BY gender;

-- =====================================================
-- BRIDGELABZ EMPLOYEE PAYROLL SERVICE
-- UC12: VERIFY QUERIES AFTER ER IMPLEMENTATION
-- =====================================================

USE payroll_service;

-- UC4: Retrieve all employee payroll records

SELECT *
FROM employee_payroll
ORDER BY id;


-- UC5: Retrieve salary for a particular employee

SELECT name, salary
FROM employee_payroll
WHERE name = 'Bill';


-- UC5: Retrieve employees within a joining date range

SELECT *
FROM employee_payroll
WHERE start BETWEEN
CAST('2018-01-01' AS DATE)
AND DATE(NOW());


-- UC7: Aggregate employee salaries by gender

SELECT
    gender,
    SUM(salary) AS total_salary,
    AVG(salary) AS average_salary,
    MIN(salary) AS minimum_salary,
    MAX(salary) AS maximum_salary,
    COUNT(*) AS employee_count
FROM employee_payroll
GROUP BY gender;


-- Verify employee-department relationships

SELECT
    e.id AS employee_id,
    e.name AS employee_name,
    d.department_name
FROM employee_payroll e
JOIN employee_department ed
    ON e.id = ed.employee_id
JOIN department d
    ON ed.department_id = d.department_id
ORDER BY e.id, d.department_name;


-- Retrieve employees belonging to Sales

SELECT
    e.id,
    e.name,
    d.department_name
FROM employee_payroll e
JOIN employee_department ed
    ON e.id = ed.employee_id
JOIN department d
    ON ed.department_id = d.department_id
WHERE d.department_name = 'Sales';


-- Count distinct employees without duplicates

SELECT COUNT(DISTINCT e.id) AS total_employees
FROM employee_payroll e
LEFT JOIN employee_department ed
    ON e.id = ed.employee_id;


-- =====================================================
-- END OF UC12
-- =====================================================
