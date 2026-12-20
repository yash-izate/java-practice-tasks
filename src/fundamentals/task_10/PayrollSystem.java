/*
 * ============================================================
 * TASK 02: EMPLOYEE PAYROLL PROCESSING SYSTEM
 * ============================================================
 *
 * LECTURE: 13 - CONSTRUCTORS IN JAVA
 * DIFFICULTY: MODERATE
 *
 * SCENARIO:
 *
 * A company wants to develop a basic payroll application
 * that calculates employee salaries, bonuses and deductions.
 *
 * ============================================================
 * PART 1: EMPLOYEE CLASS
 * ============================================================
 *
 * 1. Create an Employee class with private instance variables:
 *
 *      - employeeId (int)
 *      - employeeName (String)
 *      - monthlyBasicSalary (double)
 *      - monthlyAllowance (double)
 *      - bonusPercentage (double)
 *
 * ============================================================
 * PART 2: CONSTRUCTOR OVERLOADING
 * ============================================================
 *
 * 2. Create three constructors:
 *
 *    Constructor 1: No-argument constructor.
 *
 *      Initialize all fields with appropriate default values.
 *
 *    Constructor 2: Accept employee ID and employee name.
 *
 *      Initialize:
 *      - Monthly Basic Salary = 20000
 *      - Monthly Allowance = 2000
 *      - Bonus Percentage = 5
 *
 *    Constructor 3: Accept all five employee details.
 *
 * 3. Use constructor chaining wherever appropriate.
 *
 * 4. Use the this keyword to distinguish instance variables
 *    from constructor parameters.
 *
 * ============================================================
 * PART 3: PAYROLL METHODS
 * ============================================================
 *
 * 5. Create the following methods:
 *
 *    calculateGrossMonthlySalary()
 *      = Basic Salary + Allowance
 *
 *    calculateAnnualBasicSalary()
 *      = Basic Salary * 12
 *
 *    calculateAnnualBonus()
 *      = Annual Basic Salary * Bonus Percentage / 100
 *
 *    calculateAnnualSalary()
 *      = Annual Basic Salary
 *        + (Monthly Allowance * 12)
 *        + Annual Bonus
 *
 * 6. Create a method named calculateTax():
 *
 *      If annual salary is greater than 500000:
 *          Tax = 10% of annual salary
 *
 *      Otherwise:
 *          Tax = 5% of annual salary
 *
 * 7. Create a method named calculateNetAnnualSalary():
 *
 *      Net Annual Salary = Annual Salary - Tax
 *
 * 8. Create a method named displayPayrollReport() to display
 *    all employee details and payroll calculations.
 *
 * ============================================================
 * PART 4: PAYROLL SYSTEM
 * ============================================================
 *
 * 9. Create a separate PayrollSystem class containing main().
 *
 * 10. Create three employee objects:
 *
 *      - employee1 using the no-argument constructor.
 *      - employee2 using the two-parameter constructor.
 *      - employee3 using the full parameterized constructor.
 *
 * 11. Display payroll reports for all employees.
 *
 * 12. Compare the net annual salaries of employee2 and
 *     employee3.
 *
 * 13. Display which employee receives the higher net salary.
 *
 * ============================================================
 * CONSTRAINTS
 * ============================================================
 *
 * - Use separate Employee and PayrollSystem classes.
 * - Use private instance variables.
 * - Use constructor overloading.
 * - Use constructor chaining with this().
 * - Use methods with appropriate return types.
 * - Use arithmetic and relational operators.
 * - Use if-else statements.
 * - Do not use Scanner or command-line arguments.
 * - Do not use arrays or loops.
 * - Do not use inheritance or interfaces.
 * - Do not hardcode calculated results.
 *
 * ============================================================
 * EXPECTED OUTPUT
 * ============================================================
 *
 * ========== EMPLOYEE PAYROLL SYSTEM ==========
 *
 * Employee 1:
 * Employee ID:
 * Employee Name:
 * Gross Monthly Salary:
 * Annual Basic Salary:
 * Annual Bonus:
 * Annual Salary:
 * Tax:
 * Net Annual Salary:
 *
 * Employee 2:
 * [Same report fields]
 *
 * Employee 3:
 * [Same report fields]
 *
 * ========== NET SALARY COMPARISON ==========
 *
 * Employee 2 Net Salary:
 * Employee 3 Net Salary:
 * Salary Difference:
 * Higher Net Salary:
 *
 * ============================================
 *
 *
============================================================
 * END OF TASK
 * ============================================================
 */

package fundamentals.task_10;

public class PayrollSystem {
    public static void main(String[] args) {
        Employee employee1 = new Employee();
        Employee employee2 = new Employee(102, "Yash Izate");
        Employee employee3 = new Employee(103, "Sharwari Mondhe", 6_60_000, 72_000, 10);

        System.out.println("========== EMPLOYEE PAYROLL SYSTEM ==========");
        System.out.println("Employee 1: \n" + employee1.displayPayrollReport());

        System.out.println("Employee 2: \n" +    employee2.displayPayrollReport());

        System.out.println("Employee 3: \n" +   employee3.displayPayrollReport());

        System.out.println("=========== NET SALARY COMPARISON ===========");
        System.out.println("Employee 2 Net Salary: " + employee2.calculateNetAnnualSalary());
        System.out.println("Employee 3 Net Salary: " + employee3.calculateNetAnnualSalary());
        System.out.println("Salary Difference: " + Math.abs(employee2.calculateNetAnnualSalary() - employee3.calculateNetAnnualSalary()));

        if (employee2.calculateNetAnnualSalary() > employee3.calculateNetAnnualSalary()) {
            System.out.println("Higher Net Salary: Employee 2");
        } else if (employee3.calculateNetAnnualSalary() > employee2.calculateNetAnnualSalary()) {
            System.out.println("Higher Net Salary: Employee 3");
        } else {
            System.out.println("Both employees have equal net salaries.");
        }
    }
}