package fundamentals.task_14;

public class Company {
    // static class variables
    static String companyName;
    private static String companyCode;
    private static int maximumEmployees;

    // static final variables
    static final int WORKING_DAYS = 22;

    // static block which executes before constructor
    static {
        companyName = "Infosys";
        companyCode = "INF001";
        maximumEmployees = 99;
        System.out.println("Company configuration initialized");
    }

    public static void setCompanyName(String newName) {
        Company.companyName = newName;
        System.out.println("Company name changes successfully!");
    }

    public static String getCompanyName() {
        return companyName;
    }

    public static String getCompanyCode() {
        return companyCode;
    }

    public static void setCompanyCode(String companyCode) {
        Company.companyCode = companyCode;
    }

    public static int getMaximumEmployees() {
        return maximumEmployees;
    }

    public static void setMaximumEmployees(int maximumEmployees) {
        Company.maximumEmployees = maximumEmployees;
    }


}