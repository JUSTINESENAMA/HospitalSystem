/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package PatientCategory;

import com.mycompany.hostpitaladmissionsystem.PatientCategory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class HospitalManagerTest {

    @Test
    public void testRegisterPatient() {

        HospitalManager manager = new HospitalManager();

        Patient patient = new Patient(
                "P001",
                "John",
                "Smith",
                30,
                "Male",
                "Flu",
                PatientCategory.OUTPATIENT
        );

        assertTrue(manager.registerPatient(patient));
        assertNotNull(manager.searchPatient("P001"));
    }

    // =========================
    // SEARCH PATIENT
    // =========================

    @Test
    public void testSearchPatient() {

        HospitalManager manager = new HospitalManager();

        Patient patient = new Patient(
                "P002",
                "Mary",
                "Jones",
                25,
                "Female",
                "Fever",
                PatientCategory.EMERGENCY
        );

        manager.registerPatient(patient);

        Patient result = manager.searchPatient("P002");

        assertNotNull(result);
        assertEquals("Mary", result.getFirstName());
    }

    // =========================
    // UPDATE PATIENT
    // =========================

    @Test
    public void testUpdatePatient() {

        HospitalManager manager = new HospitalManager();

        Patient patient = new Patient(
                "P003",
                "Peter",
                "Brown",
                40,
                "Male",
                "Back pain",
                PatientCategory.OUTPATIENT
        );

        manager.registerPatient(patient);

        boolean result = manager.updatePatient(
                "P003",
                "Peter",
                "Williams",
                41,
                "Male",
                "Updated condition"
        );

        assertTrue(result);

        Patient updated = manager.searchPatient("P003");

        assertEquals("Williams", updated.getLastName());
        assertEquals(41, updated.getAge());
    }

    // =========================
    // DELETE PATIENT
    // =========================

    @Test
    public void testDeletePatient() {

        HospitalManager manager = new HospitalManager();

        Patient patient = new Patient(
                "P004",
                "David",
                "Taylor",
                35,
                "Male",
                "Headache",
                PatientCategory.OUTPATIENT
        );

        manager.registerPatient(patient);

        assertTrue(manager.deletePatient("P004"));
        assertNull(manager.searchPatient("P004"));
    }

    // =========================
    // ALLOCATE BED
    // =========================

    @Test
    public void testAllocateBed() {

        HospitalManager manager = new HospitalManager();

        Inpatient patient = new Inpatient(
                "P005",
                "James",
                "Miller",
                50,
                "Male",
                "Broken leg",
                1
        );

        manager.registerPatient(patient);

        assertTrue(manager.allocateBed("P005", "B01"));

        assertEquals(
                "B01",
                patient.getBedNumber()
        );
    }

    // =========================
    // RELEASE BED
    // =========================

    @Test
    public void testReleaseBed() {

        HospitalManager manager = new HospitalManager();

        Inpatient patient = new Inpatient(
                "P006",
                "Sarah",
                "Wilson",
                45,
                "Female",
                "Pneumonia",
                1
        );

        manager.registerPatient(patient);

        manager.allocateBed("P006", "B02");

        assertTrue(manager.releaseBed("B02"));

        assertEquals(
                "Not Allocated",
                patient.getBedNumber()
        );
    }

    // =========================
    // DUPLICATE PATIENT ID
    // =========================

    @Test
    public void testPreventDuplicatePatientIds() {

        HospitalManager manager = new HospitalManager();

        Patient patient1 = new Patient(
                "P007",
                "John",
                "Smith",
                30,
                "Male",
                "Flu",
                PatientCategory.OUTPATIENT
        );

        Patient patient2 = new Patient(
                "P007",
                "Mike",
                "Brown",
                35,
                "Male",
                "Fever",
                PatientCategory.EMERGENCY
        );

        assertTrue(manager.registerPatient(patient1));

        assertFalse(manager.registerPatient(patient2));
    }

    // =========================
    // OCCUPIED BED
    // =========================

    @Test
    public void testPreventAllocatingOccupiedBed() {

        HospitalManager manager = new HospitalManager();

        Inpatient patient1 = new Inpatient(
                "P008",
                "John",
                "Smith",
                30,
                "Male",
                "Flu",
                1
        );

        Inpatient patient2 = new Inpatient(
                "P009",
                "Mary",
                "Jones",
                40,
                "Female",
                "Fever",
                1
        );

        manager.registerPatient(patient1);
        manager.registerPatient(patient2);

        assertTrue(
                manager.allocateBed("P008", "B03")
        );

        assertFalse(
                manager.allocateBed("P009", "B03")
        );
    }

    // =========================
    // ALL BEDS OCCUPIED
    // =========================

    @Test
    public void testPreventAllocationWhenAllBedsOccupied() {

        HospitalManager manager = new HospitalManager();

        // Fill all 20 beds
        for (int i = 1; i <= 20; i++) {

            String bedNumber;

            if (i < 10) {
                bedNumber = "B0" + i;
            } else {
                bedNumber = "B" + i;
            }

            Inpatient patient = new Inpatient(
                    "P" + i,
                    "Patient",
                    "Test" + i,
                    30,
                    "Male",
                    "Condition",
                    1
            );

            manager.registerPatient(patient);

            assertTrue(
                    manager.allocateBed(
                            patient.getPatientId(),
                            bedNumber
                    )
            );
        }

        // 21st patient
        Inpatient extraPatient = new Inpatient(
                "P021",
                "Extra",
                "Patient",
                30,
                "Male",
                "Condition",
                1
        );

        manager.registerPatient(extraPatient);

        assertFalse(
                manager.areBedsAvailable()
        );

        assertFalse(
                manager.allocateBed(
                        "P021",
                        "B01"
                )
        );
    }

    // =========================
    // SORT BY SURNAME
    // =========================

    @Test
    public void testSortPatientsBySurname() {

        HospitalManager manager = new HospitalManager();

        Patient patient1 = new Patient(
                "P010",
                "John",
                "Zulu",
                30,
                "Male",
                "Flu",
                PatientCategory.OUTPATIENT
        );

        Patient patient2 = new Patient(
                "P011",
                "Peter",
                "Adams",
                25,
                "Male",
                "Fever",
                PatientCategory.OUTPATIENT
        );

        manager.registerPatient(patient1);
        manager.registerPatient(patient2);

        manager.sortBySurname();

        assertEquals(
                "Adams",
                manager.searchPatient("P011").getLastName()
        );
    }

    @Test
    public void testSortPatientsByPatientId() {

        HospitalManager manager = new HospitalManager();

        Patient patient1 = new Patient(
                "P020",
                "John",
                "Smith",
                30,
                "Male",
                "Flu",
                PatientCategory.OUTPATIENT
        );

        Patient patient2 = new Patient(
                "P012",
                "Peter",
                "Jones",
                25,
                "Male",
                "Fever",
                PatientCategory.OUTPATIENT
        );

        manager.registerPatient(patient1);
        manager.registerPatient(patient2);

        manager.sortByPatientId();

        assertEquals(
                "P012",
                manager.searchPatient("P012").getPatientId()
        );
    }
}