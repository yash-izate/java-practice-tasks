package fundamentals.task_29;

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

        // patient array
        Patient[] patients = collectPatientRecords(sc, numberOfPatients);

        // display patients
        displayPatients(patients);


    }

    public static Patient[] collectPatientRecords(Scanner sc, int numberOfPatients) {
        Patient[] patients = new Patient[numberOfPatients];

        for (int i = 0; i < numberOfPatients; i++) {
            System.out.print("Enter patient id: ");
            int patientId = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter patient name: ");
            String patientName = sc.nextLine();
            System.out.print("Enter patient age: ");
            int age = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter patient gender: ");
            String gender = sc.nextLine();
            System.out.print("Enter contact number: ");
            String contactNumber = sc.nextLine();

            System.out.print("Enter weather the patient is (in or out): ");
            String patientType = sc.nextLine().trim();

            if (patientType == null || patientType.isBlank()) {
                throw new IllegalArgumentException("Please Provide Patient Type!");
            } else if (!patientType.equalsIgnoreCase("In") && !patientType.equalsIgnoreCase("Out")) {
                throw new IllegalArgumentException("Enter valid patient type!");
            } else if (patientType.equalsIgnoreCase("in")) {
                System.out.print("Enter number of days patient was admitted: ");
                int numberOfDays = sc.nextInt();
                sc.nextLine();
                System.out.print("Room charges per day: ");
                double roomChargesPerDay = sc.nextDouble();
                System.out.print("Enter medicine charges: ");
                double medicineCharges = sc.nextDouble();

                // inpatient call
                patients[i] = new InPatient(patientId, patientName, age, gender, contactNumber, numberOfDays,
                        roomChargesPerDay, medicineCharges);
            } else if (patientType.equalsIgnoreCase("Out")) {
                System.out.print("Enter consultation fee: ");
                double consultationFee = sc.nextDouble();
                System.out.print("Enter medicine charges: ");
                double medicineCharges = sc.nextDouble();
                sc.nextLine();

                // outpatient call
                patients[i] = new OutPatient(patientId, patientName, age, gender, contactNumber, consultationFee,
                        medicineCharges);

            }

            System.out.println();

        }

        return patients;
    }

    public static void displayPatients(Patient[] patients) {
        for (Patient patient : patients) {
            System.out.println(patient.displayPatientInfo());
        }
    }
}