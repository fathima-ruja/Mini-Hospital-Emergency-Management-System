package datastructures;

import model.Patient;

/**
 * Custom Binary Search Tree data structure keyed by patientId (int).
 */
public class BST {

    public static class BSTNode {
        public Patient patient;
        public BSTNode left;
        public BSTNode right;

        public BSTNode(Patient patient) {
            this.patient = patient;
            this.left = null;
            this.right = null;
        }
    }

    private BSTNode root;

    public BST() {
        this.root = null;
    }

    /**
     * Inserts a patient into the BST based on patientId.
     * @return true if inserted, false if a patient with the same ID already exists.
     */
    public boolean insert(Patient patient) {
        if (patient == null) return false;
        if (root == null) {
            root = new BSTNode(patient);
            return true;
        }
        return insertRec(root, patient);
    }

    private boolean insertRec(BSTNode current, Patient patient) {
        if (patient.getPatientId() == current.patient.getPatientId()) {
            return false; // Duplicate patientId not allowed
        }

        if (patient.getPatientId() < current.patient.getPatientId()) {
            if (current.left == null) {
                current.left = new BSTNode(patient);
                return true;
            }
            return insertRec(current.left, patient);
        } else {
            if (current.right == null) {
                current.right = new BSTNode(patient);
                return true;
            }
            return insertRec(current.right, patient);
        }
    }

    /**
     * Searches for a patient by patientId.
     * @return Patient if found, null otherwise.
     */
    public Patient search(int id) {
        return searchRec(root, id);
    }

    private Patient searchRec(BSTNode current, int id) {
        if (current == null) {
            return null;
        }
        if (id == current.patient.getPatientId()) {
            return current.patient;
        }
        if (id < current.patient.getPatientId()) {
            return searchRec(current.left, id);
        } else {
            return searchRec(current.right, id);
        }
    }

    /**
     * Deletes a patient with the specified patientId from the BST.
     * @return true if patient was found and deleted, false otherwise.
     */
    public boolean delete(int id) {
        if (search(id) == null) {
            return false;
        }
        root = deleteRec(root, id);
        return true;
    }

    private BSTNode deleteRec(BSTNode current, int id) {
        if (current == null) {
            return null;
        }

        if (id < current.patient.getPatientId()) {
            current.left = deleteRec(current.left, id);
        } else if (id > current.patient.getPatientId()) {
            current.right = deleteRec(current.right, id);
        } else {
            // Node to delete found

            // Case 1: Node with only one child or no child
            if (current.left == null) {
                return current.right;
            } else if (current.right == null) {
                return current.left;
            }

            // Case 2: Node with two children
            // Find the inorder successor (smallest in the right subtree)
            BSTNode minNode = findMin(current.right);
            current.patient = minNode.patient;
            current.right = deleteRec(current.right, minNode.patient.getPatientId());
        }
        return current;
    }

    private BSTNode findMin(BSTNode node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    /**
     * Performs an In-Order Traversal printing all patients in ascending ID order.
     */
    public void inOrderTraversal() {
        if (isEmpty()) {
            System.out.println("No patient records found in the database.");
            return;
        }
        inOrderRec(root);
    }

    private void inOrderRec(BSTNode current) {
        if (current != null) {
            inOrderRec(current.left);
            System.out.println("  - " + current.patient);
            inOrderRec(current.right);
        }
    }

    public boolean isEmpty() {
        return root == null;
    }

    /**
     * Converts the BST in-order traversal into a SinglyLinkedList of patients.
     */
    public SinglyLinkedList<Patient> toSinglyLinkedList() {
        SinglyLinkedList<Patient> list = new SinglyLinkedList<>();
        toSinglyLinkedListRec(root, list);
        return list;
    }

    private void toSinglyLinkedListRec(BSTNode current, SinglyLinkedList<Patient> list) {
        if (current != null) {
            toSinglyLinkedListRec(current.left, list);
            list.add(current.patient);
            toSinglyLinkedListRec(current.right, list);
        }
    }
}

