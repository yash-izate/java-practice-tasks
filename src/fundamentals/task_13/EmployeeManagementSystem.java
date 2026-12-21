
/*
 * ============================================================
 * TASK 01: EMPLOYEE COMPANY INFORMATION SYSTEM
 * ============================================================
 *
 * Package: fundamentals.task_13
 *
 * Files:
 * 1. Employee.java
 * 2. EmployeeManagementSystem.java
 *
 * SCENARIO:
 * A company wants to maintain employee information.
 * Every employee belongs to the same company, but each
 * employee has individual details.
 *
 * ------------------------------------------------------------
 * 1. EMPLOYEE CLASS
 * ------------------------------------------------------------
 *
 * Create an Employee class with:
 *
 * Instance variables:
 * - employeeId (int)
 * - employeeName (String)
 * - monthlySalary (double)
 *
 * Static variable:
 * - companyName (String), initialized to "Infosys"
 *
 * Final variable:
 * - employeeCode (int)
 *
 * Requirements:
 *
 * 1. Create a parameterized constructor accepting:
 *    employeeId, employeeName, monthlySalary, employeeCode.
 *
 * 2. Initialize all final variables through the constructor.
 *
 * 3. Create a static method:
 *    displayCompanyName()
 *
 * 4. Create an instance method:
 *    displayEmployeeDetails()
 *
 * 5. Create a static method:
 *    calculateTotalEmployees(int count)
 *    It should return the supplied count.
 *
 * 6. Create a static final variable:
 *    MAX_WORKING_HOURS = 8
 *
 * ------------------------------------------------------------
 * 2. EMPLOYEE MANAGEMENT SYSTEM
 * ------------------------------------------------------------
 *
 * Create EmployeeManagementSystem.java.
 *
 * Inside main():
 *
 * 1. Create three Employee objects.
 *
 * 2. Display the company name using the class name.
 *
 * 3. Display all three employee records.
 *
 * 4. Change the company name using the class name to "TCS".
 *
 * 5. Display the company name again.
 *
 * 6. Display the maximum working hours.
 *
 * 7. Display the total number of employees using the
 *    static method.
 *
 * ------------------------------------------------------------
 * 3. RESTRICTIONS
 * ------------------------------------------------------------
 *
 * - Use static and instance members correctly.
 * - Use final and static final correctly.
 * - Do not create unnecessary objects.
 * - Do not use arrays or loops.
 * - Do not use Scanner.
 * - Do not hardcode calculated results.
 *
 * ------------------------------------------------------------
 * 4. EXPECTED OUTPUT
 * ------------------------------------------------------------
 *
 * Company Name: Infosys
 *
 * Employee 1 details
 * Employee 2 details
 * Employee 3 details
 *
 * Company Name: TCS
 * Maximum Working Hours: 8
 * Total Employees: 3
 *
 * ============================================================
 * END OF TASK
 * ============================================================
 */

package fundamentals.task_13;

public class EmployeeManagementSystem {
    public static void main(String[] args) {
        Employee employee1 = new Employee(101, "Yash", 23_000, 9111);
        Employee employee2 = new Employee(102, "Kaushal", 63_000, 9222);
        Employee employee3 = new Employee(103, "Sharwari", 17_000, 9333);

        System.out.println("========== Employee Details ==========");

        System.out.println(employee1.displayEmployeeDetails());
        System.out.println(employee2.displayEmployeeDetails());
        System.out.println(employee3.displayEmployeeDetails());

        System.out.println("========= Company Details ==========");
        System.out.println("Company Name: " + Employee.companyName);

        Employee.companyName = "TCS";
        Employee.displayCompanyName();

        System.out.println("Max Working Hour: " + Employee.MAX_WORKING_HOURS);
        System.out.println("Total Employees: " + Employee.calculateTotalEmployees(3));

    }
}