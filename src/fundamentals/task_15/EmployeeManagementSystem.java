/*
Scenario
A company maintains employee records in its HR department. Managers working in the Operations department need to access selected employee information and extend employee functionality.

Your task is to implement this system using Java packages and inheritance.
1. Employee.java – Parent class
Package: fundamentals.task_17.hr

Create an Employee class with:
- protected int employeeId
- protected String employeeName
- private double monthlySalary
- protected String designation
Requirements:
1. Create a parameterized constructor accepting all four fields.
2. Initialize the fields using this.
3. Create public getters and setters for all fields.
4. Validate monthly salary: it must be greater than zero.
5. Create displayEmployeeDetails() to display employee information.
6. Create displayRole() that prints the employee designation.
2. Manager.java – Child class
Package: fundamentals.task_17.operations

Create a Manager class that extends Employee.

Additional private fields:
- String department
- int teamSize
Requirements:
1. Import the Employee class from the HR package.
2. Create a parameterized constructor accepting all six values.
3. Use super() to initialize parent class fields.
4. Initialize manager-specific fields using this.
5. Directly access employeeId and employeeName through inherited protected access.
6. Do not directly access the parent's private monthlySalary.
7. Override displayRole():
   - Call the parent implementation using super.displayRole().
   - Print "Additional Role: Department Manager".
8. Create displayManagerDetails() that displays employee details, department, and team size.
9. Demonstrate access to the parent's designation using super.designation.
3. EmployeeManagementSystem.java
Package: fundamentals.task_17

Inside main():
1. Create two Employee objects.
2. Create two Manager objects.
3. Display all employee records.
4. Display manager records using displayManagerDetails().
5. Demonstrate inherited displayRole() and overridden displayRole().
6. Update one manager's salary using the inherited setter.
7. Display the updated salary using the inherited getter.
4. Restrictions
- Use all three packages exactly as specified.
- Do not duplicate parent-class fields inside Manager.
- Do not access private fields directly.
- Do not make all fields public to avoid access restrictions.
- Use super() for parent constructor initialization.
- Use super for parent method and variable access.
- No arrays, loops, or Scanner.
- Do not create unnecessary objects.
 */

package fundamentals.task_15;

import fundamentals.task_15.hr.Employee;
import fundamentals.task_15.operations.Manager;

public class EmployeeManagementSystem {
    public static void main(String[] args) {
        Employee employee1 = new Employee(1001, "Rahul", 60_000, "Java Developer");
        Employee employee2 = new Employee(1002, "Ojas", 60_000, " Associate Java Developer");

        Manager manager1 = new Manager(2001, "Yash", 90_000, "Chief Quality Officer", "Quality & Testing", 8);
        Manager manager2 = new Manager(2002,employee1, "Management", 6);

        System.out.println("=============== EMPLOYEE RECORDS ===============");
        System.out.println(employee1.displayEmployeeDetails());
        System.out.println(employee2.displayEmployeeDetails());

        System.out.println("=============== MANAGER RECORDS ===============");
        System.out.println(manager1.displayManagerDetails());
        System.out.println(manager2.displayManagerDetails());

        System.out.println("=============== DISPLAY ROLE ===============");
        employee1.displayRole();
        employee2.displayRole();
        manager1.displayRole();
        manager2.displayRole();
        System.out.println();

        // update manager record
        System.out.println("========== UPDATED MANAGER DETAILS ==========");
        manager1.setMonthlySalary(1_50_000.73);
        System.out.println("Updated salary of Manager " + manager1.getEmployeeName() + " is " + manager1.getMonthlySalary() + ".");
    }
}