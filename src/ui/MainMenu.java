package ui;

import java.util.Scanner;
import model.Patient;
import model.Visit;
import service.EmergencyQueueService;
import service.PatientService;
import service.TreatmentStackService;
import service.VisitHistoryService;

/**
 * Main Menu and User Interface for the Mini Hospital Emergency Management System.
 */
public class MainMenu {

    private final PatientService patientService;
    private final EmergencyQueueService queueService;
    private final TreatmentStackService stackService;
    private final VisitHistoryService visitService;
    private final Scanner scanner;

    public MainMenu() {
        this.patientService = new PatientService();
        this.queueService = new EmergencyQueueService();
        this.stackService = new TreatmentStackService();
        this.visitService = new VisitHistoryService();
        this.scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        MainMenu app = new MainMenu();
        app.run();
    }

    public void run() {
        System.out.println("==================================================================");
        System.out.println("   WELCOME TO THE MINI HOSPITAL EMERGENCY MANAGEMENT SYSTEM");
        System.out.println("==================================================================");

        boolean exit = false;
        while (!exit) {
            printMenu();
            int choice = readInt("Enter your choice (0-14): ");
            switch (choice) {
                case 1:
                    handleAddPatient();
                    break;
                case 2:
                    handleSearchPatient();
                    break;
                case 3:
                    handleDeletePatient();
                    break;
                case 4:
                    patientService.displayAllPatients();
                    break;
                case 5:
                    handleAddToQueue();
                    break;
                case 6:
                    queueService.processNextPatient();
                    break;
                case 7:
                    queueService.showWaitingList();
                    break;
                case 8:
                    handleCompleteTreatment();
                    break;
                case 9:
                    stackService.undoLastTreatment();
                    break;
                case 10:
                    stackService.showTreatmentHistory();
                    break;
                case 11:
                    handleAddVisit();
                    break;
                case 12:
                    handleRemoveVisit();
                    break;
                case 13:
                    handleSearchVisit();
                    break;
                case 14:
                    handleDisplayVisits();
                    break;
                case 0:
                    exit = true;
                    System.out.println("\nThank you for using Mini Hospital Emergency Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option! Please enter a number between 0 and 14.");
            }
            System.out.println();
        }
        scanner.close();
    }

    private void printMenu() {
        System.out.println("\n==================================================================");
        System.out.println("                        MAIN CONSOLE MENU                         ");
        System.out.println("==================================================================");
        System.out.println("--- Patient Records Management (BST) ---");
        System.out.println("  1. Add New Patient");
        System.out.println("  2. Search Patient by ID");
        System.out.println("  3. Delete Patient by ID");
        System.out.println("  4. Display All Patients (Ascending ID Order)");
        System.out.println("\n--- Emergency Queue Management (Queue) ---");
        System.out.println("  5. Add Patient to Emergency Waiting Queue");
        System.out.println("  6. Process Next Patient in Queue");
        System.out.println("  7. Show Emergency Waiting List");
        System.out.println("\n--- Treatment History Management (Stack) ---");
        System.out.println("  8. Complete Treatment (Push to History Stack)");
        System.out.println("  9. Undo Last Treatment (Pop from History Stack)");
        System.out.println(" 10. Show Completed Treatment History");
        System.out.println("\n--- Patient Visit History Management (SinglyLinkedList) ---");
        System.out.println(" 11. Add Visit Record to Patient");
        System.out.println(" 12. Remove Visit Record from Patient");
        System.out.println(" 13. Search Visit Record in Patient");
        System.out.println(" 14. Display Visit History of Patient");
        System.out.println("\n  0. Exit System");
        System.out.println("==================================================================");
    }

    // --- Patient Handlers ---

    private void handleAddPatient() {
        System.out.println("\n--- Add New Patient ---");
        int id = readInt("Enter Patient ID (integer): ");
        if (patientService.searchPatient(id) != null) {
            System.out.println("Patient with ID " + id + " already exists in the system.");
            return;
        }

        String name = readNonEmptyString("Enter Patient Name: ");
        int age = readInt("Enter Patient Age: ");
        String contact = readNonEmptyString("Enter Contact Number: ");
        String condition = readNonEmptyString("Enter Medical Condition: ");

        Patient patient = new Patient(id, name, age, contact, condition);
        if (patientService.addPatient(patient)) {
            System.out.println("Patient " + name + " (ID: " + id + ") successfully added to BST.");
        } else {
            System.out.println("Failed to add patient.");
        }
    }

    private void handleSearchPatient() {
        System.out.println("\n--- Search Patient by ID ---");
        int id = readInt("Enter Patient ID to search: ");
        Patient patient = patientService.searchPatient(id);
        if (patient != null) {
            System.out.println("Patient Found:");
            System.out.println("  " + patient);
        } else {
            System.out.println("Patient not found.");
        }
    }

    private void handleDeletePatient() {
        System.out.println("\n--- Delete Patient by ID ---");
        int id = readInt("Enter Patient ID to delete: ");
        boolean deleted = patientService.deletePatient(id);
        if (deleted) {
            System.out.println("Patient ID " + id + " deleted successfully from BST.");
        } else {
            System.out.println("Patient not found.");
        }
    }

    // --- Emergency Queue Handlers ---

    private void handleAddToQueue() {
        System.out.println("\n--- Add Patient to Emergency Waiting Queue ---");
        int id = readInt("Enter Patient ID to queue: ");
        Patient patient = patientService.searchPatient(id);
        if (patient == null) {
            System.out.println("Patient not found.");
            System.out.println("Tip: Please add the patient to the system first using Option 1.");
            return;
        }
        queueService.addToWaitingQueue(patient);
    }

    // --- Treatment Stack Handlers ---

    private void handleCompleteTreatment() {
        System.out.println("\n--- Complete Patient Treatment ---");
        int id = readInt("Enter Patient ID whose treatment is completed: ");
        Patient patient = patientService.searchPatient(id);
        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }
        stackService.completeTreatment(patient);
    }

    // --- Visit History Handlers ---

    private void handleAddVisit() {
        System.out.println("\n--- Add Visit Record to Patient ---");
        int patientId = readInt("Enter Patient ID: ");
        Patient patient = patientService.searchPatient(patientId);
        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }

        String visitId = readNonEmptyString("Enter Visit ID (e.g. V101): ");
        String date = readNonEmptyString("Enter Visit Date (e.g. 2026-08-28): ");
        String doctor = readNonEmptyString("Enter Doctor Name: ");
        String diagnosis = readNonEmptyString("Enter Diagnosis: ");
        String treatment = readNonEmptyString("Enter Treatment Prescribed: ");

        Visit visit = new Visit(visitId, date, doctor, diagnosis, treatment);
        visitService.addVisitToPatient(patientService, patientId, visit);
    }

    private void handleRemoveVisit() {
        System.out.println("\n--- Remove Visit Record from Patient ---");
        int patientId = readInt("Enter Patient ID: ");
        String visitId = readNonEmptyString("Enter Visit ID to remove: ");
        visitService.removeVisitFromPatient(patientService, patientId, visitId);
    }

    private void handleSearchVisit() {
        System.out.println("\n--- Search Visit Record in Patient ---");
        int patientId = readInt("Enter Patient ID: ");
        String visitId = readNonEmptyString("Enter Visit ID to search: ");
        visitService.searchVisitInPatient(patientService, patientId, visitId);
    }

    private void handleDisplayVisits() {
        System.out.println("\n--- Display Patient Visit History ---");
        int patientId = readInt("Enter Patient ID: ");
        visitService.displayVisitsOfPatient(patientService, patientId);
    }

    // --- Helper Input Methods ---

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("InputMismatchException: Please enter a valid integer number.");
            }
        }
    }

    private String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Input cannot be empty. Please try again.");
        }
    }
}
