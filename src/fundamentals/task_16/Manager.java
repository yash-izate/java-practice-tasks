package fundamentals.task_16;

public class Manager extends Employee {
    private double managerAllowance;

    public Manager(int employeeId, String employeeName, double basicSalary, double managerAllowance) {
        super(employeeId, employeeName, basicSalary);
        this.managerAllowance = managerAllowance;
    }

    @Override
    public double calculateSalary() {
        return basicSalary + managerAllowance;
    }

    @Override
    public String displayEmployeeDetails() {
        return super.displayEmployeeDetails() + "Manager Allowance: " + managerAllowance + "\n" + "------------------------------------\n";
    }
}