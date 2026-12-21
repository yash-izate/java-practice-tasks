
/*
 * ============================================================
 * TASK 03: EMPLOYEE WORKFORCE & PAYROLL ANALYTICS SYSTEM
 * ============================================================
 *
 * Difficulty: Advanced
 * Assessment: Cumulative (Lectures 01–13)
 *
 * FILES:
 * 1. Employee.java
 * 2. WorkforceManagementSystem.java
 *
 * PACKAGE:
 * fundamentals.task_11
 *
 * ------------------------------------------------------------
 * 1. EMPLOYEE CLASS
 * ------------------------------------------------------------
 *
 * Create an Employee class with the following private fields:
 *
 * - employeeId       (int)
 * - employeeName     (String)
 * - department       (String)
 * - monthlySalary    (double)
 * - performanceRating (int)
 *
 * Implement:
 *
 * A. A no-argument constructor that initializes suitable defaults.
 *
 * B. A parameterized constructor accepting:
 *    employeeId, employeeName, monthlySalary
 *
 *    Set department to "General" and performanceRating to 3.
 *
 * C. A fully parameterized constructor accepting all five fields.
 *
 * D. Use constructor chaining wherever appropriate.
 *
 * E. Use this keyword correctly to distinguish instance variables
 *    from constructor parameters.
 *
 * ------------------------------------------------------------
 * 2. EMPLOYEE CALCULATION METHODS
 * ------------------------------------------------------------
 *
 * Implement the following methods:
 *
 * A. calculateAnnualSalary()
 *    - monthlySalary * 12
 *
 * B. calculatePerformanceBonus()
 *    - Rating 5: 20% of annual salary
 *    - Rating 4: 15% of annual salary
 *    - Rating 3: 10% of annual salary
 *    - Rating 2: 5% of annual salary
 *    - Rating 1: No bonus
 *
 * C. calculateAnnualGrossSalary()
 *    - Annual salary + performance bonus
 *
 * D. calculateTax()
 *    - Annual gross salary above 8,00,000: 15%
 *    - Above 5,00,000 and up to 8,00,000: 10%
 *    - Otherwise: 5%
 *
 * E. calculateNetAnnualSalary()
 *    - Annual gross salary - tax
 *
 * F. displayEmployeeDetails()
 *    - Display all employee information and calculations.
 *
 * ------------------------------------------------------------
 * 3. WORKFORCE MANAGEMENT SYSTEM
 * ------------------------------------------------------------
 *
 * Create a separate WorkforceManagementSystem class.
 *
 * Inside main():
 *
 * A. Create an array capable of storing 5 Employee objects.
 *
 * B. Initialize all 5 positions using different constructors:
 *    - One object using the no-argument constructor.
 *    - Two objects using the three-argument constructor.
 *    - Two objects using the fully parameterized constructor.
 *
 * C. Assign realistic employee information.
 *
 * D. Display all employee records using a loop.
 *
 * E. Calculate and display:
 *    - Total annual gross payroll.
 *    - Total annual tax collected.
 *    - Total annual net payroll.
 *    - Average monthly salary.
 *
 * F. Identify and display:
 *    - Employee with the highest annual gross salary.
 *    - Employee with the lowest annual gross salary.
 *    - Number of employees with performance rating 4 or 5.
 *
 * G. Search for an employee using employeeId.
 *    - Display employee details if found.
 *    - Display an appropriate message if not found.
 *
 * ------------------------------------------------------------
 * 4. METHOD REQUIREMENTS
 * ------------------------------------------------------------
 *
 * Implement separate methods for:
 *
 * - displayAllEmployees()
 * - calculateTotalGrossPayroll()
 * - calculateTotalTax()
 * - calculateTotalNetPayroll()
 * - calculateAverageMonthlySalary()
 * - findHighestPaidEmployee()
 * - findLowestPaidEmployee()
 * - countHighPerformers()
 * - searchEmployeeById()
 *
 * Pass the employee array to methods wherever required.
 *
 * Do not put all application logic inside main().
 *
 * ------------------------------------------------------------
 * 5. TECHNICAL CONSTRAINTS
 * ------------------------------------------------------------
 *
 * - Use Java classes and objects.
 * - Use private instance variables.
 * - Use constructors and constructor overloading.
 * - Use constructor chaining with this().
 * - Use arrays of objects.
 * - Use loops for traversal.
 * - Use conditional statements for decisions.
 * - Use methods for calculations and operations.
 * - Use appropriate primitive data types.
 * - Use String methods where useful.
 * - Use arithmetic, relational and logical operators.
 * - Handle an empty employee slot if applicable.
 *
 * NOT ALLOWED:
 * - ArrayList or other collections.
 * - Inheritance or interfaces.
 * - Scanner or other user-input mechanisms.
 * - Database or file handling.
 * - Streams or lambda expressions.
 * - Hardcoded final payroll totals.
 *
 * ------------------------------------------------------------
 * 6. EXPECTED OUTPUT
 * ------------------------------------------------------------
 *
 * Your program should display:
 *
 * 1. Employee details for all five employees.
 * 2. Individual payroll calculations.
 * 3. Total gross payroll.
 * 4. Total tax collected.
 * 5. Total net payroll.
 * 6. Average monthly salary.
 * 7. Highest-paid employee.
 * 8. Lowest-paid employee.
 * 9. High-performance employee count.
 * 10. Employee search result.
 *
 * Exact formatting is your responsibility.
 *
 * ============================================================
 * END OF TASK
 * ============================================================
 */

package fundamentals.task_12;

public class WorkForceManagementSystem {
    public static void main(String[] args) {

        // employee array
        Employee[] employees = new Employee[6];

        employees[0] = new Employee();

        employees[1] = new Employee(101, "Rahul", 25000);

        employees[2] = new Employee(102, "Ojas", "Management", 35000, 4);

        employees[3] = new Employee(103, "Yash", "Development", 55000, 5);

        employees[4] = new Employee(104, "Shivam", "Testing", 23_000.23, 1);

        employees[5] = new Employee(105, "Varad", "Accounts", 15_000, 3);

        // display all employee records
        System.out.println("==========================================");
        System.out.println(" EMPLOYEE WORKFORCE MANAGEMENT SYSTEM");
        System.out.println("==========================================");
        displayAllEmployees(employees);

        // Payroll analytics
        System.out.println("\n========== WORKFORCE PAYROLL ANALYTICS ==========");

        // total payroll
        System.out.println("Total Annual Gross Payroll: " + calculateTotalGrossPayroll(employees));

        // total tax collected
        System.out.println("Total Annual Tax Collected: " + calculateTotalTax(employees));

        // total annual net payroll
        System.out.println("Total Annual Net Payroll: " + calculateNetPayroll(employees));

        // average monthly salary
        System.out.println("Average Monthly Salary: " + calculateAverageMonthlySalary(employees));

        // highest paid employee
        System.out.println("Highest Paid Employee: " + findHighestPaidEmployee(employees).getEmployeeName());

        // lowest paid employee
        System.out.println("Lowest Paid Employee: " + findLowestPaidEmployee(employees).getEmployeeName());

        // count high performers
        System.out.println("Total High Performers: " + countHighPerformers(employees));

        // search employee by id
        System.out.println("Is Employee Present: " + searchEmployeeId(employees, 103));

    }

    // display all records
    public static void displayAllEmployees(Employee[] employees) {
        if (employees == null) {
            return;
        }

        for (Employee employee : employees) {
            employee.displayEmployeeDetails();
        }
    }

    // total payroll
    public static double calculateTotalGrossPayroll(Employee[] employees) {
        if (employees == null) {
            return 0.0;
        }

        double totalGrossPayroll = 0.0;
        for (Employee employee : employees) {
            totalGrossPayroll += employee.calculateAnnualGrossSalary();
        }
        return totalGrossPayroll;
    }

    // total tax collected
    public static double calculateTotalTax(Employee[] employees) {
        if (employees == null) {
            return 0.0;
        }

        double totalTax = 0.0;
        for (Employee employee : employees) {
            totalTax += employee.calculateTax();
        }
        return totalTax;
    }

    // total annual net payroll
    public static double calculateNetPayroll(Employee[] employees) {
        if (employees == null) {
            return 0.0;
        }
        double annualNetPayroll = 0.0;
        for (Employee employee : employees) {
            annualNetPayroll += employee.calculateNetAnnualSalary();
        }
        return annualNetPayroll;
    }

    // average  monthly salary
    public static double calculateAverageMonthlySalary(Employee[] employees) {
        if (employees == null) {
            return 0.0;
        }

        double averageMonthlySalary = 0.0;
        for (Employee employee : employees) {
            averageMonthlySalary += employee.getMonthlySalary();
        }

        return averageMonthlySalary / employees.length;
    }

    // highest paid employee
    public static Employee findHighestPaidEmployee(Employee[] employees) {
        double max = Integer.MIN_VALUE;
        Employee e = null;
        for (Employee employee : employees) {
            if(employee.calculateAnnualGrossSalary() > max) {
                e = employee;
                max = employee.calculateAnnualGrossSalary();
            }
        }
        return e;
    }

    // lowest paid employee
    public static Employee findLowestPaidEmployee(Employee[] employees) {
        double min = Integer.MAX_VALUE;
        Employee e = null;
        for (Employee employee : employees) {
            if(employee.calculateAnnualGrossSalary() < min) {
                e = employee;
                min = employee.calculateAnnualGrossSalary();
            }
        }
        return e;
    }

    // count high performers >=4
    public static int countHighPerformers(Employee[] employees) {
        int count = 0;

        for (Employee employee : employees) {
            if (employee.getPerformanceRating() >= 4) {
                count++;
            }
        }
        return count;
    }

    // search employee
    public static boolean searchEmployeeId(Employee[] employees, int targetId) {
       boolean isPresent = false;
        for (Employee employee : employees) {
            if (employee.getEmployeeId() == targetId) {
                isPresent = true;
            }
        }
        return isPresent;
    }
}