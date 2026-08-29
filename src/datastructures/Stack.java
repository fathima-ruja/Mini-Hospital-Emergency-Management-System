package datastructures;

import model.Patient;

/**
 * Custom LIFO Stack implementation built from scratch for tracking treatment history.
 */
public class Stack {

    public static class StackNode {
        public Patient patient;
        public StackNode next;

        public StackNode(Patient patient) {
            this.patient = patient;
            this.next = null;
        }
    }

    private StackNode top;
    private int size;

    public Stack() {
        this.top = null;
        this.size = 0;
    }

    /**
     * Pushes a patient (completed treatment record) onto the stack.
     */
    public void push(Patient patient) {
        StackNode newNode = new StackNode(patient);
        newNode.next = top;
        top = newNode;
        size++;
    }

    /**
     * Pops the most recent patient from the stack.
     * @return Patient on top of stack, or null if empty.
     */
    public Patient pop() {
        if (isEmpty()) {
            return null;
        }
        Patient patient = top.patient;
        top = top.next;
        size--;
        return patient;
    }

    /**
     * Views the top patient without removing.
     */
    public Patient peek() {
        if (isEmpty()) {
            return null;
        }
        return top.patient;
    }

    /**
     * Displays all patients in the treatment stack from most recent to oldest.
     */
    public void displayAll() {
        if (isEmpty()) {
            System.out.println("Treatment history stack is empty.");
            return;
        }

        StackNode temp = top;
        int step = 1;
        while (temp != null) {
            System.out.println("  " + step + ". " + temp.patient);
            temp = temp.next;
            step++;
        }
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int getSize() {
        return size;
    }

    /**
     * Converts stack contents into a SinglyLinkedList from top (most recent) to bottom.
     */
    public SinglyLinkedList<Patient> toSinglyLinkedList() {
        SinglyLinkedList<Patient> list = new SinglyLinkedList<>();
        StackNode temp = top;
        while (temp != null) {
            list.add(temp.patient);
            temp = temp.next;
        }
        return list;
    }
}

