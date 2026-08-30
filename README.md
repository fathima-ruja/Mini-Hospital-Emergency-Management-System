# Mini Hospital Emergency Management System

> **Course**: Data Structures & Algorithms (Individual Assignment)  
> **Institution**: SLTC Research University  
> **Student Name**: Fathima-ruja  
> **Student ID**: 23da2-0734  
> **Email**: 23da2-0734@sltc.ac.lk  
> **Repository**: [https://github.com/fathima-ruja/Mini-Hospital-Emergency-Management-System](https://github.com/fathima-ruja/Mini-Hospital-Emergency-Management-System)

---

## 📌 Executive Summary

The **Mini Hospital Emergency Management System** is a complete, production-grade Java application designed to simulate emergency hospital operations—from patient registration and triage queue management to treatment recording and historical visit tracking.

A critical design requirement of this system is that **NO built-in Java Collections framework classes** (`java.util.ArrayList`, `LinkedList`, `Stack`, `Queue`, `HashMap`, `TreeMap`, etc.) were used for core data structures. All core structures (`BST`, `Queue`, `Stack`, `SinglyLinkedList`) are custom-built from scratch using pointer-based node classes.

The application features both an **interactive Swing Desktop GUI** (`ui.MainGUI`) and a **Console CLI Menu** (`ui.MainMenu`), backed by a clean 4-layer architecture.

---

## 🏛️ System Architecture & Package Structure

The system follows Object-Oriented Programming (OOP) principles and separates concerns into 4 distinct packages plus a test runner suite:

```
Mini-Hospital-Emergency-Management-System/
│
├── src/
│   ├── model/
│   │   ├── Patient.java              # Patient entity with embedded SinglyLinkedList<Visit>
│   │   └── Visit.java                # Individual hospital visit record entity
│   │
│   ├── datastructures/
│   │   ├── SinglyLinkedList.java     # Custom generic pointer-based Singly Linked List (<T>)
│   │   ├── BST.java                  # Custom Binary Search Tree keyed by patientId (int)
│   │   ├── Queue.java                # Custom FIFO linked Queue for emergency triage
│   │   └── Stack.java                # Custom LIFO linked Stack for treatment history
│   │
│   ├── service/
│   │   ├── PatientService.java       # High-level BST manager (Add, Search, Delete, In-Order)
│   │   ├── EmergencyQueueService.java# High-level Queue manager (Enqueue, Dequeue, Display)
│   │   ├── TreatmentStackService.java# High-level Stack manager (Push, Pop/Undo, Display)
│   │   └── VisitHistoryService.java  # Coordinator for patient-specific visit histories
│   │
│   └── ui/
│       ├── MainGUI.java              # Modern Swing Desktop GUI (Tabbed layout, forms, JTables)
│       └── MainMenu.java             # Interactive 14-option Console CLI Menu
│
├── scratch/
│   └── TestRunner.java               # Automated verification test suite for data structures
│
├── bin/                              # Compiled Java bytecode binary files (Git-ignored)
├── .gitignore                        # Git exclusion configuration
└── README.md                         # Complete A-to-Z project documentation
```

---

## 🔬 Data Structure Specifications & Complexity Analysis

### 1. Patient Records — Binary Search Tree (BST)
- **Key**: `patientId` (integer)
- **Implementation**: Custom `BSTNode` storing `Patient patient`, `BSTNode left`, and `BSTNode right`.
- **Operations**:
  - `insert(Patient)` — Recursively inserts a new patient while maintaining BST search property.
  - `search(int id)` — Binary search for patient record by ID.
  - `delete(int id)` — Deletes node handling 3 node structural cases:
    1. Leaf node (0 children).
    2. Node with 1 child.
    3. Node with 2 children (replaces with in-order successor, i.e., min node in right subtree).
  - `inOrderTraversal()` — Recursively visits `Left -> Node -> Right` to display all patients sorted in ascending Patient ID order.
- **Complexity**:
  - Search / Insert / Delete: $O(\log n)$ average, $O(n)$ worst-case (skewed).
  - In-Order Traversal: $O(n)$.

---

### 2. Emergency Patient Queue — Queue (FIFO)
- **Principle**: First-In, First-Out (FIFO)
- **Implementation**: Pointer-based linked queue with `head` (front) and `tail` (rear) pointers using custom `QueueNode`.
- **Operations**:
  - `enqueue(Patient)` — Adds arriving emergency patient to the tail of the waiting list.
  - `dequeue()` — Removes and returns the patient at the head of the queue for emergency treatment.
  - `displayAll()` — Renders queue from position 1 (head) to rear.
  - Empty queue guard returning clear user alerts when empty.
- **Complexity**:
  - Enqueue: $O(1)$ constant time.
  - Dequeue: $O(1)$ constant time.

---

### 3. Treatment History — Stack (LIFO)
- **Principle**: Last-In, First-Out (LIFO)
- **Implementation**: Pointer-based linked stack with `top` pointer using custom `StackNode`.
- **Operations**:
  - `push(Patient)` — Pushes a completed treatment record onto the top of the stack.
  - `pop()` — Pops (undoes) the most recent completed treatment record.
  - `displayAll()` — Renders stack from top (most recent) to bottom.
  - Empty stack guard preventing exceptions when popping from an empty stack.
- **Complexity**:
  - Push: $O(1)$ constant time.
  - Pop: $O(1)$ constant time.

---

### 4. Patient Visit History — Singly Linked List
- **Structure**: Generic pointer-based `SinglyLinkedList<T>` embedded directly within each `Patient` object storing `Visit` entities.
- **Operations**:
  - `add(Visit)` — Appends a new visit record to the end of the patient's linked list.
  - `remove(Visit)` — Searches and unlinks a visit record matching `visitId`.
  - `search(Visit)` — Searches for a visit by `visitId` using `.equals()`.
  - `displayAll()` — Iterates through the list nodes from head to tail to print visit history.
- **Complexity**:
  - Add: $O(n)$ append ($O(1)$ if tail pointer maintained).
  - Search / Remove: $O(n)$ linear scan.

---

## 💻 User Interfaces & Functionality

### 🎨 1. Graphical User Interface (Swing Desktop App — `ui.MainGUI`)
The Swing GUI provides a visual experience with 4 tabbed panels:

1. **📁 Patient Directory (BST)**:
   - Form to register new patients.
   - Search bar and live `JTable` rendering all patients sorted by Patient ID via BST in-order traversal.
   - Buttons: *Add Patient*, *Search ID*, *Delete Selected*, *Send to Emergency Queue*, *Mark Treatment Complete*.
2. **🚨 Emergency Queue (FIFO)**:
   - Live waiting count label.
   - Front-to-rear queue table.
   - *Process Next Patient (Dequeue)* button with confirmation dialog.
3. **🩺 Treatment History (Stack)**:
   - Stack depth counter label.
   - Top-to-bottom treatment stack table.
   - *Undo Last Treatment (Pop)* button.
4. **📋 Visit History (LinkedList)**:
   - Lookup patient by ID.
   - Form to log new visit (`Visit ID`, `Date`, `Doctor`, `Diagnosis`, `Treatment`).
   - Table displaying visit history linked list with item removal.

### 🖥️ 2. Interactive Console CLI (`ui.MainMenu`)
A 14-option menu with exception handling (`InputMismatchException`) for command-line users:
```
==================================================================
   WELCOME TO THE MINI HOSPITAL EMERGENCY MANAGEMENT SYSTEM
==================================================================
--- Patient Records Management (BST) ---
  1. Add New Patient
  2. Search Patient by ID
  3. Delete Patient by ID
  4. Display All Patients (Ascending ID Order)

--- Emergency Queue Management (Queue) ---
  5. Add Patient to Emergency Waiting Queue
  6. Process Next Patient in Queue
  7. Show Emergency Waiting List

--- Treatment History Management (Stack) ---
  8. Complete Treatment (Push to History Stack)
  9. Undo Last Treatment (Pop from History Stack)
 10. Show Completed Treatment History

--- Patient Visit History Management (SinglyLinkedList) ---
 11. Add Visit Record to Patient
 12. Remove Visit Record from Patient
 13. Search Visit Record in Patient
 14. Display Visit History of Patient

  0. Exit System
==================================================================
```

---

## 🛠️ Build and Execution Instructions

### Prerequisites
- JDK 8 or higher installed (`javac` and `java` available in PATH).

### 1. Compile the Project
Open terminal in the project root directory and execute:
```bash
powershell -Command "New-Item -ItemType Directory -Force -Path bin; javac -d bin (Get-ChildItem -Recurse -Filter *.java src | Select-Object -ExpandProperty FullName)"
```

### 2. Launch Desktop GUI Application
```bash
java -cp bin ui.MainGUI
```

### 3. Launch Console CLI Application
```bash
java -cp bin ui.MainMenu
```

### 4. Run Automated Test Suite
```bash
powershell -Command "javac -cp bin -d bin scratch/TestRunner.java; java -cp bin TestRunner"
```

---

## 🧪 Automated Verification & Testing Results

The automated test runner (`scratch/TestRunner.java`) verifies all data structures programmatically:

- **BST Test**: Inserted 4 patients out of order (IDs: 105, 101, 108, 103). Verified in-order traversal output: `101 -> 103 -> 105 -> 108`. Tested binary search for 103 and deletion of 105.
- **Queue Test**: Enqueued patients 101, 103, 108. Verified FIFO dequeue returned `101` first.
- **Stack Test**: Pushed completed treatments for 101 and 103. Verified top of stack was `103`. Verified pop/undo operation restored stack state.
- **SinglyLinkedList Test**: Appended visits `V001` and `V002` to Patient 101. Verified search, list display, and deletion of `V001`.

---

## 📜 Academic Integrity & Individual Work Declaration

I certify that this assignment solution is entirely my own original work. All core data structures (`BST`, `Queue`, `Stack`, `SinglyLinkedList`) were designed, implemented, and tested independently without utilizing Java's built-in collections framework.

**Fathima-ruja**  
*Student ID: 23da2-0734*  
*SLTC Research University*
