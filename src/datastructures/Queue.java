package datastructures;

import model.Patient;

/**
 * Custom FIFO Queue implementation built from scratch for emergency patient waiting list.
 */
public class Queue {

    public static class QueueNode {
        public Patient patient;
        public QueueNode next;

        public QueueNode(Patient patient) {
            this.patient = patient;
            this.next = null;
        }
    }

    private QueueNode head; // Front of queue
    private QueueNode tail; // Rear of queue
    private int size;

    public Queue() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    /**
     * Enqueues a patient at the end of the waiting queue.
     */
    public void enqueue(Patient patient) {
        QueueNode newNode = new QueueNode(patient);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    /**
     * Dequeues the front patient from the queue.
     * @return Patient at front of queue, or null if empty.
     */
    public Patient dequeue() {
        if (isEmpty()) {
            return null;
        }
        Patient patient = head.patient;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;
        return patient;
    }

    /**
     * Views the front patient without removing.
     */
    public Patient peek() {
        if (isEmpty()) {
            return null;
        }
        return head.patient;
    }

    /**
     * Displays all patients in the queue from front to rear.
     */
    public void displayAll() {
        if (isEmpty()) {
            System.out.println("Waiting queue is empty.");
            return;
        }

        QueueNode temp = head;
        int position = 1;
        while (temp != null) {
            System.out.println("  Position " + position + ": " + temp.patient);
            temp = temp.next;
            position++;
        }
    }

    public boolean isEmpty() {
        return head == null;
    }

    public int getSize() {
        return size;
    }

    /**
     * Converts queue contents into a SinglyLinkedList from front to rear.
     */
    public SinglyLinkedList<Patient> toSinglyLinkedList() {
        SinglyLinkedList<Patient> list = new SinglyLinkedList<>();
        QueueNode temp = head;
        while (temp != null) {
            list.add(temp.patient);
            temp = temp.next;
        }
        return list;
    }
}

