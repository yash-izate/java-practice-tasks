package fundamentals.task_12;

public class Employee {
    private final int employeeId;
    private final String employeeName;
    private String department;
    private double monthlySalary;
    private int performanceRating;

    public Employee() {
        this(0, "Unknown", "Unknown", 0.0, 0);
    }

    public Employee(int employeeId, String employeeName, double monthlySalary) {
        this(employeeId, employeeName, "General", monthlySalary, 3);
    }

    public Employee(int employeeId, String employeeName, String department, double monthlySalary,
                    int performanceRating) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.monthlySalary = monthlySalary;
        this.performanceRating = performanceRating;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getDepartment() {
        return department;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public int getPerformanceRating() {
        return performanceRating;
    }

    public double calculateAnnualSalary() {
        return monthlySalary * 12;
    }

    public double calculatePerformanceBonus() {
        double annualSalary = calculateAnnualSalary();
        return switch (performanceRating) {
            case 5 -> annualSalary * 0.20;
            case 4 -> annualSalary * 0.15;
            case 3 -> annualSalary * 0.10;
            case 2 -> annualSalary * 0.05;
            default -> 0;
        };
    }

    public double calculateAnnualGrossSalary() {
        return calculateAnnualSalary() + calculatePerformanceBonus();
    }

    public double calculateTax() {
        double annualGrossSalary = calculateAnnualGrossSalary();

        if (annualGrossSalary > 8_00_000) {
            return annualGrossSalary * 0.15;
        } else if (annualGrossSalary > 5_00_000) {
            return annualGrossSalary * 0.10;
        } else {
            return annualGrossSalary * 0.05;
        }
    }

    public double calculateNetAnnualSalary() {
        return calculateAnnualGrossSalary() - calculateTax();
    }

    public void displayEmployeeDetails() {
        System.out.println("----------------------------------------");
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Department: " + department);
        System.out.println("Monthly Salary: " + monthlySalary);
        System.out.println("Performance Rating: " + performanceRating);

        System.out.println("\n--- Payroll Details ---");
        System.out.println("Annual Salary: " + calculateAnnualSalary());
        System.out.println("Performance Bonus: " + calculatePerformanceBonus());
        System.out.println("Annual Gross Salary: " + calculateAnnualGrossSalary());
        System.out.println("Annual Tax: " + calculateTax());
        System.out.println("Net Annual Salary: " + calculateNetAnnualSalary());

        System.out.println("----------------------------------------");
    }
}