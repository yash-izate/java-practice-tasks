/*
 * ============================================================
 * TASK 01: EMPLOYEE INFORMATION MANAGEMENT SYSTEM
 * ============================================================
 *
 * LECTURE: 13 - CONSTRUCTORS IN JAVA
 * DIFFICULTY: EASY
 * TYPE: FUNDAMENTALS ASSESSMENT
 *
 * SCENARIO:
 *
 * A company wants a basic Java application to create and
 * display employee information.
 *
 * REQUIREMENTS:
 *
 * PART 1: EMPLOYEE CLASS
 *
 * 1. Create an Employee class.
 *
 * 2. Declare the following instance variables:
 *      - employeeId (int)
 *      - employeeName (String)
 *      - age (int)
 *      - monthlySalary (double)
 *
 * PART 2: CONSTRUCTORS
 *
 * 3. Create a no-argument constructor that initializes:
 *      - employeeId = 0
 *      - employeeName = "Unknown"
 *      - age = 0
 *      - monthlySalary = 0.0
 *
 * 4. Create a parameterized constructor that accepts all
 *    four employee details.
 *
 * 5. Use the this keyword to distinguish instance variables
 *    from constructor parameters.
 *
 * PART 3: METHODS
 *
 * 6. Create a method named calculateAnnualSalary().
 *
 *      Annual Salary = Monthly Salary * 12
 *
 * 7. Create a method named displayEmployeeDetails().
 *
 * 8. Display all employee information, including annual salary.
 *
 * PART 4: OBJECT CREATION
 *
 * 9. Create three Employee objects in the main method:
 *
 *      - employee1 using the no-argument constructor.
 *      - employee2 using the parameterized constructor.
 *      - employee3 using the parameterized constructor.
 *
 * 10. Display the details of all three employees.
 *
 * PART 5: BASIC CALCULATIONS
 *
 * 11. Calculate the difference between the annual salaries
 *     of employee2 and employee3.
 *
 * 12. Display whether employee2 has a higher annual salary
 *     than employee3 using a relational operator.
 *
 * CONSTRAINTS:
 *
 * - Use separate Employee and EmployeeInformationSystem classes.
 * - Use appropriate primitive and reference data types.
 * - Use constructors to initialize objects.
 * - Use the this keyword.
 * - Use methods with return values.
 * - Use arithmetic and relational operators.
 * - Do not use Scanner or command-line arguments.
 * - Do not use arrays or loops.
 * - Do not use inheritance or advanced OOP concepts.
 * - Do not hardcode calculated results.
 *
 * EXPECTED OUTPUT FORMAT:
 *
 * ========== EMPLOYEE INFORMATION SYSTEM ==========
 *
 * Employee 1:
 * Employee ID:
 * Employee Name:
 * Age:
 * Monthly Salary:
 * Annual Salary:
 *
 * Employee 2:
 * Employee ID:
 * Employee Name:
 * Age:
 * Monthly Salary:
 * Annual Salary:
 *
 * Salary Comparison:
 * Annual Salary Difference:
 * Employee 2 Has Higher Salary:
 *
 * ============================================================
 * END OF TASK
 * ============================================================
 */

package fundamentals.task_09;

public class EmployeeInformationSystem {
    public static void main(String[] args) {
        Employee employee1 = new Employee();
        Employee employee2 = new Employee(1002, "Yash Izate", 33, 33000);
        Employee employee3 = new Employee(1003, "Kaushal Izate", 23, 63000);

        System.out.println("========== EMPLOYEE INFORMATION SYSTEM ==========");
        System.out.println("Employee 1: \n" + employee1.display());
        System.out.println("Employee 2: \n" + employee2.display());
        System.out.println("Employee 3: \n" + employee3.display());

        System.out.println("===================================================");

        System.out.println("Salary Comparison: ");
        System.out.println("Annual Salary Difference: " + Math.abs((employee2.calculateAnnualSalary()) - employee3.calculateAnnualSalary()));

       boolean isEmployee2HasHigherSalary = employee2.calculateAnnualSalary() > employee3.calculateAnnualSalary();
        System.out.println("Employee 2 has higher salary: " + isEmployee2HasHigherSalary);
    }
}