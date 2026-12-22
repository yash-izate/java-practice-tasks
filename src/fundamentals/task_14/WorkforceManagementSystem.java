package fundamentals.task_14;

public class WorkforceManagementSystem {
    public static void main(String[] args) {
        System.out.println("========== WORKFORCE MANAGEMENT SYSTEM STARTED ==========");
        System.out.println("---------- COMPANY DETAILS ---------");
        System.out.println("Company name: " + Company.getCompanyName());
        System.out.println("Company code: " + Company.getCompanyCode());
        System.out.println("Maximum employees: " + Company.getMaximumEmployees());
        System.out.println("Working Days: " + Company.WORKING_DAYS);
        System.out.println("------------------------------------\n");

        // employees array
        Employee[] employees = new Employee[5];

        employees[0] = new Employee(101, "Rahul", 25_500, 3, "emp@101");
        employees[1] = new Employee(102, "Pravin", 55_500, 5, "emp@102");
        employees[2] = new Employee(103, "Prachi", 90_500, 4, "emp@103");
        employees[3] = new Employee(104, "Pradyna", 35_500, 1, "emp@104");
        employees[4] = new Employee(105, "Ankita", 65_500, 0, "emp@105");

        // display all employees records
        System.out.println("---------- EMPLOYEE RECORDS ----------");
        displayAllEmployees(employees);
        System.out.println("------------------------------------\n");

        // COMPANY ANALYSIS
        System.out.println("---------- COMPANY ANALYSIS ----------");
        // total employee count
        System.out.println("Total Employee Count: " + Employee.getTotalEmployees());
        // total annual net salary
        System.out.println("Total Annual Net Salary: " + calculateTotalAnnualNetPayroll(employees));
        // average annual net salary
        System.out.println("Average Annual Net Salary: " + calculateAverageAnnualNetSalary(employees));
        System.out.println("------------------------------------\n");

        // update company
        Company.setCompanyName("T.C.S.");
        Company.setCompanyCode("TCS911");
        Company.setMaximumEmployees(1500);

        // print new company details
        System.out.println("---------- UPDATED COMPANY DETAILS ---------");
        System.out.println("Company name: " + Company.getCompanyName());
        System.out.println("Company code: " + Company.getCompanyCode());
        System.out.println("Maximum employees: " + Company.getMaximumEmployees());
        System.out.println("Working Days: " + Company.WORKING_DAYS);
        System.out.println("------------------------------------\n");
    }

    // display employees
    public static void displayAllEmployees(Employee[] employees) {
        for (Employee employee : employees) {
            if (employee != null) {
                employee.displayEmployeeDetails();
            }
        }
    }

    // total annual net payroll
    public static double calculateTotalAnnualNetPayroll(Employee[] employees) {
        double totalAnnualPayroll = 0;
        for (Employee employee : employees) {
            if (employee != null) {
                totalAnnualPayroll += employee.calculateNetAnnualSalary();
            }
        }
        return totalAnnualPayroll;
    }

    // average annual net salary
    public static double calculateAverageAnnualNetSalary(Employee[] employees) {
        int count = 0;
        double sumAnnualNetSalary = 0;

        for (Employee employee : employees) {
            if (employee != null) {
                sumAnnualNetSalary += employee.calculateNetAnnualSalary();
                count++;
            }
        }
        if (count < 1) {
            return 0.0;
        }
        return sumAnnualNetSalary / count;
    }
}