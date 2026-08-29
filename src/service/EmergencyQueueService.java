package service;

import datastructures.Queue;
import model.Patient;

/**
 * Service managing the emergency waiting queue (FIFO).
 */
public class EmergencyQueueService {
    private Queue queue;

    public EmergencyQueueService() {
        this.queue = new Queue();
    }

    /**
     * Enqueues a patient into the emergency waiting queue.
     */
    public void addToWaitingQueue(Patient patient) {
        if (patient == null) {
            System.out.println("Cannot queue a null patient record.");
            return;
        }
        queue.enqueue(patient);
        System.out.println("Patient " + patient.getName() + " (ID: " + patient.getPatientId() + ") added to emergency waiting queue.");
    }

    /**
     * Dequeues and assigns the next waiting patient for treatment.
     * @return The dequeued Patient, or null if queue is empty.
     */
    public Patient processNextPatient() {
        if (queue.isEmpty()) {
            System.out.println("Waiting queue is empty. No patients to process.");
            return null;
        }

        Patient patient = queue.dequeue();
        System.out.println("\n[EMERGENCY ROOM] Processing Patient: " + patient.getName() +
                           " (ID: " + patient.getPatientId() +
                           ", Condition: " + patient.getMedicalCondition() + ")");
        return patient;
    }

    /**
     * Displays all patients currently waiting in the queue.
     */
    public void showWaitingList() {
        System.out.println("\n--- Emergency Waiting Queue ---");
        queue.displayAll();
    }

    public Queue getQueue() {
        return queue;
    }
}
