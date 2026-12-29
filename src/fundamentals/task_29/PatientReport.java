package fundamentals.task_29;

public class PatientReport {

    private int reportId;
    private int patientId;
    private String patientName;
    private String reportType;
    private double totalCharges;

    public PatientReport(int reportId, int patientId, String patientName, String reportType, double totalCharges) {

        setReportId(reportId);
        setPatientId(patientId);
        setPatientName(patientName);
        setReportType(reportType);
        setTotalCharges(totalCharges);
    }

    public int getReportId() {
        return reportId;
    }

    public void setReportId(int reportId) {
        if (reportId <= 0) {
            throw new IllegalArgumentException("Enter valid report ID!");
        }
        this.reportId = reportId;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        if (patientId <= 0) {
            throw new IllegalArgumentException("Enter valid patient ID!");
        }
        this.patientId = patientId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        if (patientName == null || patientName.isBlank()) {
            throw new IllegalArgumentException("Enter valid patient name!");
        }
        this.patientName = patientName.trim();
    }

    public String getReportType() {
        return reportType;
    }

    public void setReportType(String reportType) {
        if (reportType == null || reportType.isBlank()) {
            throw new IllegalArgumentException("Enter valid report type!");
        }

        reportType = reportType.trim();

        if (!reportType.equalsIgnoreCase("InPatient") && !reportType.equalsIgnoreCase("OutPatient")) {
            throw new IllegalArgumentException("Report type must be InPatient or OutPatient!");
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
                ========== PATIENT MEDICAL REPORT ==========
                Report ID: %d
                Patient ID: %d
                Patient Name: %s
                Report Type: %s
                Total Charges: %.2f
                ============================================
                """.formatted(reportId, patientId, patientName, reportType, totalCharges);
    }
}