package fundamentals.task_29;

public class InPatient extends Patient {
    private int numberOfDays;
    private double roomChargesPerDay;
    private double medicalCharges;

    public InPatient(int patientId, String patientName, int age, String gender, String contactNumber,
                     int numberOfDays, double roomChargesPerDay, double medicalCharges) {
        super(patientId, patientName, age, gender, contactNumber);
        setNumberOfDays(numberOfDays);
        setRoomChargesPerDay(roomChargesPerDay);
        setMedicalCharges(medicalCharges);
    }

    public int getNumberOfDays() {
        return numberOfDays;
    }

    public void setNumberOfDays(int numberOfDays) {
        if (numberOfDays <= 0) {
            throw new IllegalArgumentException("Enter valid number of days!");
        }
        this.numberOfDays = numberOfDays;
    }

    public double getRoomChargesPerDay() {
        return roomChargesPerDay;
    }

    public void setRoomChargesPerDay(double roomChargesPerDay) {
        if (roomChargesPerDay <= 0 || !Double.isFinite(roomChargesPerDay)) {
            throw new IllegalArgumentException("Enter valid room charges per day!");
        }
        this.roomChargesPerDay = roomChargesPerDay;
    }

    public double getMedicalCharges() {
        return medicalCharges;
    }

    public void setMedicalCharges(double medicalCharges) {
        if (medicalCharges < 0 || !Double.isFinite(medicalCharges)) {
            throw new IllegalArgumentException("Enter valid medical charges!");
        }
        this.medicalCharges = medicalCharges;
    }

    @Override
    public double calculateMedicalCharges() {
        return (numberOfDays * roomChargesPerDay) + medicalCharges;
    }

    @Override
    public String displayPatientInfo() {
        return super.displayPatientInfo() + "\n" + """
                Number Of Days Patient Admitted: %d
                Room Charges Per Day: %.2f
                Medical Charges: %.2f
                Total Bill: %.2f
                """.formatted(numberOfDays, roomChargesPerDay, medicalCharges, this.calculateMedicalCharges());
    }
}