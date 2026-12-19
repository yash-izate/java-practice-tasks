package fundamentals.task_05;

class CompanyInfo {
    private String name;
    private String location;
    private String industry;

    public CompanyInfo(String name, String location, String industry) {
        this.name = name;
        this.location = location;
        this.industry = industry;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getIndustry() {
        return industry;
    }

    public void display() {



        System.out.println("\n============ COMPANY INFORMATION ============");
        System.out.printf("%-25s : %-25s%n", "Company Name", getName());
        System.out.printf("%-25s : %-25s%n", "Company Location", getLocation());
        System.out.printf("%-25s : %-25s%n", "Company Industry", getIndustry());
        System.out.println("\nWelcome to our company!\n");
        System.out.println("=============================================");

    }
}