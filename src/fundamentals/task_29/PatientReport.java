package fundamentals.task_29;

public class PatientReport {
    private int reportId;
    private int patientId;
    private String parientName;
    private String reportType;
    private double totalCharges;

    public PatientReport(int reportId, int patientId, String parientName, String reportType, double totalCharges) {
        setReportId(reportId);
        setPatientId(patientId);
        setParientName(parientName);
        setReportType(reportType);
        setTotalCharges(totalCharges);
    }

    public int getReportId() {
        return reportId;
    }

    public void setReportId(int reportId) {
        if (reportId <= 0) {
            throw new IllegalArgumentException("Enter valid report id!");
        }
        this.reportId = reportId;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        if (patientId <= 0) {
            throw new IllegalArgumentException("Enter valid patient id!");
        }
        this.patientId = patientId;
    }

    public String getParientName() {
        return parientName;
    }

    public void setParientName(String parientName) {
        if (parientName == null || parientName.isBlank()) {
            throw new IllegalArgumentException("Enter valid patient name!");
        }
        this.parientName = parientName;
    }

    public String getReportType() {
        return reportType;
    }

    public void setReportType(String reportType) {
        if (reportType == null || reportType.isBlank()) {
            throw new IllegalArgumentException("Enter valid report type!");
        }
        this.reportType = reportType;
    }

    public double getTotalCharges() {
        return totalCharges;
    }

    public void setTotalCharges(double totalCharges) {
        if (totalCharges < 0 || !Double.isFinite(totalCharges)) {
            throw new IllegalArgumentException("Enter valid total charges!");
        }
        this.totalCharges = totalCharges;
    }

    public String displayReport() {
        return """
                ================ PATIENT MEDICAL REPORT ================
                Report Id: %d
                Patient Id: %d
                Patient Name: %s
                Report Type: %s
                Total Charges: %.2f
                """.formatted(reportId, patientId, parientName, reportType, totalCharges);
    }
}