package fundamentals.task_29;

public class OutPatient extends Patient {

    private double consultationFee;
    private double medicineCharges;

    public OutPatient(int patientId, String patientName, int age, String gender, String contactNumber,
                      double consultationFee, double medicineCharges) {

        super(patientId, patientName, age, gender, contactNumber);

        setConsultationFee(consultationFee);
        setMedicineCharges(medicineCharges);
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        if (consultationFee < 0 || !Double.isFinite(consultationFee)) {
            throw new IllegalArgumentException("Enter valid consultation fee!");
        }
        this.consultationFee = consultationFee;
    }

    public double getMedicineCharges() {
        return medicineCharges;
    }

    public void setMedicineCharges(double medicineCharges) {
        if (medicineCharges < 0 || !Double.isFinite(medicineCharges)) {
            throw new IllegalArgumentException("Enter valid medicine charges!");
        }
        this.medicineCharges = medicineCharges;
    }

    @Override
    public double calculateMedicalCharges() {
        return consultationFee + medicineCharges;
    }

    @Override
    public String displayPatientInfo() {
        return super.displayPatientInfo() + """
                Consultation Fee: %.2f
                Medicine Charges: %.2f
                Total Bill: %.2f
                """.formatted(consultationFee, medicineCharges, calculateMedicalCharges());
    }
}