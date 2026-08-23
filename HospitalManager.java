/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PatientCategory;

/**
 *
 * @JUSTINE
 */
import java.util.ArrayList;
import java.util.Comparator;

public class HospitalManager {

    private ArrayList<Patient> patients;
    private ArrayList<Bed> beds;

    public HospitalManager() {

        patients = new ArrayList<>();
        beds = new ArrayList<>();

        // Create 20 beds
        for (int i = 1; i <= 20; i++) {

            String bedNumber;

            if (i < 10) {
                bedNumber = "B0" + i;
            } else {
                bedNumber = "B" + i;
            }

            beds.add(new Bed(bedNumber));
        }
    }

    public boolean registerPatient(Patient patient) {

        if (searchPatient(patient.getPatientId()) != null) {
            return false;
        }

        patients.add(patient);
        return true;
    }

    public Patient searchPatient(String patientId) {

        for (Patient patient : patients) {

            if (patient.getPatientId().equalsIgnoreCase(patientId)) {
                return patient;
            }
        }

        return null;
    }

    public boolean updatePatient(String patientId,
                                 String firstName,
                                 String lastName,
                                 int age,
                                 String gender,
                                 String medicalCondition) {

        Patient patient = searchPatient(patientId);

        if (patient == null) {
            return false;
        }

        patient.setFirstName(firstName);
        patient.setLastName(lastName);
        patient.setAge(age);
        patient.setGender(gender);
        patient.setMedicalCondition(medicalCondition);

        return true;
    }

    public boolean deletePatient(String patientId) {

        Patient patient = searchPatient(patientId);

        if (patient == null) {
            return false;
        }

        if (patient instanceof Inpatient) {

            Inpatient inpatient = (Inpatient) patient;

            if (!inpatient.getBedNumber().equals("Not Allocated")) {
                releaseBed(inpatient.getBedNumber());
            }
        }

        patients.remove(patient);

        return true;
    }

    public void displayAllPatients() {

        if (patients.isEmpty()) {
            System.out.println("No patients registered.");
            return;
        }

        System.out.println("\n===== ALL REGISTERED PATIENTS =====");

        for (Patient patient : patients) {
            patient.displayDetails();
        }
    }

    public boolean allocateBed(String patientId, String bedNumber) {

        Patient patient = searchPatient(patientId);

        if (patient == null) {
            return false;
        }

        if (!(patient instanceof Inpatient)) {
            return false;
        }

        Inpatient inpatient = (Inpatient) patient;

        if (!inpatient.getBedNumber().equals("Not Allocated")) {
            return false;
        }

        Bed selectedBed = findBed(bedNumber);

        if (selectedBed == null) {
            return false;
        }

        if (selectedBed.isOccupied()) {
            return false;
        }

        selectedBed.occupy(patientId);
        inpatient.setBedNumber(bedNumber);

        return true;
    }

    public boolean releaseBed(String bedNumber) {

        Bed bed = findBed(bedNumber);

        if (bed == null || !bed.isOccupied()) {
            return false;
        }

        String patientId = bed.getPatientId();

        Patient patient = searchPatient(patientId);

        if (patient instanceof Inpatient) {

            Inpatient inpatient = (Inpatient) patient;

            inpatient.setBedNumber("Not Allocated");
        }

        bed.release();

        return true;
    }

    private Bed findBed(String bedNumber) {

        for (Bed bed : beds) {

            if (bed.getBedNumber().equalsIgnoreCase(bedNumber)) {
                return bed;
            }
        }

        return null;
    }

    public boolean areBedsAvailable() {

        for (Bed bed : beds) {

            if (!bed.isOccupied()) {
                return true;
            }
        }

        return false;
    }

    public void displayWardLayout() {

        System.out.println("\n========== WARD LAYOUT ==========");

        for (int i = 0; i < beds.size(); i++) {

            Bed bed = beds.get(i);

            System.out.printf("%-25s", bed.toString());

            if ((i + 1) % 2 == 0) {
                System.out.println();
            }
        }
    }

    public void displayAvailableBeds() {

        System.out.println("\n========== AVAILABLE BEDS ==========");

        boolean found = false;

        for (Bed bed : beds) {

            if (!bed.isOccupied()) {
                System.out.print(bed.getBedNumber() + " ");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No beds are available.");
        } else {
            System.out.println();
        }
    }

    public void displayOccupiedBeds() {

        System.out.println("\n========== OCCUPIED BEDS ==========");

        boolean found = false;

        for (Bed bed : beds) {

            if (bed.isOccupied()) {
                System.out.println(
                        bed.getBedNumber()
                        + " - Patient ID: "
                        + bed.getPatientId()
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No beds are occupied.");
        }
    }

    public int getTotalPatients() {
        return patients.size();
    }

    public int getTotalOccupiedBeds() {

        int count = 0;

        for (Bed bed : beds) {

            if (bed.isOccupied()) {
                count++;
            }
        }

        return count;
    }

    public int getTotalAvailableBeds() {

        return 20 - getTotalOccupiedBeds();
    }

    public double getOccupancyPercentage() {

        return (getTotalOccupiedBeds() / 20.0) * 100;
    }

    public void displayWardReport() {

        System.out.println("\n========================================");
        System.out.println("          MEDICARE WARD REPORT");
        System.out.println("========================================");

        System.out.println(
                "Total Registered Patients: "
                + getTotalPatients()
        );

        System.out.println(
                "Total Occupied Beds: "
                + getTotalOccupiedBeds()
        );

        System.out.println(
                "Total Available Beds: "
                + getTotalAvailableBeds()
        );

        System.out.printf(
                "Ward Occupancy: %.2f%%%n",
                getOccupancyPercentage()
        );

        System.out.println("========================================");
    }

    public void sortBySurname() {

        patients.sort(
                Comparator.comparing(
                        Patient::getLastName,
                        String.CASE_INSENSITIVE_ORDER
                )
        );
    }

    public void sortByPatientId() {

        patients.sort(
                Comparator.comparing(
                        Patient::getPatientId,
                        String.CASE_INSENSITIVE_ORDER
                )
        );
    }
}
