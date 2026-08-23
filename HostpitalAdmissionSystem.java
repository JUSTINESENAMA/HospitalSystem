/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hostpitaladmissionsystem;

import PatientCategory.HospitalManager;
import PatientCategory.Inpatient;
import PatientCategory.Patient;
import java.util.Scanner;

/**
 *
 * @JUSTINE SENAMA
 */
public class HostpitalAdmissionSystem {
        private static Scanner scanner = new Scanner(System.in);
    private static HospitalManager manager = new HospitalManager();

    public static void main(String[] args) {

        int choice;

        do {

            displayMenu();

            choice = getInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    registerPatient();
                    break;

                case 2:
                    searchPatient();
                    break;

                case 3:
                    updatePatient();
                    break;

                case 4:
                    deletePatient();
                    break;

                case 5:
                    manager.displayAllPatients();
                    break;

                case 6:
                    allocateBed();
                    break;

                case 7:
                    releaseBed();
                    break;

                case 8:
                    manager.displayWardLayout();
                    break;

                case 9:
                    manager.displayAvailableBeds();
                    break;

                case 10:
                    manager.displayOccupiedBeds();
                    break;

                case 11:
                    manager.displayWardReport();
                    break;

                case 12:
                    sortPatients();
                    break;

                case 0:
                    System.out.println("Thank you for using MediCare Hospital System.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);

        scanner.close();
    }

    private static void displayMenu() {

        System.out.println("\n========================================");
        System.out.println("   MEDICARE HOSPITAL ADMISSION SYSTEM");
        System.out.println("========================================");

        System.out.println("1. Register Patient");
        System.out.println("2. Search Patient");
        System.out.println("3. Update Patient");
        System.out.println("4. Delete Patient");
        System.out.println("5. Display All Patients");

        System.out.println("6. Allocate Bed");
        System.out.println("7. Release Bed");
        System.out.println("8. Display Ward Layout");
        System.out.println("9. Display Available Beds");
        System.out.println("10. Display Occupied Beds");

        System.out.println("11. Generate Ward Report");
        System.out.println("12. Sort Patients");

        System.out.println("0. Exit");

        System.out.println("========================================");
    }

    private static void registerPatient() {

        System.out.println("\n===== REGISTER PATIENT =====");

        String patientId = getString("Patient ID: ");

        if (manager.searchPatient(patientId) != null) {
            System.out.println("Error: Patient ID already exists.");
            return;
        }

        String firstName = getString("First Name: ");
        String lastName = getString("Last Name: ");
        int age = getInt("Age: ");
        String gender = getString("Gender: ");
        String condition = getString("Medical Condition: ");

        System.out.println("\nPatient Category:");
        System.out.println("1. Inpatient");
        System.out.println("2. Outpatient");
        System.out.println("3. Emergency");

        int categoryChoice = getInt("Choose category: ");

        Patient patient;

        switch (categoryChoice) {

            case 1:

                int wardNumber = getInt("Ward Number: ");

                patient = new Inpatient(
                        patientId,
                        firstName,
                        lastName,
                        age,
                        gender,
                        condition,
                        wardNumber
                );

                break;

            case 2:

                patient = new Patient(
                        patientId,
                        firstName,
                        lastName,
                        age,
                        gender,
                        condition,
                        PatientCategory.OUTPATIENT
                );

                break;

            case 3:

                patient = new Patient(
                        patientId,
                        firstName,
                        lastName,
                        age,
                        gender,
                        condition,
                        PatientCategory.EMERGENCY
                );

                break;

            default:
                System.out.println("Invalid category.");
                return;
        }

        if (manager.registerPatient(patient)) {
            System.out.println("Patient registered successfully.");
        } else {
            System.out.println("Patient could not be registered.");
        }
    }

    private static void searchPatient() {

        System.out.println("\n===== SEARCH PATIENT =====");

        String patientId = getString("Enter Patient ID: ");

        Patient patient = manager.searchPatient(patientId);

        if (patient == null) {
            System.out.println("Patient not found.");
        } else {
            patient.displayDetails();
        }
    }

    private static void updatePatient() {

        System.out.println("\n===== UPDATE PATIENT =====");

        String patientId = getString("Enter Patient ID: ");

        Patient patient = manager.searchPatient(patientId);

        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }

        String firstName = getString("New First Name: ");
        String lastName = getString("New Last Name: ");
        int age = getInt("New Age: ");
        String gender = getString("New Gender: ");
        String condition = getString("New Medical Condition: ");

        if (manager.updatePatient(
                patientId,
                firstName,
                lastName,
                age,
                gender,
                condition)) {

            System.out.println("Patient updated successfully.");

        } else {
            System.out.println("Patient could not be updated.");
        }
    }

    private static void deletePatient() {

        System.out.println("\n===== DELETE PATIENT =====");

        String patientId = getString("Enter Patient ID: ");

        if (manager.deletePatient(patientId)) {
            System.out.println("Patient deleted successfully.");
        } else {
            System.out.println("Patient not found.");
        }
    }


    private static void allocateBed() {

        System.out.println("\n===== ALLOCATE BED =====");

        if (!manager.areBedsAvailable()) {
            System.out.println("No beds are available.");
            return;
        }

        String patientId = getString("Patient ID: ");

        Patient patient = manager.searchPatient(patientId);

        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }

        if (!(patient instanceof Inpatient)) {
            System.out.println(
                    "Only Inpatients may be allocated a hospital bed."
            );
            return;
        }

        manager.displayAvailableBeds();

        String bedNumber = getString("Enter bed number: ");

        if (manager.allocateBed(patientId, bedNumber)) {

            System.out.println(
                    "Bed " + bedNumber
                    + " allocated successfully."
            );

        } else {

            System.out.println(
                    "Bed allocation failed. "
                    + "The bed may be occupied or invalid."
            );
        }
    }

    private static void releaseBed() {

        System.out.println("\n===== RELEASE BED =====");

        manager.displayOccupiedBeds();

        String bedNumber = getString("Enter bed number to release: ");

        if (manager.releaseBed(bedNumber)) {
            System.out.println("Bed released successfully.");
        } else {
            System.out.println("Bed could not be released.");
        }
    }

    private static void sortPatients() {

        System.out.println("\n===== SORT PATIENTS =====");

        System.out.println("1. Sort by Surname");
        System.out.println("2. Sort by Patient ID");

        int choice = getInt("Choose option: ");

        if (choice == 1) {

            manager.sortBySurname();

            System.out.println("Patients sorted by surname.");

            manager.displayAllPatients();

        } else if (choice == 2) {

            manager.sortByPatientId();

            System.out.println("Patients sorted by Patient ID.");

            manager.displayAllPatients();

        } else {

            System.out.println("Invalid choice.");
        }
    }

    private static String getString(String message) {

        System.out.print(message);

        return scanner.nextLine();
    }

    private static int getInt(String message) {

        while (true) {

            try {

                System.out.print(message);

                return Integer.parseInt(scanner.nextLine());

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid number."
                );
            }
        }
    }
}



