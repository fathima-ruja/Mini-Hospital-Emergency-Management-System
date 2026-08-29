package service;

import datastructures.BST;
import model.Patient;

/**
 * Service managing Patient records backed by a Binary Search Tree (BST).
 */
public class PatientService {
    private BST bst;

    public PatientService() {
        this.bst = new BST();
    }

    /**
     * Adds a new patient to the BST.
     */
    public boolean addPatient(Patient patient) {
        return bst.insert(patient);
    }

    /**
     * Searches for a patient by ID.
     */
    public Patient searchPatient(int id) {
        return bst.search(id);
    }

    /**
     * Deletes a patient from the BST.
     */
    public boolean deletePatient(int id) {
        return bst.delete(id);
    }

    /**
     * Displays all patients ordered by patient ID ascending.
     */
    public void displayAllPatients() {
        System.out.println("\n--- All Patient Records (Sorted by ID) ---");
        bst.inOrderTraversal();
    }

    public BST getBst() {
        return bst;
    }
}
