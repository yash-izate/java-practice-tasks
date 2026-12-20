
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
 * ------------------------------------------------------------
 * 7. SCORING (100 MARKS)
 * ------------------------------------------------------------
 *
 * Class design and encapsulation       : 10
 * Constructor overloading and chaining : 15
 * Object and array management          : 15
 * Payroll calculations                 : 15
 * Methods and modularity                : 15
 * Loops and conditional logic          : 10
 * Search and workforce analytics       : 10
 * Code quality and correctness         : 10
 *
 * ============================================================
 * END OF TASK
 * ============================================================
 */

package fundamentals.task_11;

public class WorkforceManagementSystem {

    public static void main(String[] args) {

        // Creating an array of Employee objects
        Employee[] employees = new Employee[5];

        // Creating employee objects using different constructors
        employees[0] = new Employee();

        employees[1] = new Employee(
                101, "Yash Izate", 30000
        );

        employees[2] = new Employee(
                102, "Rahul Sharma", 45000
        );

        employees[3] = new Employee(
                103, "Priya Patil", "IT", 55000, 5
        );

        employees[4] = new Employee(
                104, "Amit Verma", "Finance", 40000, 4
        );

        System.out.println("==========================================");
        System.out.println(" EMPLOYEE WORKFORCE MANAGEMENT SYSTEM");
        System.out.println("==========================================");

        // Display all employees
        displayAllEmployees(employees);

        // Payroll analytics
        System.out.println("\n========== WORKFORCE PAYROLL ANALYTICS ==========");

        System.out.println("Total Gross Payroll: "
                + calculateTotalGrossPayroll(employees));

        System.out.println("Total Tax Collected: "
                + calculateTotalTax(employees));

        System.out.println("Total Net Payroll: "
                + calculateTotalNetPayroll(employees));

        System.out.println("Average Monthly Salary: "
                + calculateAverageMonthlySalary(employees));

        // Highest-paid employee
        Employee highestPaid = findHighestPaidEmployee(employees);

        if (highestPaid != null) {
            System.out.println("\nHighest Paid Employee: "
                    + highestPaid.getEmployeeName());

            System.out.println("Annual Gross Salary: "
                    + highestPaid.calculateAnnualGrossSalary());
        }

        // Lowest-paid employee
        Employee lowestPaid = findLowestPaidEmployee(employees);

        if (lowestPaid != null) {
            System.out.println("\nLowest Paid Employee: "
                    + lowestPaid.getEmployeeName());

            System.out.println("Annual Gross Salary: "
                    + lowestPaid.calculateAnnualGrossSalary());
        }

        // Count high performers
        System.out.println("\nHigh Performance Employees: "
                + countHighPerformers(employees));

        // Search employee by ID
        System.out.println("\n========== EMPLOYEE SEARCH ==========");

        int searchId = 103;

        Employee searchedEmployee = searchEmployeeById(employees, searchId);

        if (searchedEmployee != null) {
            System.out.println("Employee Found!");
            searchedEmployee.displayEmployeeDetails();
        } else {
            System.out.println("Employee with ID " + searchId + " not found.");
        }
    }

    // Display all employees
    public static void displayAllEmployees(Employee[] employees) {

        for (Employee employee : employees) {

            if (employee != null) {
                employee.displayEmployeeDetails();
            }
        }
    }

    // Calculate total gross payroll
    public static double calculateTotalGrossPayroll(Employee[] employees) {

        double total = 0;

        for (Employee employee : employees) {

            if (employee != null) {
                total += employee.calculateAnnualGrossSalary();
            }
        }

        return total;
    }

    // Calculate total tax
    public static double calculateTotalTax(Employee[] employees) {

        double totalTax = 0;

        for (Employee employee : employees) {

            if (employee != null) {
                totalTax += employee.calculateTax();
            }
        }

        return totalTax;
    }

    // Calculate total net payroll
    public static double calculateTotalNetPayroll(Employee[] employees) {

        double totalNetSalary = 0;

        for (Employee employee : employees) {

            if (employee != null) {
                totalNetSalary += employee.calculateNetAnnualSalary();
            }
        }

        return totalNetSalary;
    }

    // Calculate average monthly salary
    public static double calculateAverageMonthlySalary(Employee[] employees) {

        double totalSalary = 0;
        int count = 0;

        for (Employee employee : employees) {

            if (employee != null) {
                totalSalary += employee.getMonthlySalary();
                count++;
            }
        }

        if (count == 0) {
            return 0;
        }

        return totalSalary / count;
    }

    // Find highest-paid employee
    public static Employee findHighestPaidEmployee(Employee[] employees) {

        Employee highestPaid = null;

        for (Employee employee : employees) {

            if (employee != null) {

                if (highestPaid == null ||
                        employee.calculateAnnualGrossSalary()
                                > highestPaid.calculateAnnualGrossSalary()) {

                    highestPaid = employee;
                }
            }
        }

        return highestPaid;
    }

    // Find lowest-paid employee
    public static Employee findLowestPaidEmployee(Employee[] employees) {

        Employee lowestPaid = null;

        for (Employee employee : employees) {

            if (employee != null) {

                if (lowestPaid == null ||
                        employee.calculateAnnualGrossSalary()
                                < lowestPaid.calculateAnnualGrossSalary()) {

                    lowestPaid = employee;
                }
            }
        }

        return lowestPaid;
    }

    // Count employees with rating 4 or 5
    public static int countHighPerformers(Employee[] employees) {

        int count = 0;

        for (Employee employee : employees) {

            if (employee != null) {

                if (employee.getPerformanceRating() >= 4) {
                    count++;
                }
            }
        }

        return count;
    }

    // Search employee using employee ID
    public static Employee searchEmployeeById(Employee[] employees, int employeeId) {

        for (Employee employee : employees) {

            if (employee != null) {

                if (employee.getEmployeeId() == employeeId) {
                    return employee;
                }
            }
        }

        return null;
    }
}