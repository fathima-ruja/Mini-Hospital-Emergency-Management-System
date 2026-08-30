package ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import datastructures.SinglyLinkedList;
import model.Patient;
import model.Visit;
import service.EmergencyQueueService;
import service.PatientService;
import service.TreatmentStackService;
import service.VisitHistoryService;

/**
 * Graphical User Interface (GUI) for the Mini Hospital Emergency Management System.
 * Built using Java Swing, backed strictly by custom data structures (BST, Queue, Stack, SinglyLinkedList).
 */
public class MainGUI extends JFrame {

    private final PatientService patientService;
    private final EmergencyQueueService queueService;
    private final TreatmentStackService stackService;
    private final VisitHistoryService visitService;

    // Components - Patient Tab
    private DefaultTableModel patientTableModel;
    private JTable patientTable;
    private JTextField txtPatientId, txtName, txtAge, txtContact, txtCondition, txtSearchPatientId;

    // Components - Queue Tab
    private DefaultTableModel queueTableModel;
    private JLabel lblQueueCount;

    // Components - Stack Tab
    private DefaultTableModel stackTableModel;
    private JLabel lblStackCount;

    // Components - Visit Tab
    private JTextField txtVisitPatientId, txtVisitId, txtVisitDate, txtDoctor, txtDiagnosis, txtTreatment;
    private DefaultTableModel visitTableModel;
    private JLabel lblSelectedPatientInfo;

    public MainGUI() {
        this.patientService = new PatientService();
        this.queueService = new EmergencyQueueService();
        this.stackService = new TreatmentStackService();
        this.visitService = new VisitHistoryService();

        initSampleData();
        initUI();
    }

    /**
     * Pre-populates sample records for an immediate rich visual demonstration.
     */
    /**
     * Pre-populates 15 sample records across all pages for a comprehensive visual demonstration.
     */
    private void initSampleData() {
        Patient p1 = new Patient(101, "Kusal Perera", 28, "+94-77-1234567", "Acute Asthma Attack");
        Patient p2 = new Patient(102, "Pathum Nissanka", 26, "+94-71-2345678", "Severe Cardiac Pain");
        Patient p3 = new Patient(103, "Chamari Athapaththu", 34, "+94-75-3456789", "High Fever & Dehydration");
        Patient p4 = new Patient(104, "Wanindu Hasaranga", 27, "+94-77-4567890", "Ankle Fracture");
        Patient p5 = new Patient(105, "Dilshan Madushanka", 24, "+94-70-5678901", "Acute Appendicitis");
        Patient p6 = new Patient(106, "Angelo Mathews", 37, "+94-71-6789012", "Hypertensive Crisis");
        Patient p7 = new Patient(107, "Dinesh Chandimal", 35, "+94-76-7890123", "Severe Allergic Reaction");
        Patient p8 = new Patient(108, "Dasun Shanaka", 32, "+94-77-8901234", "Deep Laceration");
        Patient p9 = new Patient(109, "Maheesh Theekshana", 23, "+94-78-9012345", "Mild Concussion");
        Patient p10 = new Patient(110, "Nuwan Thushara", 29, "+94-72-0123456", "Chemical Exposure");
        Patient p11 = new Patient(111, "Charith Asalanka", 27, "+94-77-1122334", "Dislocated Shoulder");
        Patient p12 = new Patient(112, "Dhananjaya de Silva", 32, "+94-71-2233445", "Cardiac Arrhythmia");
        Patient p13 = new Patient(113, "Dushmantha Chameera", 33, "+94-75-3344556", "Acute Migraine");
        Patient p14 = new Patient(114, "Matheesha Pathirana", 21, "+94-77-4455667", "Second Degree Burns");
        Patient p15 = new Patient(115, "Kamindu Mendis", 25, "+94-70-5566778", "Multiple Fractures");

        // Add 15 patients to BST
        patientService.addPatient(p1);
        patientService.addPatient(p2);
        patientService.addPatient(p3);
        patientService.addPatient(p4);
        patientService.addPatient(p5);
        patientService.addPatient(p6);
        patientService.addPatient(p7);
        patientService.addPatient(p8);
        patientService.addPatient(p9);
        patientService.addPatient(p10);
        patientService.addPatient(p11);
        patientService.addPatient(p12);
        patientService.addPatient(p13);
        patientService.addPatient(p14);
        patientService.addPatient(p15);

        // Populate sample visit histories across ALL patients (101 - 115) with Sri Lankan Doctors
        p1.addVisit(new Visit("V101", "2026-01-05", "Dr. Nihal Jayasinghe", "Flu Symptoms", "Paracetamol & Rest"));
        p1.addVisit(new Visit("V102", "2026-01-18", "Dr. Anula Wijesundere", "Bronchitis Checkup", "Inhaler Prescribed"));
        p1.addVisit(new Visit("V103", "2026-08-28", "Dr. Sanjeewa Samaranayake", "Acute Asthma Attack", "Emergency Oxygen"));

        p2.addVisit(new Visit("V201", "2026-02-10", "Dr. Ruwan Silva", "Angina Pectoris", "ECG & Nitroglycerin"));
        p2.addVisit(new Visit("V202", "2026-05-14", "Dr. Channa Fernando", "Hypertension Followup", "Beta Blockers"));

        p3.addVisit(new Visit("V301", "2026-03-01", "Dr. Priyantha Karunaratne", "High Fever", "IV Hydration"));
        p3.addVisit(new Visit("V302", "2026-06-20", "Dr. Duminda Gunawardena", "Dehydration", "Electrolyte Solution"));

        p4.addVisit(new Visit("V401", "2026-04-12", "Dr. Harsha Fernando", "Ankle Fracture", "Cast & Crutches"));
        p4.addVisit(new Visit("V402", "2026-07-05", "Dr. Anula Wijesundere", "Fracture Checkup", "X-Ray & Physiotherapy"));

        p5.addVisit(new Visit("V501", "2026-02-28", "Dr. Nihal Jayasinghe", "Abdominal Pain", "Ultrasound"));
        p5.addVisit(new Visit("V502", "2026-08-10", "Dr. Sanjeewa Samaranayake", "Acute Appendicitis", "Laparoscopic Appendectomy"));

        p6.addVisit(new Visit("V601", "2026-03-15", "Dr. Channa Fernando", "High Blood Pressure", "ACE Inhibitors"));
        p6.addVisit(new Visit("V602", "2026-07-22", "Dr. Ruwan Silva", "Hypertensive Crisis", "Emergency Antihypertensives"));

        p7.addVisit(new Visit("V701", "2026-04-05", "Dr. Priyantha Karunaratne", "Food Allergy", "EpiPen & Antihistamines"));
        p7.addVisit(new Visit("V702", "2026-08-01", "Dr. Duminda Gunawardena", "Allergic Rash", "Topical Steroids"));

        p8.addVisit(new Visit("V801", "2026-05-10", "Dr. Harsha Fernando", "Forearm Laceration", "Sutures & Tetanus Shot"));
        p8.addVisit(new Visit("V802", "2026-06-15", "Dr. Nihal Jayasinghe", "Suture Removal", "Wound Dressing"));

        p9.addVisit(new Visit("V901", "2026-06-01", "Dr. Anula Wijesundere", "Head Impact", "CT Scan"));
        p9.addVisit(new Visit("V902", "2026-07-18", "Dr. Sanjeewa Samaranayake", "Mild Concussion", "Bed Rest & Observation"));

        p10.addVisit(new Visit("V1001", "2026-01-20", "Dr. Ruwan Silva", "Toxic Inhalation", "Oxygen Therapy"));
        p10.addVisit(new Visit("V1002", "2026-05-30", "Dr. Channa Fernando", "Chemical Exposure", "Decontamination & Saline"));

        p11.addVisit(new Visit("V1101", "2026-03-10", "Dr. Priyantha Karunaratne", "Shoulder Trauma", "Shoulder Sling"));
        p11.addVisit(new Visit("V1102", "2026-08-12", "Dr. Duminda Gunawardena", "Dislocated Shoulder", "Closed Reduction"));

        p12.addVisit(new Visit("V1201", "2026-02-05", "Dr. Harsha Fernando", "Palpitations", "Holter Monitor"));
        p12.addVisit(new Visit("V1202", "2026-07-29", "Dr. Nihal Jayasinghe", "Cardiac Arrhythmia", "Pacemaker Evaluation"));

        p13.addVisit(new Visit("V1301", "2026-04-18", "Dr. Anula Wijesundere", "Severe Headache", "Triptan Therapy"));
        p13.addVisit(new Visit("V1302", "2026-08-05", "Dr. Sanjeewa Samaranayake", "Acute Migraine", "Dark Room & IV Pain Relief"));

        p14.addVisit(new Visit("V1401", "2026-05-12", "Dr. Ruwan Silva", "Thermal Injury", "Burn Ointment"));
        p14.addVisit(new Visit("V1402", "2026-07-25", "Dr. Channa Fernando", "Second Degree Burns", "Sterile Bandaging"));

        p15.addVisit(new Visit("V1501", "2026-03-25", "Dr. Priyantha Karunaratne", "Rib Trauma", "Analgesics & Rest"));
        p15.addVisit(new Visit("V1502", "2026-08-20", "Dr. Duminda Gunawardena", "Multiple Fractures", "Orthopedic Casting"));

        // Populate 15 queue patients
        queueService.addToWaitingQueue(p2);
        queueService.addToWaitingQueue(p5);
        queueService.addToWaitingQueue(p6);
        queueService.addToWaitingQueue(p8);
        queueService.addToWaitingQueue(p10);
        queueService.addToWaitingQueue(p12);
        queueService.addToWaitingQueue(p1);
        queueService.addToWaitingQueue(p3);
        queueService.addToWaitingQueue(p4);
        queueService.addToWaitingQueue(p7);
        queueService.addToWaitingQueue(p9);
        queueService.addToWaitingQueue(p11);
        queueService.addToWaitingQueue(p13);
        queueService.addToWaitingQueue(p14);
        queueService.addToWaitingQueue(p15);

        // Populate 15 stack completed treatment records
        stackService.completeTreatment(p1);
        stackService.completeTreatment(p2);
        stackService.completeTreatment(p3);
        stackService.completeTreatment(p4);
        stackService.completeTreatment(p5);
        stackService.completeTreatment(p6);
        stackService.completeTreatment(p7);
        stackService.completeTreatment(p8);
        stackService.completeTreatment(p9);
        stackService.completeTreatment(p10);
        stackService.completeTreatment(p11);
        stackService.completeTreatment(p12);
        stackService.completeTreatment(p13);
        stackService.completeTreatment(p14);
        stackService.completeTreatment(p15);
    }

    private void initUI() {
        setTitle("Mini Hospital Emergency Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 720);
        setLocationRelativeTo(null);

        // Try setting system look and feel
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {}

        // Main Layout
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Header Banner
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(25, 42, 86));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel lblTitle = new JLabel("MINI HOSPITAL EMERGENCY MANAGEMENT SYSTEM");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitle.setForeground(Color.WHITE);

        JLabel lblSub = new JLabel("Powered by Custom Data Structures (BST, Queue, Stack, SinglyLinkedList)");
        lblSub.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        lblSub.setForeground(new Color(220, 221, 225));

        headerPanel.add(lblTitle, BorderLayout.NORTH);
        headerPanel.add(lblSub, BorderLayout.SOUTH);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Tabbed Pane
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 14));

        tabbedPane.addTab("Patient Directory (BST)", createPatientTab());
        tabbedPane.addTab("Emergency Queue (FIFO)", createQueueTab());
        tabbedPane.addTab("Treatment History (Stack)", createStackTab());
        tabbedPane.addTab("Visit History (LinkedList)", createVisitTab());

        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        add(mainPanel);

        // Initial Data Refresh
        refreshPatientTable();
        refreshQueueTable();
        refreshStackTable();
        txtVisitPatientId.setText("101");
        actionLoadVisits();
    }

    // ==========================================
    // TAB 1: PATIENT DIRECTORY (BST)
    // ==========================================
    private JPanel createPatientTab() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        // Left Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Add / Register Patient"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtPatientId = new JTextField(15);
        txtName = new JTextField(15);
        txtAge = new JTextField(15);
        txtContact = new JTextField(15);
        txtCondition = new JTextField(15);

        addFormField(formPanel, "Patient ID:", txtPatientId, gbc, 0);
        addFormField(formPanel, "Name:", txtName, gbc, 1);
        addFormField(formPanel, "Age:", txtAge, gbc, 2);
        addFormField(formPanel, "Contact No:", txtContact, gbc, 3);
        addFormField(formPanel, "Condition:", txtCondition, gbc, 4);

        JButton btnAdd = new JButton("Add Patient to BST");
        btnAdd.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnAdd.setBackground(new Color(46, 204, 113));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.addActionListener(e -> actionAddPatient());

        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        formPanel.add(btnAdd, gbc);

        // Right Table & Actions Panel
        JPanel rightPanel = new JPanel(new BorderLayout(10, 10));

        // Search bar panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtSearchPatientId = new JTextField(10);
        JButton btnSearch = new JButton("Search ID");
        JButton btnDelete = new JButton("Delete Selected / ID");
        JButton btnEnqueue = new JButton("Send to Emergency Queue");
        JButton btnComplete = new JButton("Mark Treatment Complete");

        btnSearch.addActionListener(e -> actionSearchPatient());
        btnDelete.addActionListener(e -> actionDeletePatient());
        btnEnqueue.addActionListener(e -> actionEnqueuePatient());
        btnComplete.addActionListener(e -> actionCompleteTreatmentDirect());

        searchPanel.add(new JLabel("Patient ID: "));
        searchPanel.add(txtSearchPatientId);
        searchPanel.add(btnSearch);
        searchPanel.add(btnDelete);
        searchPanel.add(btnEnqueue);
        searchPanel.add(btnComplete);

        // Patient Table (In-Order BST Traversal)
        String[] cols = {"Patient ID", "Name", "Age", "Contact Number", "Medical Condition"};
        patientTableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };
        patientTable = new JTable(patientTableModel);
        patientTable.setRowHeight(24);

        rightPanel.add(searchPanel, BorderLayout.NORTH);
        rightPanel.add(new JScrollPane(patientTable), BorderLayout.CENTER);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, formPanel, rightPanel);
        splitPane.setDividerLocation(340);
        panel.add(splitPane, BorderLayout.CENTER);

        return panel;
    }

    // ==========================================
    // TAB 2: EMERGENCY QUEUE (FIFO)
    // ==========================================
    private JPanel createQueueTab() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        lblQueueCount = new JLabel("Patients Currently Waiting in Queue: 0");
        lblQueueCount.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblQueueCount.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] cols = {"Position in Queue", "Patient ID", "Name", "Age", "Medical Condition"};
        queueTableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable queueTable = new JTable(queueTableModel);
        queueTable.setRowHeight(24);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        JButton btnProcess = new JButton("Process Next Patient (Dequeue)");
        btnProcess.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnProcess.setBackground(new Color(231, 76, 60));
        btnProcess.setForeground(Color.WHITE);
        btnProcess.addActionListener(e -> actionProcessNextQueuePatient());

        JButton btnRefresh = new JButton("Refresh Queue");
        btnRefresh.addActionListener(e -> refreshQueueTable());

        btnPanel.add(btnProcess);
        btnPanel.add(btnRefresh);

        panel.add(lblQueueCount, BorderLayout.NORTH);
        panel.add(new JScrollPane(queueTable), BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);

        return panel;
    }

    // ==========================================
    // TAB 3: TREATMENT HISTORY (STACK)
    // ==========================================
    private JPanel createStackTab() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        lblStackCount = new JLabel("Completed Treatment Records in Stack: 0");
        lblStackCount.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblStackCount.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] cols = {"Stack Position (Top = Most Recent)", "Patient ID", "Name", "Age", "Medical Condition"};
        stackTableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable stackTable = new JTable(stackTableModel);
        stackTable.setRowHeight(24);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        JButton btnUndo = new JButton("Undo Last Treatment (Pop from Stack)");
        btnUndo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnUndo.setBackground(new Color(230, 126, 34));
        btnUndo.setForeground(Color.WHITE);
        btnUndo.addActionListener(e -> actionUndoLastTreatment());

        JButton btnRefresh = new JButton("Refresh History");
        btnRefresh.addActionListener(e -> refreshStackTable());

        btnPanel.add(btnUndo);
        btnPanel.add(btnRefresh);

        panel.add(lblStackCount, BorderLayout.NORTH);
        panel.add(new JScrollPane(stackTable), BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);

        return panel;
    }

    // ==========================================
    // TAB 4: VISIT HISTORY (SINGLY LINKED LIST)
    // ==========================================
    private JPanel createVisitTab() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        // Top Search Bar for Patient
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        txtVisitPatientId = new JTextField(10);
        JButton btnLoadVisits = new JButton("Load Patient Visit History");
        lblSelectedPatientInfo = new JLabel("Select a patient to view visit records.");
        lblSelectedPatientInfo.setFont(new Font("Segoe UI", Font.BOLD, 13));

        btnLoadVisits.addActionListener(e -> actionLoadVisits());

        topPanel.add(new JLabel("Patient ID:"));
        topPanel.add(txtVisitPatientId);
        topPanel.add(btnLoadVisits);
        topPanel.add(Box.createHorizontalStrut(20));
        topPanel.add(lblSelectedPatientInfo);

        // Form Panel to Add Visit
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Add Visit Record to Selected Patient"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtVisitId = new JTextField(12);
        txtVisitDate = new JTextField(12);
        txtDoctor = new JTextField(12);
        txtDiagnosis = new JTextField(12);
        txtTreatment = new JTextField(12);

        addFormField(formPanel, "Visit ID:", txtVisitId, gbc, 0);
        addFormField(formPanel, "Date:", txtVisitDate, gbc, 1);
        addFormField(formPanel, "Doctor:", txtDoctor, gbc, 2);
        addFormField(formPanel, "Diagnosis:", txtDiagnosis, gbc, 3);
        addFormField(formPanel, "Treatment:", txtTreatment, gbc, 4);

        JButton btnAddVisit = new JButton("Add Visit Record");
        btnAddVisit.setBackground(new Color(52, 152, 219));
        btnAddVisit.setForeground(Color.WHITE);
        btnAddVisit.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnAddVisit.addActionListener(e -> actionAddVisit());

        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        formPanel.add(btnAddVisit, gbc);

        // Visit History Table
        String[] cols = {"Visit ID", "Date", "Doctor", "Diagnosis", "Treatment Prescribed"};
        visitTableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable visitTable = new JTable(visitTableModel);
        visitTable.setRowHeight(24);

        JPanel tablePanel = new JPanel(new BorderLayout(5, 5));
        tablePanel.add(new JScrollPane(visitTable), BorderLayout.CENTER);

        JButton btnRemoveVisit = new JButton("Remove Selected Visit");
        btnRemoveVisit.addActionListener(e -> actionRemoveVisit(visitTable));
        tablePanel.add(btnRemoveVisit, BorderLayout.SOUTH);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, formPanel, tablePanel);
        splitPane.setDividerLocation(340);

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(splitPane, BorderLayout.CENTER);

        return panel;
    }

    // ==========================================
    // ACTION HANDLERS
    // ==========================================

    private void actionAddPatient() {
        try {
            int id = Integer.parseInt(txtPatientId.getText().trim());
            String name = txtName.getText().trim();
            int age = Integer.parseInt(txtAge.getText().trim());
            String contact = txtContact.getText().trim();
            String condition = txtCondition.getText().trim();

            if (name.isEmpty() || contact.isEmpty() || condition.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all patient fields.", "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Patient patient = new Patient(id, name, age, contact, condition);
            boolean added = patientService.addPatient(patient);
            if (added) {
                JOptionPane.showMessageDialog(this, "Patient " + name + " (ID: " + id + ") added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearPatientFields();
                refreshPatientTable();
            } else {
                JOptionPane.showMessageDialog(this, "Patient ID " + id + " already exists!", "Duplicate ID", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Patient ID and Age must be valid numeric integers.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actionSearchPatient() {
        try {
            int id = Integer.parseInt(txtSearchPatientId.getText().trim());
            Patient patient = patientService.searchPatient(id);
            if (patient != null) {
                JOptionPane.showMessageDialog(this,
                    "Patient Found:\n\nID: " + patient.getPatientId() +
                    "\nName: " + patient.getName() +
                    "\nAge: " + patient.getAge() +
                    "\nContact: " + patient.getContactNumber() +
                    "\nMedical Condition: " + patient.getMedicalCondition(),
                    "Patient Search Result", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Patient ID " + id + " not found.", "Search Result", JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid Patient ID integer to search.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actionDeletePatient() {
        int id = getSelectedOrInputPatientId();
        if (id == -1) return;

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete Patient ID " + id + " from BST?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            boolean deleted = patientService.deletePatient(id);
            if (deleted) {
                JOptionPane.showMessageDialog(this, "Patient ID " + id + " deleted successfully.", "Deleted", JOptionPane.INFORMATION_MESSAGE);
                refreshPatientTable();
            } else {
                JOptionPane.showMessageDialog(this, "Patient ID " + id + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void actionEnqueuePatient() {
        int id = getSelectedOrInputPatientId();
        if (id == -1) return;

        Patient patient = patientService.searchPatient(id);
        if (patient == null) {
            JOptionPane.showMessageDialog(this, "Patient not found.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        queueService.addToWaitingQueue(patient);
        JOptionPane.showMessageDialog(this, "Patient " + patient.getName() + " added to emergency waiting queue.", "Queued", JOptionPane.INFORMATION_MESSAGE);
        refreshQueueTable();
    }

    private void actionCompleteTreatmentDirect() {
        int id = getSelectedOrInputPatientId();
        if (id == -1) return;

        Patient patient = patientService.searchPatient(id);
        if (patient == null) {
            JOptionPane.showMessageDialog(this, "Patient not found.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        stackService.completeTreatment(patient);
        JOptionPane.showMessageDialog(this, "Treatment marked complete for " + patient.getName() + ". Pushed to history stack.", "Completed", JOptionPane.INFORMATION_MESSAGE);
        refreshStackTable();
    }

    private void actionProcessNextQueuePatient() {
        if (queueService.getQueue().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Waiting queue is empty. No patients to process.", "Queue Empty", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        Patient patient = queueService.processNextPatient();
        refreshQueueTable();

        int result = JOptionPane.showConfirmDialog(this,
            "Currently Processing Patient:\n\n" +
            "ID: " + patient.getPatientId() + "\n" +
            "Name: " + patient.getName() + "\n" +
            "Condition: " + patient.getMedicalCondition() + "\n\n" +
            "Would you like to mark treatment as COMPLETED and push to history stack?",
            "Patient Processed", JOptionPane.YES_NO_OPTION);

        if (result == JOptionPane.YES_OPTION) {
            stackService.completeTreatment(patient);
            refreshStackTable();
        }
    }

    private void actionUndoLastTreatment() {
        if (stackService.getStack().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Treatment history stack is empty. Nothing to undo.", "Stack Empty", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        Patient patient = stackService.undoLastTreatment();
        refreshStackTable();
        JOptionPane.showMessageDialog(this, "Undone last treatment record for Patient: " + patient.getName() + " (ID: " + patient.getPatientId() + ")", "Treatment Undone", JOptionPane.INFORMATION_MESSAGE);
    }

    private void actionLoadVisits() {
        try {
            int patientId = Integer.parseInt(txtVisitPatientId.getText().trim());
            Patient patient = patientService.searchPatient(patientId);
            if (patient == null) {
                lblSelectedPatientInfo.setText("Patient ID " + patientId + " not found.");
                visitTableModel.setRowCount(0);
                JOptionPane.showMessageDialog(this, "Patient not found.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            lblSelectedPatientInfo.setText("Showing visits for: " + patient.getName() + " (ID: " + patient.getPatientId() + ")");
            refreshVisitTable(patient);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid Patient ID integer.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actionAddVisit() {
        try {
            int patientId = Integer.parseInt(txtVisitPatientId.getText().trim());
            Patient patient = patientService.searchPatient(patientId);
            if (patient == null) {
                JOptionPane.showMessageDialog(this, "Please search/load a valid patient ID first.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String vId = txtVisitId.getText().trim();
            String date = txtVisitDate.getText().trim();
            String doc = txtDoctor.getText().trim();
            String diag = txtDiagnosis.getText().trim();
            String treat = txtTreatment.getText().trim();

            if (vId.isEmpty() || date.isEmpty() || doc.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in Visit ID, Date, and Doctor Name.", "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Visit visit = new Visit(vId, date, doc, diag, treat);
            visitService.addVisitToPatient(patientService, patientId, visit);
            JOptionPane.showMessageDialog(this, "Visit record " + vId + " added to " + patient.getName(), "Visit Added", JOptionPane.INFORMATION_MESSAGE);

            clearVisitFields();
            refreshVisitTable(patient);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Specify a valid Patient ID.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actionRemoveVisit(JTable table) {
        try {
            int patientId = Integer.parseInt(txtVisitPatientId.getText().trim());
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a visit from the table to remove.", "Selection Required", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String visitId = (String) visitTableModel.getValueAt(row, 0);
            boolean removed = visitService.removeVisitFromPatient(patientService, patientId, visitId);
            if (removed) {
                JOptionPane.showMessageDialog(this, "Visit " + visitId + " removed successfully.", "Visit Removed", JOptionPane.INFORMATION_MESSAGE);
                Patient patient = patientService.searchPatient(patientId);
                refreshVisitTable(patient);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid Patient ID.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ==========================================
    // REFRESH TABLE HELPERS
    // ==========================================

    private void refreshPatientTable() {
        patientTableModel.setRowCount(0);
        SinglyLinkedList<Patient> list = patientService.getBst().toSinglyLinkedList();
        SinglyLinkedList.Node<Patient> current = list.getHead();
        while (current != null) {
            Patient p = current.data;
            patientTableModel.addRow(new Object[]{
                p.getPatientId(), p.getName(), p.getAge(), p.getContactNumber(), p.getMedicalCondition()
            });
            current = current.next;
        }
    }

    private void refreshQueueTable() {
        queueTableModel.setRowCount(0);
        SinglyLinkedList<Patient> list = queueService.getQueue().toSinglyLinkedList();
        lblQueueCount.setText("Patients Currently Waiting in Queue: " + queueService.getQueue().getSize());

        SinglyLinkedList.Node<Patient> current = list.getHead();
        int pos = 1;
        while (current != null) {
            Patient p = current.data;
            queueTableModel.addRow(new Object[]{
                "#" + pos, p.getPatientId(), p.getName(), p.getAge(), p.getMedicalCondition()
            });
            current = current.next;
            pos++;
        }
    }

    private void refreshStackTable() {
        stackTableModel.setRowCount(0);
        SinglyLinkedList<Patient> list = stackService.getStack().toSinglyLinkedList();
        lblStackCount.setText("Completed Treatment Records in Stack: " + stackService.getStack().getSize());

        SinglyLinkedList.Node<Patient> current = list.getHead();
        int pos = 1;
        while (current != null) {
            Patient p = current.data;
            stackTableModel.addRow(new Object[]{
                (pos == 1 ? "TOP (Most Recent)" : "#" + pos),
                p.getPatientId(), p.getName(), p.getAge(), p.getMedicalCondition()
            });
            current = current.next;
            pos++;
        }
    }

    private void refreshVisitTable(Patient patient) {
        visitTableModel.setRowCount(0);
        if (patient == null) return;

        SinglyLinkedList<Visit> history = patient.getVisitHistory();
        SinglyLinkedList.Node<Visit> current = history.getHead();
        while (current != null) {
            Visit v = current.data;
            visitTableModel.addRow(new Object[]{
                v.getVisitId(), v.getVisitDate(), v.getDoctorName(), v.getDiagnosis(), v.getTreatment()
            });
            current = current.next;
        }
    }

    // ==========================================
    // UTILITY HELPERS
    // ==========================================

    private void addFormField(JPanel panel, String label, JTextField field, GridBagConstraints gbc, int row) {
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 1;
        panel.add(new JLabel(label), gbc);
        gbc.gridx = 1; gbc.gridy = row;
        panel.add(field, gbc);
    }

    private int getSelectedOrInputPatientId() {
        int selectedRow = patientTable.getSelectedRow();
        if (selectedRow != -1) {
            return (int) patientTableModel.getValueAt(selectedRow, 0);
        }
        String text = txtSearchPatientId.getText().trim();
        if (!text.isEmpty()) {
            try {
                return Integer.parseInt(text);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Please enter a valid Patient ID integer.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return -1;
            }
        }
        JOptionPane.showMessageDialog(this, "Please select a patient row from table or enter Patient ID in the search box.", "No Patient Selected", JOptionPane.WARNING_MESSAGE);
        return -1;
    }

    private void clearPatientFields() {
        txtPatientId.setText(""); txtName.setText(""); txtAge.setText("");
        txtContact.setText(""); txtCondition.setText("");
    }

    private void clearVisitFields() {
        txtVisitId.setText(""); txtVisitDate.setText("");
        txtDoctor.setText(""); txtDiagnosis.setText(""); txtTreatment.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainGUI gui = new MainGUI();
            gui.setVisible(true);
        });
    }
}
