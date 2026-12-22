package fundamentals.task_16;

public class Developer extends Employee {
    private double projectAllowance;

    public Developer(int employeeId, String employeeName, double basicSalary, double projectAllowance) {
        super(employeeId, employeeName, basicSalary);
        this.projectAllowance = projectAllowance;
    }

    @Override
    public double calculateSalary() {
        return basicSalary + projectAllowance;
    }

    @Override
    public String displayEmployeeDetails() {
        return super.displayEmployeeDetails() + "Developer Allowance: " + projectAllowance + "\n" + "------------------------------------\n" ;
    }
}