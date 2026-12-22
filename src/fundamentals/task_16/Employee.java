package fundamentals.task_16;

abstract class Employee {
    protected int employeeId;
    protected String employeeName;
    protected double basicSalary;

    public Employee(int employeeId, String employeeName, double basicSalary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.basicSalary = basicSalary;
    }

    public abstract double calculateSalary();

    public void displaySalary() {
        System.out.println("Calculated Salary: " + calculateSalary());
    }

    public String displayEmployeeDetails() {
        return "------------------------------------\n" + "Employee Id: " + employeeId + "\n" + "Employee Name: " + employeeName + "\n" + "Basic Salary: " + basicSalary + "\n";
    }
}