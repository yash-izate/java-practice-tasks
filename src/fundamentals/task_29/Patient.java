package fundamentals.task_29;

public abstract class Patient {

    // Instance variables
    private int patientId;
    private String patientName;
    private int age;
    private String gender;
    private String contactNumber;

    // Static final constant
    private static final String HOSPITAL_NAME = "Tulio International Hospital";

    // Static variable
    private static int patientCount;

    // Parameterized constructor
    public Patient(int patientId, String patientName, int age, String gender, String contactNumber) {

        setPatientId(patientId);
        setPatientName(patientName);
        setAge(age);
        setGender(gender);
        setContactNumber(contactNumber);

        patientCount++;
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

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age <= 0) {
            throw new IllegalArgumentException("Enter valid age!");
        }
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        if (gender == null || gender.isBlank()) {
            throw new IllegalArgumentException("Enter gender!");
        }

        gender = gender.trim();

        if (!gender.equalsIgnoreCase("Male") && !gender.equalsIgnoreCase("Female") && !gender.equalsIgnoreCase(
                "Others")) {
            throw new IllegalArgumentException("Enter valid gender!");
        }

        this.gender = gender;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        if (contactNumber == null) {
            throw new IllegalArgumentException("Enter valid contact number!");
        }

        contactNumber = contactNumber.trim();

        if (!contactNumber.matches("[0-9]{10}")) {
            throw new IllegalArgumentException("Contact number must contain exactly 10 digits!");
        }

        this.contactNumber = contactNumber;
    }

    public static int getPatientCount() {
        return patientCount;
    }

    public static String getHospitalName() {
        return HOSPITAL_NAME;
    }

    // Abstract method
    public abstract double calculateMedicalCharges();

    // Common patient information
    public String displayPatientInfo() {
        return """
                Hospital Name: %s
                Patient ID: %d
                Patient Name: %s
                Patient Age: %d
                Gender: %s
                Contact Number: %s
                """.formatted(HOSPITAL_NAME, patientId, patientName, age, gender, contactNumber);
    }
}