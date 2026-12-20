package fundamentals.task_11;

public class Employee {

    private int employeeId;
    private String employeeName;
    private String department;
    private double monthlySalary;
    private int performanceRating;

    // No-argument constructor
    public Employee() {
        this(0, "Unknown", "General", 0.0, 3);
    }

    // Three-argument constructor
    public Employee(int employeeId, String employeeName, double monthlySalary) {
        this(employeeId, employeeName, "General", monthlySalary, 3);
    }

    // Fully parameterized constructor
    public Employee(int employeeId, String employeeName, String department, double monthlySalary,
                    int performanceRating) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.monthlySalary = monthlySalary;
        this.performanceRating = performanceRating;
    }

    // Calculate annual basic salary
    public double calculateAnnualSalary() {
        return monthlySalary * 12;
    }

    // Calculate performance bonus
    public double calculatePerformanceBonus() {

        double bonusPercentage;

        if (performanceRating == 5) {
            bonusPercentage = 20;
        } else if (performanceRating == 4) {
            bonusPercentage = 15;
        } else if (performanceRating == 3) {
            bonusPercentage = 10;
        } else if (performanceRating == 2) {
            bonusPercentage = 5;
        } else {
            bonusPercentage = 0;
        }

        return calculateAnnualSalary() * bonusPercentage / 100;
    }

    // Calculate annual gross salary
    public double calculateAnnualGrossSalary() {
        return calculateAnnualSalary() + calculatePerformanceBonus();
    }

    // Calculate annual tax
    public double calculateTax() {

        double annualGrossSalary = calculateAnnualGrossSalary();

        if (annualGrossSalary > 800000) {
            return annualGrossSalary * 0.15;
        } else if (annualGrossSalary > 500000) {
            return annualGrossSalary * 0.10;
        } else {
            return annualGrossSalary * 0.05;
        }
    }

    // Calculate annual net salary
    public double calculateNetAnnualSalary() {
        return calculateAnnualGrossSalary() - calculateTax();
    }

    // Display employee information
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

    // Getter methods for workforce analytics
    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public int getPerformanceRating() {
        return performanceRating;
    }
}