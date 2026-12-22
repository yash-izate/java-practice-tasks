package fundamentals.task_14;

public class Employee {
    // instance variable
    private int employeeId;
    private String employeeName;
    private double monthlySalary;
    private int performanceRating;

    // static variable
    private static int totalEmployees;

    {
        totalEmployees++;
    }

    // constant variable
    final private String employeeCode;

    public Employee(int employeeId, String employeeName, double monthlySalary, int performanceRating,
                    String employeeCode) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.monthlySalary = monthlySalary;
        this.employeeCode = employeeCode;
        if (performanceRating >= 1 && performanceRating <= 5) {
            this.performanceRating = performanceRating;
        } else {
            this.performanceRating = 0;
            System.out.println("Invalid Rating provided. Default is 0");
        }
    }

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

    public static int getTotalEmployees() {
        return totalEmployees;
    }

    public String getEmployeeCode() {
        return employeeCode;
    }

    public double calculateAnnualSalary() {
        return monthlySalary * 12;
    }

    public double calculatePerformanceBonus() {
        double performanceBonusRate = switch (performanceRating) {
            case 5 -> 0.20;
            case 4 -> 0.15;
            case 3 -> 0.10;
            case 2 -> 0.05;
            default -> 0.0;
        };
        return calculateAnnualSalary() * performanceBonusRate;
    }

    public double calculateNetAnnualSalary() {
        double taxRate = 0.10;
        double taxableAmount = calculateAnnualSalary() + calculatePerformanceBonus();
        return calculateAnnualSalary() + calculatePerformanceBonus() - (taxableAmount * taxRate);
    }

    public void displayEmployeeDetails() {
        System.out.println("Employee Id: " + employeeId + "\n" + "Employee Name: " + employeeName + "\n" + "Monthly " +
                "Salary: " + monthlySalary + "\n" + "Performance Rating: " + performanceRating + "\n" + "Employee " +
                "Code: " + employeeCode + "\n");
    }

}