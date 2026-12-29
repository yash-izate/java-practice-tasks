package fundamentals.task_29;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class HospitalManagementSystem {

    public static final String FILE_PATH = "src/fundamentals/task_29/hospital_patient_reports.txt";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Hospital Management System!");
        System.out.print("How many patients need registration? : ");

        int numberOfPatients = sc.nextInt();

        if (numberOfPatients <= 0) {
            throw new IllegalArgumentException("Enter valid number of patients!");
        }

        // Collect patient records
        Patient[] patients = collectPatientRecords(sc, numberOfPatients);


        // Display registered patients
        displayPatients(patients);

        // patient report generation
        PatientReport[] patientReports = generatePatientReports(patients);

        // hospital records analytics
        System.out.println(hospitalRecordsAnalytics(patients));

        // write records
        writePatientReports(patientReports);

        //read records
        readPatientReports();

        // total revenue from file
        System.out.println("Total Revenue from file: " + calculateRevenueFromFile());

        sc.close();
    }

    public static Patient[] collectPatientRecords(Scanner sc, int numberOfPatients) {

        Patient[] patients = new Patient[numberOfPatients];

        // Store registered patient IDs
        ArrayList<Integer> patientIds = new ArrayList<>();

        for (int i = 0; i < numberOfPatients; i++) {

            System.out.println("\nRegistration for Patient " + (i + 1));

            // Patient ID validation
            int patientId;

            while (true) {
                System.out.print("Enter patient ID: ");
                patientId = sc.nextInt();

                if (patientId <= 0) {
                    System.out.println("Patient ID must be positive.");
                } else if (patientIds.contains(patientId)) {
                    System.out.println("Patient ID already exists. Enter another ID.");
                } else {
                    patientIds.add(patientId);
                    break;
                }
            }

            sc.nextLine();

            // Common patient details
            System.out.print("Enter patient name: ");
            String patientName = sc.nextLine();

            System.out.print("Enter patient age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter patient gender: ");
            String gender = sc.nextLine();

            System.out.print("Enter contact number: ");
            String contactNumber = sc.nextLine();

            // Patient type selection
            String patientType;

            while (true) {
                System.out.print("Is the patient InPatient or OutPatient (In/Out)? ");
                patientType = sc.nextLine().trim();

                if (patientType.equalsIgnoreCase("In") || patientType.equalsIgnoreCase("Out")) {
                    break;
                }

                System.out.println("Invalid patient type. Enter In or Out.");
            }

            // Create InPatient object
            if (patientType.equalsIgnoreCase("In")) {

                System.out.print("Enter number of days patient was admitted: ");
                int numberOfDays = sc.nextInt();

                System.out.print("Enter room charges per day: ");
                double roomChargesPerDay = sc.nextDouble();

                System.out.print("Enter medicine charges: ");
                double medicineCharges = sc.nextDouble();

                patients[i] = new InPatient(patientId, patientName, age, gender, contactNumber, numberOfDays,
                        roomChargesPerDay, medicineCharges);

            }

            // Create OutPatient object
            else {

                System.out.print("Enter consultation fee: ");
                double consultationFee = sc.nextDouble();

                System.out.print("Enter medicine charges: ");
                double medicineCharges = sc.nextDouble();

                patients[i] = new OutPatient(patientId, patientName, age, gender, contactNumber, consultationFee,
                        medicineCharges);
            }

            sc.nextLine();
        }

        return patients;
    }

    // Display all registered patients using runtime polymorphism
    public static void displayPatients(Patient[] patients) {

        System.out.println("\n========== REGISTERED PATIENTS ==========");

        for (Patient patient : patients) {
            System.out.println(patient.displayPatientInfo());
            System.out.println("------------------------------------------");
        }
    }

    // Patient report generator
    public static PatientReport[] generatePatientReports(Patient[] patients) {

        PatientReport[] patientReports = new PatientReport[patients.length];

        for (int i = 0; i < patients.length; i++) {

            if (patients[i] == null) {
                throw new IllegalArgumentException("Patient record cannot be null!");
            }

            int reportId = 1000 + i;

            String reportType;

            if (patients[i] instanceof InPatient) {
                reportType = "InPatient";
            } else if (patients[i] instanceof OutPatient) {
                reportType = "OutPatient";
            } else {
                throw new IllegalArgumentException("Unsupported patient type!");
            }

            patientReports[i] = new PatientReport(reportId, patients[i].getPatientId(), patients[i].getPatientName(),
                    reportType, patients[i].calculateMedicalCharges());
        }

        // Display generated reports
        for (PatientReport patientReport : patientReports) {
            System.out.println(patientReport.displayReport());
        }

        return patientReports;

    }

    public static String hospitalRecordsAnalytics(Patient[] patients) {
        int totalPatients = patients.length;

        if (patients == null || patients.length == 0) {
            return "No patient records available.";
        }

        int countInPatients = 0;
        int countOutPatients = 0;
        double totalRevenue = 0;
        double averagePatientCharges;
        Patient highestBillPatient = patients[0];

        for (int i = 0; i < totalPatients; i++) {

            if (patients[i] == null) {
                throw new IllegalArgumentException("Patient array contains an empty record.");
            }

            double currentPatientCharges = patients[i].calculateMedicalCharges();

            // count patient types
            if (patients[i] instanceof InPatient) {
                countInPatients++;
            } else if (patients[i] instanceof OutPatient) {
                countOutPatients++;
            }
            // total revenue
            totalRevenue += currentPatientCharges;

            if (currentPatientCharges > highestBillPatient.calculateMedicalCharges()) {
                highestBillPatient = patients[i];
            }
        }

        averagePatientCharges = totalRevenue / totalPatients;

        return """
                ========== HOSPITAL BILLING ANALYTICS ==========
                
                Total Hospital Revenue : %.2f
                Average Patient Charges: %.2f
                
                Highest Patient Bill:
                Patient ID             : %d
                Patient Name           : %s
                Bill Amount            : %.2f
                
                Total InPatients       : %d
                Total OutPatients      : %d
                
                """.formatted(totalRevenue, averagePatientCharges, highestBillPatient.getPatientId(),
                highestBillPatient.getPatientName(), highestBillPatient.calculateMedicalCharges(), countInPatients,
                countOutPatients);
    }

    public static void writePatientReports(PatientReport[] reports) {
        // Your implementation

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            System.out.println("Writing Hospital Records...........!");
            writer.newLine();

            for (PatientReport patientReport : reports) {
                writer.write(patientReport.displayReport());
                writer.newLine();
            }

            System.out.println("File written successfully...........!");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void readPatientReports() {
        // Your implementation
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {

            System.out.println("File Reading started..........!");
            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            System.out.println("File Read Successfully!");

        } catch (IOException e) {
            System.out.println("Error:" + e.getMessage());
        }
    }

    public static double calculateRevenueFromFile() {
        double totalRevenue = 0.0;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {

            System.out.println("Processing data from file!");

            String line;
            String prefix = "Total Charges:";

            while ((line = reader.readLine()) != null) {

                if (line.startsWith(prefix)) {
                    try {
                        double charges = Double.parseDouble(line.substring(prefix.length()).trim());

                        totalRevenue += charges;

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid charge data found: " + line);
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return totalRevenue;
    }
}