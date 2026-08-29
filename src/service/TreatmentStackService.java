package service;

import datastructures.Stack;
import model.Patient;

/**
 * Service managing completed treatment records using a LIFO Stack.
 */
public class TreatmentStackService {
    private Stack stack;

    public TreatmentStackService() {
        this.stack = new Stack();
    }

    /**
     * Pushes a patient with completed treatment onto the stack.
     */
    public void completeTreatment(Patient patient) {
        if (patient == null) {
            System.out.println("Cannot push a null patient onto treatment stack.");
            return;
        }
        stack.push(patient);
        System.out.println("Treatment marked as completed for Patient " + patient.getName() + " (ID: " + patient.getPatientId() + ") and pushed onto history stack.");
    }

    /**
     * Pops (undoes) the most recent completed treatment record.
     * @return The popped Patient record, or null if empty.
     */
    public Patient undoLastTreatment() {
        if (stack.isEmpty()) {
            System.out.println("Treatment history stack is empty. Nothing to undo.");
            return null;
        }

        Patient patient = stack.pop();
        System.out.println("Undone last completed treatment for Patient: " + patient.getName() + " (ID: " + patient.getPatientId() + ")");
        return patient;
    }

    /**
     * Displays all completed treatment records in LIFO order (most recent first).
     */
    public void showTreatmentHistory() {
        System.out.println("\n--- Completed Treatment History (Most Recent First) ---");
        stack.displayAll();
    }

    public Stack getStack() {
        return stack;
    }
}
