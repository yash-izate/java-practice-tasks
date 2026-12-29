package fundamentals.task_29;

public abstract class Patient {
    //    instance variable
    private int patientId;
    private String patientName;
    private int age;
    private String gender;
    private String contactNumber;

    //    final constant
    private static final String HOSPITAL_NAME = "Tulio International Hospital";

    //    static variable
    private static int patientCount;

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
            throw new IllegalArgumentException("Enter valid patient Id!");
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
        this.patientName = patientName;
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
            throw new NullPointerException("Enter gender!");
        } else if (!gender.equalsIgnoreCase("Male") && !gender.equalsIgnoreCase("Female") && !gender.equalsIgnoreCase("Others")) {
            throw new IllegalArgumentException("Enter valid gender!");
        }
        this.gender = gender;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        if (contactNumber == null || contactNumber.isBlank() || (contactNumber.trim().length() != 10)) {
            throw new IllegalArgumentException("Enter valid contact number!");
        }
        this.contactNumber = contactNumber;
    }

    public static int getPatientCount() {
        return patientCount;
    }

    public String getHospitalName() {
        return HOSPITAL_NAME;
    }

    public abstract double calculateMedicalCharges();

    public String displayPatientInfo() {
        return """
                Patient Id: %d
                Patient Name: %s
                Patient Age: %d
                Gender: %s
                Contact Number: %s
                """.formatted(patientId, patientName, age, gender,contactNumber.trim());
    }

}