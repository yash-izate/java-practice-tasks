package fundamentals.task_10;

public class Employee {
    private int employeeId;
    private String employeeName;
    private double monthlyBasicSalary;
    private double monthlyAllowance;
    private double bonusPercentage;

    public Employee() {
        this(0, "Unknown", 0.0, 0.0, 0.0);
    }

    public Employee(int employeeId, String employeeName) {
        this(employeeId, employeeName, 2_40_000, 24_000, 5);
    }

    public Employee(int employeeId, String employeeName, double monthlyBasicSalary, double monthlyAllowance,
                    double bonusPercentage) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.monthlyBasicSalary = monthlyBasicSalary;
        this.monthlyAllowance = monthlyAllowance;
        this.bonusPercentage = bonusPercentage;
    }

    public double calculateGrossMonthlySalary() {
        return monthlyBasicSalary + monthlyAllowance;
    }

    public double calculateAnnualBasicSalary() {
        return monthlyBasicSalary * 12;
    }

    public double calculateAnnualBonus() {
        return calculateAnnualBasicSalary() * (bonusPercentage / 100);
    }

    public double calculateAnnualSalary() {
        return calculateAnnualBasicSalary() + (monthlyAllowance * 12) + calculateAnnualBonus();
    }

    public double calculateTax() {
        if (calculateAnnualSalary() > 5_00_000) {
            return calculateAnnualSalary() * (10.0/100);
        } else {
            return calculateAnnualSalary() * (5.0/100);
        }
    }

    public double calculateNetAnnualSalary() {
        return calculateAnnualSalary() - calculateTax();
    }

    public String displayPayrollReport() {
        return "Employee Id: " + employeeId + "\n" +
                "Employee Name: " + employeeName + "\n" +
                "Monthly Basic Salary: " + monthlyBasicSalary + "\n" +
                "Monthly Allowance: " + monthlyAllowance + "\n" +
                "Bonus Percentage: " + bonusPercentage + "\n" +
                "Gross Monthly Salary: " + calculateGrossMonthlySalary() + "\n" +
                "Annual Basic Salary: " + calculateAnnualBasicSalary() + "\n" +
                "Annual Bonus: " + calculateAnnualBonus() + "\n" +
                "Annual Salary: " + calculateAnnualSalary() + "\n" +
                "Tax: " + calculateTax() + "\n" +
                "Net Annual Salary: " + calculateNetAnnualSalary() + "\n";
    }
}