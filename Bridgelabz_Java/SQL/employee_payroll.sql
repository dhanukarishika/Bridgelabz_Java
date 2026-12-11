
-- =====================================================
-- EMPLOYEE PAYROLL SERVICE
-- SQL ASSIGNMENT: UC1 TO UC7
-- =====================================================


-- =====================================================
-- UC1: CREATE EMPLOYEE PAYROLL DATABASE
-- =====================================================

CREATE DATABASE IF NOT EXISTS payroll_service;

SHOW DATABASES;

USE payroll_service;


-- =====================================================
-- RESET PRACTICE TABLE
-- WARNING: DELETES EXISTING EMPLOYEE PAYROLL DATA
-- =====================================================

DROP TABLE IF EXISTS employee_payroll;


-- =====================================================
-- UC2: CREATE EMPLOYEE PAYROLL TABLE
-- =====================================================

CREATE TABLE employee_payroll (
    id INT UNSIGNED NOT NULL AUTO_INCREMENT,
    name VARCHAR(150) NOT NULL,
    salary DECIMAL(12,2) NOT NULL,
    start DATE NOT NULL,
    PRIMARY KEY (id)
);

SHOW TABLES;

DESCRIBE employee_payroll;


-- =====================================================
-- UC3: INSERT EMPLOYEE PAYROLL DATA
-- =====================================================

INSERT INTO employee_payroll (name, salary, start)
VALUES
('Bill', 1000000.00, '2018-01-03'),
('Mark', 2000000.00, '2019-11-13'),
('Charlie', 3000000.00, '2020-05-21');


-- =====================================================
-- UC4: RETRIEVE ALL EMPLOYEE PAYROLL DATA
-- =====================================================

SELECT * FROM employee_payroll;

SELECT name, salary
FROM employee_payroll;


-- =====================================================
-- UC5: RETRIEVE SALARY AND DATE RANGE DATA
-- =====================================================

-- Retrieve Bill's salary

SELECT salary
FROM employee_payroll
WHERE name = 'Bill';


-- Retrieve employees within joining date range

SELECT *
FROM employee_payroll
WHERE start BETWEEN
CAST('2018-01-01' AS DATE)
AND DATE(NOW());


-- =====================================================
-- UC6: ADD GENDER COLUMN AND UPDATE EMPLOYEE DATA
-- =====================================================

ALTER TABLE employee_payroll
ADD COLUMN gender CHAR(1) AFTER name;


-- Update using PRIMARY KEY to avoid Safe Update errors

UPDATE employee_payroll
SET gender = 'M'
WHERE id = 1;

UPDATE employee_payroll
SET gender = 'F'
WHERE id = 2;

UPDATE employee_payroll
SET gender = 'M'
WHERE id = 3;


-- Verify gender values

SELECT *
FROM employee_payroll
ORDER BY id;


-- =====================================================
-- UC7: AGGREGATE FUNCTIONS AND GROUP BY
-- =====================================================

-- SUM, AVG, MIN, MAX AND COUNT BY GENDER

SELECT
    gender,
    SUM(salary) AS total_salary,
    AVG(salary) AS average_salary,
    MIN(salary) AS minimum_salary,
    MAX(salary) AS maximum_salary,
    COUNT(*) AS employee_count
FROM employee_payroll
GROUP BY gender;


-- Total salary by gender

SELECT gender, SUM(salary) AS total_salary
FROM employee_payroll
GROUP BY gender;


-- Average salary by gender

SELECT gender, AVG(salary) AS average_salary
FROM employee_payroll
GROUP BY gender;


-- Minimum salary by gender

SELECT gender, MIN(salary) AS minimum_salary
FROM employee_payroll
GROUP BY gender;


-- Maximum salary by gender

SELECT gender, MAX(salary) AS maximum_salary
FROM employee_payroll
GROUP BY gender;


-- Number of employees by gender

SELECT gender, COUNT(*) AS employee_count
FROM employee_payroll
GROUP BY gender;


-- =====================================================
-- FINAL VERIFICATION
-- =====================================================

SELECT *
FROM employee_payroll
ORDER BY id;

SELECT COUNT(*) AS total_employees
FROM employee_payroll;

-- =====================================================
-- END OF SQL ASSIGNMENT UC1 TO UC7
-- =====================================================