package datastructures;

/**
 * Generic Singly Linked List implementation built from scratch.
 *
 * @param <T> Type of element stored in the list.
 */
public class SinglyLinkedList<T> {

    public static class Node<T> {
        public T data;
        public Node<T> next;

        public Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node<T> head;
    private int size;

    public SinglyLinkedList() {
        this.head = null;
        this.size = 0;
    }

    /**
     * Appends a new node with the specified data to the end of the list.
     */
    public void add(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
        } else {
            Node<T> temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
        size++;
    }

    /**
     * Removes the first occurrence of the specified data from the list.
     * @return true if an element was removed, false otherwise.
     */
    public boolean remove(T data) {
        if (head == null) {
            return false;
        }

        if (head.data.equals(data)) {
            head = head.next;
            size--;
            return true;
        }

        Node<T> current = head;
        while (current.next != null && !current.next.data.equals(data)) {
            current = current.next;
        }

        if (current.next != null) {
            current.next = current.next.next;
            size--;
            return true;
        }

        return false;
    }

    /**
     * Searches for data in the list using equals().
     * @return the matching element if found, null otherwise.
     */
    public T search(T data) {
        Node<T> current = head;
        while (current != null) {
            if (current.data.equals(data)) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    /**
     * Checks if the list contains the specified element.
     */
    public boolean contains(T data) {
        return search(data) != null;
    }

    /**
     * Displays all elements in the list.
     */
    public void displayAll() {
        if (isEmpty()) {
            System.out.println("No records found.");
            return;
        }

        Node<T> current = head;
        int index = 1;
        while (current != null) {
            System.out.println("  " + index + ". " + current.data);
            current = current.next;
            index++;
        }
    }

    public boolean isEmpty() {
        return head == null;
    }

    public int getSize() {
        return size;
    }

    public Node<T> getHead() {
        return head;
    }
}
