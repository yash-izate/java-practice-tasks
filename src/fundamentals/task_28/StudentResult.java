package fundamentals.task_28;

public class StudentResult {
    private int studentId;
    private String studentName;
    private String subjectName;
    private double maximumMarks;
    private double marks;

    public StudentResult(int studentId, String studentName, String subjectName, double maximumMarks,double marks) {
        setStudentId(studentId);
        setStudentName(studentName);
        setSubjectName(subjectName);
        setMaximumMarks(maximumMarks);
        setMarks(marks);
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        if (studentId <= 0) {
            throw new IllegalArgumentException("Enter valid student id!");
        }
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        if (studentName == null || studentName.isBlank()) {
            throw new IllegalArgumentException("Enter valid student name!");
        }
        this.studentName = studentName;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        if (subjectName == null || subjectName.isBlank()) {
            throw new IllegalArgumentException("Enter valid subject name!");
        }
        this.subjectName = subjectName;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        if (!Double.isFinite(marks) || marks < 0 || marks > maximumMarks) {
            throw new IllegalArgumentException("Enter valid marks!");
        }
        this.marks = marks;
    }

    public double getMaximumMarks() {
        return maximumMarks;
    }

    private void setMaximumMarks(double maximumMarks) {
        if (!Double.isFinite(maximumMarks) || maximumMarks <= 0) {
            throw new IllegalArgumentException("Enter valid maximum marks!");
        }
        this.maximumMarks = maximumMarks;
    }


    public double calculatePercentage() {
        return (this.marks / this.maximumMarks) * 100;
    }

    public String getResultStatus() {
        double percentage = calculatePercentage();

        if (percentage >= 40) {
            return "Pass";
        } else {
            return "Fail";
        }
    }

    public String displayStudentReport() {
        return """
                Student Id: %d
                Student Name: %s
                Subject Name: %s
                Marks Obtained (out of %.2f): %.2f
                Percentage: %.2f
                Result: %s
                """.formatted(studentId, studentName, subjectName, maximumMarks, marks, calculatePercentage(),
                getResultStatus());
    }
}