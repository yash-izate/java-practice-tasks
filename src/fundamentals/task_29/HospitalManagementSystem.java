package fundamentals.task_29;

import java.util.ArrayList;
import java.util.Scanner;

public class HospitalManagementSystem {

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
        generatePatientReports(patients);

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

    // patient report generator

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


}