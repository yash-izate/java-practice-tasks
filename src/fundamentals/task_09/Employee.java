package fundamentals.task_09;

public class Employee {
    private int employeeId;
    private String employeeName;
    private int age;
    private double monthlySalary;

    public Employee() {
        this(0, "Unknown", 0, 0.0);
    }

    public Employee(int employeeId, String employeeName, int age, double monthlySalary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.age = age;
        this.monthlySalary = monthlySalary;
    }

    public double calculateAnnualSalary() {
        return this.monthlySalary * 12;
    }

    public String display() {
        return "Employee Id: " + employeeId + "\n" + "Employee Name: " + employeeName + "\n" + "Age: " + age + "\n" + "Monthly Salary: " + monthlySalary + "\n" + "Annual Salary: " + calculateAnnualSalary() + "\n";
    }
}