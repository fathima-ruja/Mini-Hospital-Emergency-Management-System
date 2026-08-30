# Mini Hospital Emergency Management System

> **Module**: Data Structures & Algorithms (Individual Assignment)  
> **Institution**: SLTC Research University  
> **Student Name**: Fathima Ruja  
> **Student ID**: 23da2-0734  
> **Email**: 23da2-0734@sltc.ac.lk  
> **Repository**: [https://github.com/fathima-ruja/Mini-Hospital-Emergency-Management-System](https://github.com/fathima-ruja/Mini-Hospital-Emergency-Management-System)

---

## 📌 Executive System Summary

The **Mini Hospital Emergency Management System** is a complete, production-ready Java application designed to simulate emergency hospital operations—from patient registration and triage queue management to treatment recording and historical visit tracking.

A core requirement of this project is that **NO built-in Java Collections framework classes** (`java.util.ArrayList`, `LinkedList`, `Stack`, `Queue`, `HashMap`, `TreeMap`, etc.) were used for core data structures. All core structures (`BST`, `Queue`, `Stack`, `SinglyLinkedList`) are custom-built from scratch using pointer-based node classes.

The application features both an **interactive Swing Desktop GUI** (`ui.MainGUI`) and a **Console CLI Menu** (`ui.MainMenu`), backed by a clean 4-layer architecture.

---

## 🏛️ System Architecture & Package Structure

The system follows Object-Oriented Programming (OOP) principles and separates concerns into 4 distinct packages plus an automated test suite:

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
├── .gitignore                        # Git exclusion configuration
└── README.md                         # Complete project documentation landing page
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
    1. **Leaf Node (0 Children)**: Directly removed.
    2. **Single Child (1 Child)**: Node replaced by its child.
    3. **Two Children (2 Children)**: Node replaced by its **in-order successor** (smallest node in right subtree).
  - `inOrderTraversal()` — Recursively visits `Left -> Node -> Right` to display all patients sorted in ascending Patient ID order.
- **Time Complexity**:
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
- **Time Complexity**:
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
- **Time Complexity**:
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
- **Time Complexity**:
  - Add: $O(n)$ append ($O(1)$ if tail pointer maintained).
  - Search / Remove: $O(n)$ linear scan.

---

## 💻 System Features & How-To-Use Guide

### 🎨 1. Desktop Swing GUI (`ui.MainGUI`)
The Swing GUI provides a visual experience with 4 tabbed panels:

1. **📁 Patient Directory (BST)**:
   - Form to register new patients (`ID`, `Name`, `Age`, `Contact`, `Condition`).
   - Live `JTable` rendering all patients sorted by Patient ID via BST in-order traversal.
   - Buttons: *Add Patient to BST*, *Search ID*, *Delete Selected / ID*, *Send to Emergency Queue*, *Mark Treatment Complete*.
2. **🚨 Emergency Queue (FIFO)**:
   - Live queue length counter (e.g. *Patients Currently Waiting in Queue: 15*).
   - Table rendering patients in arrival order from **Position #1 (Head)** to rear.
   - *Process Next Patient (Dequeue)* button with confirmation dialog.
3. **🩺 Treatment History (Stack)**:
   - Stack depth counter label.
   - Table rendering completed treatments from **TOP (Most Recent)** to bottom.
   - *Undo Last Treatment (Pop from Stack)* button.
4. **📋 Visit History (LinkedList)**:
   - Patient search bar (Patient `101` visit history is auto-loaded on startup).
   - Form to log new visit (`Visit ID`, `Date`, `Doctor`, `Diagnosis`, `Treatment`).
   - Table displaying visit history linked list with item removal.

---

### 🇱🇰 Pre-Populated Sample Dataset (15 Sri Lankan Patients)

| ID | Patient Name | Age | Contact Number | Condition |
| :--- | :--- | :---: | :--- | :--- |
| **101** | Kusal Perera | 28 | `077-1234567` | Acute Asthma Attack |
| **102** | Pathum Nissanka | 26 | `071-2345678` | Severe Cardiac Pain |
| **103** | Chamari Athapaththu | 34 | `075-3456789` | High Fever & Dehydration |
| **104** | Wanindu Hasaranga | 27 | `077-4567890` | Ankle Fracture |
| **105** | Dilshan Madushanka | 24 | `070-5678901` | Acute Appendicitis |
| **106** | Angelo Mathews | 37 | `071-6789012` | Hypertensive Crisis |
| **107** | Dinesh Chandimal | 35 | `076-7890123` | Severe Allergic Reaction |
| **108** | Dasun Shanaka | 32 | `077-8901234` | Deep Laceration |
| **109** | Maheesh Theekshana | 23 | `078-9012345` | Mild Concussion |
| **110** | Nuwan Thushara | 29 | `072-0123456` | Chemical Exposure |
| **111** | Charith Asalanka | 27 | `077-1122334` | Dislocated Shoulder |
| **112** | Dhananjaya de Silva | 32 | `071-2233445` | Cardiac Arrhythmia |
| **113** | Dushmantha Chameera | 33 | `075-3344556` | Acute Migraine |
| **114** | Matheesha Pathirana | 21 | `077-4455667` | Second Degree Burns |
| **115** | Kamindu Mendis | 25 | `070-5566778` | Multiple Fractures |

---

## 🛠️ Build and Execution Instructions

### Prerequisites
- JDK 8 or higher installed (`javac` and `java` available in PATH).

### 1. Compile the Project
Open terminal in the project root directory and execute:
```bash
powershell -Command "New-Item -ItemType Directory -Force -Path bin; javac -d bin (Get-ChildItem -Recurse -Filter *.java src | Select-Object -ExpandProperty FullName)"
```

### 2. Launch Desktop GUI Application (Recommended)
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
- **SinglyLinkedList Test**: Appended visits `V101` and `V102` to Patient 101. Verified search, list display, and deletion of `V101`.

---

## 📜 Academic Integrity & Individual Work Declaration

I certify that this assignment solution is entirely my own original work. All core data structures (`BST`, `Queue`, `Stack`, `SinglyLinkedList`) were designed, implemented, and tested independently without utilizing Java's built-in collections framework.

**Fathima Ruja**  
*Student ID: 23da2-0734*  
*SLTC Research University*
