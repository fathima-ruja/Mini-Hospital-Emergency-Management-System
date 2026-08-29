package model;

import datastructures.SinglyLinkedList;

/**
 * Represents a Patient entity with personal information and a linked visit history.
 */
public class Patient {
    private int patientId;
    private String name;
    private int age;
    private String contactNumber;
    private String medicalCondition;
    private SinglyLinkedList<Visit> visitHistory;

    public Patient(int patientId, String name, int age, String contactNumber, String medicalCondition) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.contactNumber = contactNumber;
        this.medicalCondition = medicalCondition;
        this.visitHistory = new SinglyLinkedList<>();
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getMedicalCondition() {
        return medicalCondition;
    }

    public void setMedicalCondition(String medicalCondition) {
        this.medicalCondition = medicalCondition;
    }

    public SinglyLinkedList<Visit> getVisitHistory() {
        return visitHistory;
    }

    /**
     * Adds a visit to the patient's visit history list.
     */
    public void addVisit(Visit visit) {
        visitHistory.add(visit);
    }

    /**
     * Removes a visit matching the given visitId.
     * @return true if found and removed, false otherwise.
     */
    public boolean removeVisit(String visitId) {
        Visit dummy = new Visit(visitId, "", "", "", "");
        return visitHistory.remove(dummy);
    }

    /**
     * Searches for a visit by visitId.
     * @return the Visit object if found, null otherwise.
     */
    public Visit searchVisit(String visitId) {
        Visit dummy = new Visit(visitId, "", "", "", "");
        return visitHistory.search(dummy);
    }

    /**
     * Displays all visits in this patient's history.
     */
    public void displayVisitHistory() {
        if (visitHistory.isEmpty()) {
            System.out.println("No visit history records for Patient ID " + patientId + " (" + name + ").");
        } else {
            System.out.println("--- Visit History for Patient ID: " + patientId + " (" + name + ") ---");
            visitHistory.displayAll();
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Patient patient = (Patient) obj;
        return patientId == patient.patientId;
    }

    @Override
    public String toString() {
        return "ID: " + patientId +
               " | Name: " + name +
               " | Age: " + age +
               " | Contact: " + contactNumber +
               " | Condition: " + medicalCondition;
    }
}
