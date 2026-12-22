package fundamentals.task_15.operations;

import fundamentals.task_15.hr.Employee;

public class Manager extends Employee {
    private String department;
    private int teamSize;

    public Manager(int employeeId, String employeeName, double monthlySalary, String designation, String department, int teamSize) {
        super(employeeId, employeeName, monthlySalary, designation);
        setDepartment(department);
        setTeamSize(teamSize);
    }

    public Manager(int employeeId, Employee employee, String department, int teamSize) {
        super(employeeId, employee.getEmployeeName(), employee.getMonthlySalary(),
                employee.getDesignation());
        setDepartment(department);
        setTeamSize(teamSize);
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        if (department == null || department.isBlank()) {
            throw new IllegalArgumentException("Enter valid department!");
        }
        this.department = department;
    }

    public int getTeamSize() {
        return teamSize;
    }

    public void setTeamSize(int teamSize) {
        if (teamSize < 0) {
            throw new IllegalArgumentException("Invalid team size!");
        }
        this.teamSize = teamSize;
    }

    @Override
    public void displayRole() {
        super.displayRole();
        System.out.println("Additional Role: Department Manager.");
    }

    public String displayManagerDetails() {
        return "--------------------------------------\n" + super.displayEmployeeDetails() + "Department: " + department + "\n" + "Parent's " +
                "Designation: " + super.designation + "\n" + "Team " + "Size:" + " " + teamSize + "\n" +
                "--------------------------------------\n";
    }
}