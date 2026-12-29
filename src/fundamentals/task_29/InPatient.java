package fundamentals.task_29;

public class InPatient extends Patient {

    private int numberOfDays;
    private double roomChargesPerDay;
    private double medicineCharges;

    public InPatient(int patientId, String patientName, int age, String gender, String contactNumber,
                     int numberOfDays, double roomChargesPerDay, double medicineCharges) {

        super(patientId, patientName, age, gender, contactNumber);

        setNumberOfDays(numberOfDays);
        setRoomChargesPerDay(roomChargesPerDay);
        setMedicineCharges(medicineCharges);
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

    public double getMedicineCharges() {
        return medicineCharges;
    }

    public void setMedicineCharges(double medicineCharges) {
        if (medicineCharges < 0 || !Double.isFinite(medicineCharges)) {
            throw new IllegalArgumentException("Enter valid medical charges!");
        }
        this.medicineCharges = medicineCharges;
    }

    @Override
    public double calculateMedicalCharges() {
        return (numberOfDays * roomChargesPerDay) + medicineCharges;
    }

    @Override
    public String displayPatientInfo() {
        return super.displayPatientInfo() + """
                Number Of Days Patient Admitted: %d
                Room Charges Per Day: %.2f
                Medical Charges: %.2f
                Total Bill: %.2f
                """.formatted(numberOfDays, roomChargesPerDay, medicineCharges, calculateMedicalCharges());
    }
}