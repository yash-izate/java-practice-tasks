package fundamentals.task_16;

public class EmployeeSalarySystem {
    public static void main(String[] args) {

        Employee employee1 = new Developer(101, "Yash", 45000, 6000);
        Developer employee2 = new Developer(102, "Sharwari", 65000, 9000);

        Employee manager1 = new Manager(201, "Varad", 77000, 3000);
        Manager manager2 = new Manager(202, "Ojas", 87000, 3500);

        System.out.println("============ EMPLOYEE DETAILS ============");
        System.out.println(employee1.displayEmployeeDetails());
        System.out.println(employee2.displayEmployeeDetails());
        System.out.println(manager1.displayEmployeeDetails());
        System.out.println(manager2.displayEmployeeDetails());

        System.out.println("========== Display Salary ================");
        employee1.displaySalary();
        employee2.displaySalary();
        manager1.displaySalary();
        manager2.displaySalary();
    }
}