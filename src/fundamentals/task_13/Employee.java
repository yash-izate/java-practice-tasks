package fundamentals.task_13;

public class Employee {
    private int employeeId;
    private String employeeName;
    private double monthlySalary;
    private final int employeeCode;
    static final int MAX_WORKING_HOURS = 8;

    static String companyName = "Infosys";

    public Employee(int employeeId, String employeeName, double monthlySalary, int employeeCode) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.monthlySalary = monthlySalary;
        this.employeeCode = employeeCode;
    }

    public static void displayCompanyName() {
        System.out.println("Company Name: " + Employee.companyName);
    }

    public static int calculateTotalEmployees(int count) {
        return count;
    }

    public String displayEmployeeDetails() {
        return "------------------------------------" + "\n" +
                "Employee Id: " + employeeId + "\n" +
                "Employee Name: " + employeeName + "\n" +
                "Monthly Salary: " + monthlySalary + "\n" +
                "Employee Code: " + employeeCode + "\n" +
                "------------------------------------" + "\n" ;
    }
}