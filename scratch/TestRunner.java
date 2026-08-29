import model.*;
import service.*;

public class TestRunner {
    public static void main(String[] args) {
        System.out.println("=== STARTING AUTOMATED TEST SUITE ===");

        PatientService patientService = new PatientService();
        EmergencyQueueService queueService = new EmergencyQueueService();
        TreatmentStackService stackService = new TreatmentStackService();
        VisitHistoryService visitService = new VisitHistoryService();

        // 1. Test Patient BST
        System.out.println("\n--- Testing Patient BST ---");
        Patient p1 = new Patient(105, "Alice Smith", 34, "555-0101", "Acute Appendicitis");
        Patient p2 = new Patient(101, "Bob Jones", 45, "555-0102", "Chest Pain");
        Patient p3 = new Patient(108, "Charlie Brown", 22, "555-0103", "Fractured Arm");
        Patient p4 = new Patient(103, "Diana Prince", 29, "555-0104", "High Fever");

        patientService.addPatient(p1);
        patientService.addPatient(p2);
        patientService.addPatient(p3);
        patientService.addPatient(p4);

        System.out.println("Displaying All Patients (Should be sorted 101, 103, 105, 108):");
        patientService.displayAllPatients();

        System.out.println("\nSearching for Patient ID 103:");
        Patient found = patientService.searchPatient(103);
        System.out.println("Found: " + found);

        System.out.println("\nDeleting Patient ID 105:");
        patientService.deletePatient(105);
        patientService.displayAllPatients();

        // 2. Test Emergency Queue
        System.out.println("\n--- Testing Emergency Queue (FIFO) ---");
        queueService.addToWaitingQueue(p2); // 101
        queueService.addToWaitingQueue(p4); // 103
        queueService.addToWaitingQueue(p3); // 108
        queueService.showWaitingList();

        System.out.println("\nProcessing Next Patient:");
        Patient dequeued1 = queueService.processNextPatient();
        System.out.println("Dequeued: " + dequeued1.getName());

        System.out.println("\nWaiting List after processing:");
        queueService.showWaitingList();

        // 3. Test Treatment Stack
        System.out.println("\n--- Testing Treatment Stack (LIFO) ---");
        stackService.completeTreatment(dequeued1);
        stackService.completeTreatment(p4);
        stackService.showTreatmentHistory();

        System.out.println("\nUndoing last treatment:");
        stackService.undoLastTreatment();
        stackService.showTreatmentHistory();

        // 4. Test Visit History (SinglyLinkedList)
        System.out.println("\n--- Testing Visit History (SinglyLinkedList) ---");
        Visit v1 = new Visit("V001", "2026-08-20", "Dr. House", "Severe Flu", "Rest and Hydration");
        Visit v2 = new Visit("V002", "2026-08-25", "Dr. Strange", "Migraine", "Painkillers");

        visitService.addVisitToPatient(patientService, 101, v1);
        visitService.addVisitToPatient(patientService, 101, v2);

        System.out.println("\nDisplaying visits for Patient 101:");
        visitService.displayVisitsOfPatient(patientService, 101);

        System.out.println("\nSearching for Visit V001 in Patient 101:");
        visitService.searchVisitInPatient(patientService, 101, "V001");

        System.out.println("\nRemoving Visit V001 from Patient 101:");
        visitService.removeVisitFromPatient(patientService, 101, "V001");
        visitService.displayVisitsOfPatient(patientService, 101);

        System.out.println("\n=== ALL AUTOMATED TESTS COMPLETED SUCCESSFULLY ===");
    }
}
