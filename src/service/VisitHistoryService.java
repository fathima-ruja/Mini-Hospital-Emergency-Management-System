package service;

import model.Patient;
import model.Visit;

/**
 * Service managing visit history operations for individual patients.
 */
public class VisitHistoryService {

    /**
     * Searches for a patient first, then adds a visit record to that patient's linked list.
     */
    public boolean addVisitToPatient(PatientService patientService, int patientId, Visit visit) {
        Patient patient = patientService.searchPatient(patientId);
        if (patient == null) {
            System.out.println("Patient not found.");
            return false;
        }

        patient.addVisit(visit);
        System.out.println("Visit record " + visit.getVisitId() + " successfully added to Patient ID " + patientId + " (" + patient.getName() + ").");
        return true;
    }

    /**
     * Searches for a patient first, then removes a visit record matching visitId.
     */
    public boolean removeVisitFromPatient(PatientService patientService, int patientId, String visitId) {
        Patient patient = patientService.searchPatient(patientId);
        if (patient == null) {
            System.out.println("Patient not found.");
            return false;
        }

        boolean removed = patient.removeVisit(visitId);
        if (removed) {
            System.out.println("Visit record " + visitId + " successfully removed from Patient ID " + patientId + ".");
        } else {
            System.out.println("Visit record " + visitId + " not found for Patient ID " + patientId + ".");
        }
        return removed;
    }

    /**
     * Searches for a patient first, then searches for a visit matching visitId.
     */
    public Visit searchVisitInPatient(PatientService patientService, int patientId, String visitId) {
        Patient patient = patientService.searchPatient(patientId);
        if (patient == null) {
            System.out.println("Patient not found.");
            return null;
        }

        Visit visit = patient.searchVisit(visitId);
        if (visit != null) {
            System.out.println("Visit Found: " + visit);
        } else {
            System.out.println("Visit record " + visitId + " not found for Patient ID " + patientId + ".");
        }
        return visit;
    }

    /**
     * Searches for a patient first, then displays all visits in that patient's linked list.
     */
    public void displayVisitsOfPatient(PatientService patientService, int patientId) {
        Patient patient = patientService.searchPatient(patientId);
        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }

        patient.displayVisitHistory();
    }
}
