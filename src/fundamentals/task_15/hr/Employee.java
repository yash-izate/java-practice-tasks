package fundamentals.task_15.hr;

public class Employee {
    protected int employeeId;
    protected String employeeName;
    private double monthlySalary;
    protected String designation;

    public Employee(int employeeId, String employeeName, double monthlySalary, String designation) {
        setEmployeeId(employeeId);
        setEmployeeName(employeeName);
        setMonthlySalary(monthlySalary);
        setDesignation(designation);
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        if (employeeId <= 0) {
            throw new IllegalArgumentException("Enter a valid employee id!");
        }
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        if (employeeName == null || employeeName.isBlank()) {
            throw new IllegalArgumentException("Enter a valid employee name!");
        }
        this.employeeName = employeeName;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public void setMonthlySalary(double monthlySalary) {

        if (monthlySalary <= 0 || !Double.isFinite(monthlySalary)) {
            throw new IllegalArgumentException("Enter a valid monthly salary!");
        }
        this.monthlySalary = monthlySalary;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        if (designation == null || designation.isBlank()) {
            throw new IllegalArgumentException("Enter a valid employee designation!");
        }
        this.designation = designation;
    }

    public void displayRole() {
        System.out.println("Employee Designation: " + designation);
    }

    public String displayEmployeeDetails() {
        return "--------------------------------------\n" + "Employee Id: " + employeeId + "\n" + "Employee Name: " + employeeName + "\n" + "Monthly Salary: " + monthlySalary + "\n" + "Designation: " + designation + "\n" + "--------------------------------------\n";

    }
}