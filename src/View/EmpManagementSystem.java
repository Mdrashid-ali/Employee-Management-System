/*
 * Employee Management System
 
 * This class represents the main View of the Employee Management System.
 * It handles:
 *  - Employee CRUD operations
 *  - Queue (FIFO) for newly added employees
 *  - Stack (LIFO) for deleted employee 
 *  - Sorting and searching using controller algorithms
 *
 * Technology: Java Swing (NetBeans GUI Builder)
 */

package View;


import javax.swing.*;
import java.util.LinkedList;
import Model.*;
import Controller.*;
import static Controller.EmployeeController.*;
import java.util.Iterator;
import java.util.Queue;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author mdras
 */
public class EmpManagementSystem extends javax.swing.JFrame {
    // Main employee list (LinkedList used for dynamic operations)
    LinkedList<Employee> employeeList = new LinkedList<Employee>();
    
    // Logger for system-level errors
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(EmpManagementSystem.class.getName());
    private boolean active;

    /* ===================== QUEUE & STACK ===================== */

    // Queue size
    final int Size = 10;
    // Stack size for deleted employee history
    static final int STACK_MAX = 100;
    // Queue (FIFO) → stores active employees
    Object[][] queue = new Object[Size][8];
    // Stack (LIFO) → stores deleted employees
    Object[][] stack = new Object[Size][8];
    // Queue pointers
    int front = -1;
    int rear = -1;
    // Stack pointer
    int top = -1;
    
    
    /**
     * Constructor
     * Initializes UI and loads default employee data
     */
    public EmpManagementSystem() {
        initComponents();
        prepareInitialData();
        loadStudentDataToTable2();
        loadStudentDataToTable3();
        setLocationRelativeTo(null);
       
      
        
    }
    
    /**
     * Adds sample employees at system startup
     */
    public void prepareInitialData() {
        employeeList.add(new Employee("001", "Rashid", "Multimedia", "Graphic designer", 40000.00, 2020, "9876564534", true));
        employeeList.add(new Employee("002", "Sushant", "AI", "AI Enginner", 400000.00,  2022, "9756456545", false));
        employeeList.add(new Employee("003", "Ravi", "HR", "HR Manager", 330000.00,  2010, "9867775655", true));
        employeeList.add(new Employee("004", "Rajnish", "Cyber", "Hacker", 300000.00,  2024, "9877666543", true));
        employeeList.add(new Employee("005", "Sambhit", "IT", "Software Developer", 50000.00,  2021, "9767888845", false));
    }
    
    
    /**
     * Loads employee data into Employee JTable (jTable1)
     */
    public void loadStudentDataToTable3(){
    // Get the model of jTable2
    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    model.setRowCount(0);
    
    // Load from LinkedList
    for (Employee employee : employeeList) {
        Object[] rowData = {
            employee.getEmpId(),
            employee.getEmpName(),
            employee.getDepartment(),
            employee.getDesignation(),
            employee.getSalary(),
            employee.getJoiningDate(),
            employee.getContactNumber(),
            employee.isActive()
        };
        model.addRow(rowData);
    }
    
    // Load from Queue
    if(front == -1 || front>rear)return;
        
        for(int i = front; i <= rear; i++){
            if (queue[i][0] != null){
                model.addRow(new Object[]{queue[i][0], queue[i][1], queue[i][2],
                    queue[i][3], queue[i][4], queue[i][5], queue[i][6], queue[i][7]});
            }
        }
        
       
    }


    /**
     * Loads employee data into Home JTable (jTable2)
     */    
    public void loadStudentDataToTable2(){
    // Get the model of jTable2
    DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
    model.setRowCount(0);
    
    // Load from LinkedList
    for (Employee employee : employeeList) {
        Object[] rowData = {
            employee.getEmpId(),
            employee.getEmpName(),
            employee.getDepartment(),
            employee.getDesignation(),
            employee.getSalary(),
            employee.getJoiningDate(),
            employee.getContactNumber(),
            employee.isActive()
        };
        model.addRow(rowData);
    }jTable2.setEnabled(false); 
    
    // Load from QUEUE
    if(front == -1 || front>rear)return;
        
        for(int i = front; i <= rear; i++){
            if (queue[i][0] != null){
                model.addRow(new Object[]{queue[i][0], queue[i][1], queue[i][2],queue[i][3], queue[i][4], queue[i][5], queue[i][6], queue[i][7]});
            }
        }
}
    
    /**
 * enqueueEmployee()
 * -----------------
 * Adds a new employee to the queue (FIFO).
 * Demonstrates Queue insertion logic.
 */
    public void enqueueEmployee(String id, String name, String department,
                            String designation, double salary, int year,
                            String phone, boolean status) {

    // Queue overflow condition
    if (rear == Size - 1) {
        JOptionPane.showMessageDialog(this, "Employee Queue is Full");
        return;
    }

     // First insertion
    if (front == -1)
        front = 0;

    rear++;

    // Store employee data
    queue[rear][0] = id;
    queue[rear][1] = name;
    queue[rear][2] = department;
    queue[rear][3] = designation;
    queue[rear][4] = salary;
    queue[rear][5] = year;
    queue[rear][6] = phone;
    queue[rear][7] = status;

    JOptionPane.showMessageDialog(this,"Employee Added Sucessfully");
}

    
    /**
 * dequeueEmployee()
 * -----------------
 * Deletes an employee by ID.
 * Steps:
 * 1. Remove from LinkedList
 * 2. Push deleted employee into Stack 
 * 3️. Remove from queue
 * 4️. Refresh jTable 
 */
    public void dequeueEmployee() {

    // 1️⃣ Check if queue is empty

    if (employeeList.isEmpty()) {
        JOptionPane.showMessageDialog(this, "No employee available");
        return;
    }

    String deleteId = JOptionPane.showInputDialog(this, "Enter Employee ID to delete");

    if (deleteId == null || deleteId.trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Employee ID is required");
        return;
    }

    Employee deletedEmployee = null;

    // 1️⃣ Remove from LinkedList
    Iterator<Employee> iterator = employeeList.iterator();
    while (iterator.hasNext()) {
        Employee emp = iterator.next();
        if (emp.getEmpId().equals(deleteId)) {
            deletedEmployee = emp;
            iterator.remove();   // SAFE remove
            break;
        }
    }

    // If not found in LinkedList
    if (deletedEmployee == null) {
        JOptionPane.showMessageDialog(this, "Employee ID not found");
        return;
    }

    // 2️⃣ Push to Stack (history)
    stackEmployee(
        deletedEmployee.getEmpId(),
        deletedEmployee.getEmpName(),
        deletedEmployee.getDepartment(),
        deletedEmployee.getDesignation(),
        deletedEmployee.getSalary(),
        deletedEmployee.getJoiningDate(),
        deletedEmployee.getContactNumber(),
        deletedEmployee.isActive()
    );

    // 3️⃣ Remove from Queue
    removeFromQueueById(deleteId);

    // 4️⃣ Reload tables
    loadStudentDataToTable3();
    

    JOptionPane.showMessageDialog(this,
        "Employee Deleted Successfully\nID: " + deletedEmployee.getEmpId() +
        "\nName: " + deletedEmployee.getEmpName());
}




     /**
     * Removes employee from queue using ID
     */
    private void removeFromQueueById(String id) {

    if (front == -1 || front > rear) {
        return;
    }

    int index = -1;

    // Find employee in queue
    for (int i = front; i <= rear; i++) {
        if (queue[i][0] != null && queue[i][0].toString().equals(id)) {
            index = i;
            break;
        }
    }

    if (index == -1) {
        return;
    }

    // Shift left
    for (int i = index; i < rear; i++) {
        for (int j = 0; j < 8; j++) {
            queue[i][j] = queue[i + 1][j];
        }
    }

    // Clear last row
    for (int j = 0; j < 8; j++) {
        queue[rear][j] = null;
    }

    rear--;

    if (rear < front) {
        front = rear = -1;
    }
}


  

    
    public void top() {

    // 1️⃣ Check if queue is empty
    if (front == -1) {
        JOptionPane.showMessageDialog(this, "The Queue is Empty");
        return;
    }

    // 2️⃣ Get first employee in queue
    Object id = queue[front][0];
    Object name = queue[front][1];
    Object department = queue[front][2];
    Object designation = queue[front][3];
    Object salary = queue[front][4];
    Object year = queue[front][5];
    Object phone = queue[front][6];
    Object status = queue[front][7]; // Boolean

    // 3️⃣ Convert Boolean status to readable text
    String statusText = ((Boolean) status) ? "Active" : "Inactive";

    // 4️⃣ Show all employee details
    JOptionPane.showMessageDialog(this,
        "Top Employee in Queue:\n" +
        "ID: " + id + "\n" +
        "Name: " + name + "\n" +
        "Department: " + department + "\n" +
        "Designation: " + designation + "\n" +
        "Salary: " + salary + "\n" +
        "Year: " + year + "\n" +
        "Phone: " + phone + "\n" +
        "Status: " + statusText
    );
}


     public void pushToStack(String id, String name, String department,
                            String designation, double salary, int year,
                            String phone, boolean status) {

    if (top == Size - 1) { // Stack full
        JOptionPane.showMessageDialog(null, "History stack is full!");
        return;
    }

    top++; // move stack pointer up

    stack[top][0] = id;
    stack[top][1] = name;
    stack[top][2] = department;
    stack[top][3] = designation;
    stack[top][4] = salary;
    stack[top][5] = year;
    stack[top][6] = phone;
    stack[top][7] = status; // Boolean

    // Optional: show a confirmation
    System.out.println("Employee added to history stack: " + id + " - " + name);
}

     /**
     * Push deleted employee into stack (LIFO history)
     */
     public void stackEmployee(String id, String name, String department,
                            String designation, double salary, int year,
                            String phone, boolean status) {

    // Stack overflow check
    if (top == STACK_MAX - 1) {
        JOptionPane.showMessageDialog(this, "Employee Stack is Full");
        return;
    }

    top++;

    stack[top][0] = id;
    stack[top][1] = name;
    stack[top][2] = department;
    stack[top][3] = designation;
    stack[top][4] = salary;     // Double
    stack[top][5] = year;       // Integer
    stack[top][6] = phone;      // String
    stack[top][7] = status;     // Boolean
}

     

    
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jPanel14 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jPanel12 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        SalaryField = new javax.swing.JTextField();
        EmpIDField = new javax.swing.JTextField();
        EmpNameField = new javax.swing.JTextField();
        DepartmentField = new javax.swing.JTextField();
        DesignationField = new javax.swing.JTextField();
        ContactField = new javax.swing.JTextField();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jTextField2 = new javax.swing.JTextField();
        jCheckBox1 = new javax.swing.JCheckBox();
        jLabel13 = new javax.swing.JLabel();
        jButton8 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jButton10 = new javax.swing.JButton();
        jTextField1 = new javax.swing.JTextField();
        jButton11 = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 153, 102));

        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setText("Home");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel1.setText("Employee Management System");

        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton3.setText("Admin");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton7.setText("Log Out");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton2.setText("Employee");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(59, 59, 59)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, 153, Short.MAX_VALUE)
                    .addComponent(jButton7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(73, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 189, Short.MAX_VALUE)
                .addComponent(jButton1)
                .addGap(77, 77, 77)
                .addComponent(jButton2)
                .addGap(68, 68, 68)
                .addComponent(jButton3)
                .addGap(68, 68, 68)
                .addComponent(jButton7)
                .addGap(258, 258, 258))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 845));

        jPanel2.setBackground(new java.awt.Color(0, 153, 153));
        jPanel2.setLayout(new java.awt.CardLayout());

        jPanel14.setBackground(new java.awt.Color(204, 204, 204));
        jPanel14.setToolTipText(jTable2.toString());

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/HomeBack.jpg"))); // NOI18N

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "EmpID", "EmpName", "Department", "Designation", "Salary", "JoiningYear", "Contact", "Status"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Double.class, java.lang.Integer.class, java.lang.String.class, java.lang.Boolean.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jTable2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable2MouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(jTable2);

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jScrollPane2)
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 501, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jPanel2.add(jPanel14, "card6");

        jPanel12.setBackground(new java.awt.Color(204, 204, 204));
        jPanel12.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Employees");
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel2MouseClicked(evt);
            }
        });
        jPanel12.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 99, 172, 37));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "EmpID", "EmpName", "Department", "Designation", "Salary", "JoiningYear", "Contact", "Status"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Double.class, java.lang.Integer.class, java.lang.String.class, java.lang.Boolean.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jPanel12.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 142, 1024, 163));

        jPanel3.setBackground(new java.awt.Color(0, 153, 153));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jLabel3.setText("Employee Information");

        jLabel4.setText("Employee Name");

        jLabel5.setText("Department");

        jLabel6.setText("Designation");

        jLabel7.setText("Employee ID");

        jLabel8.setText("Salary");

        jLabel9.setText("Contact");

        jLabel10.setText("Joining Year");

        jButton4.setText("Add Employee");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton5.setText("Update Employee");
        jButton5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton5MouseClicked(evt);
            }
        });
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jButton6.setText("Remove Employee");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        jCheckBox1.setText("Active");

        jLabel13.setText("Status");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26)
                        .addComponent(DesignationField, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(DepartmentField, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(EmpNameField, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(26, 26, 26)
                                .addComponent(EmpIDField, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                .addGap(53, 53, 53)
                                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(15, 15, 15)
                                .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(82, 82, 82)
                                .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addGap(78, 78, 78)
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(SalaryField, javax.swing.GroupLayout.DEFAULT_SIZE, 155, Short.MAX_VALUE)
                                    .addComponent(ContactField)
                                    .addComponent(jTextField2)
                                    .addComponent(jCheckBox1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))))
                .addContainerGap(138, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SalaryField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(EmpIDField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(EmpNameField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(DepartmentField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ContactField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(DesignationField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jCheckBox1))
                .addGap(53, 53, 53)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton5)
                    .addComponent(jButton6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton4))
                .addContainerGap(56, Short.MAX_VALUE))
        );

        jPanel12.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 320, -1, -1));

        jButton8.setText("Sort By Name");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });
        jPanel12.add(jButton8, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 70, 145, -1));

        jButton9.setText("Sort By Department");
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });
        jPanel12.add(jButton9, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 70, 145, -1));

        jButton10.setText("Sort By Joining Year");
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });
        jPanel12.add(jButton10, new org.netbeans.lib.awtextra.AbsoluteConstraints(527, 70, 145, -1));
        jPanel12.add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(753, 29, 142, -1));

        jButton11.setText("Search");
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });
        jPanel12.add(jButton11, new org.netbeans.lib.awtextra.AbsoluteConstraints(901, 29, 111, -1));

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/pexels-michaela-st-3448542-19802886.jpg"))); // NOI18N
        jPanel12.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1040, 740));

        jPanel2.add(jPanel12, "card4");

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(291, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /*
        This button is used to navigate to jPanel14.
        First, all existing components inside jPanel2 are removed.
        Then jPanel14 is added.
        Finally, repaint() and revalidate() are called
        to refresh and update the UI properly.
    */
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        jPanel2.removeAll();
        jPanel2.add(jPanel14);
        jPanel2.repaint();
        jPanel2.revalidate();
    }//GEN-LAST:event_jButton1ActionPerformed

    /*
        This button switches the content of jPanel2
        to jPanel12.
        removeAll() clears previous components,
        add() inserts the new panel,
        repaint() redraws the panel,
        revalidate() updates layout.
    */
    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        jPanel2.removeAll();
        jPanel2.add(jPanel12);
        jPanel2.repaint();
        jPanel2.revalidate();
    }//GEN-LAST:event_jButton3ActionPerformed

    /*
        This button handles the ADD EMPLOYEE operation.
        It performs the following steps:
        1. Fetch input values from form fields
        2. Validate user input
        3. Add employee using enqueue logic
        4. Clear input fields
        5. Refresh tables
    */
    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
       
        try {
    // Fetch values
    String empId = EmpIDField.getText().trim();
    String empName = EmpNameField.getText().trim();
    String empDepartment = DepartmentField.getText().trim();
    String empDesignation = DesignationField.getText().trim();
    String salaryText = SalaryField.getText().trim();
    String yearText = jTextField2.getText().trim();
    String empPhone = ContactField.getText().trim();
    boolean empStatus = jCheckBox1.isSelected();

    // ---------- VALIDATION ----------
    if (empId.isEmpty() || empName.isEmpty() || empDepartment.isEmpty()
            || empDesignation.isEmpty() || salaryText.isEmpty()
            || yearText.isEmpty() || empPhone.isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "All fields are required!",
                "Validation Error",
                JOptionPane.ERROR_MESSAGE
        );
        return;
    }

    if (!empName.matches("[a-zA-Z ]+")) {
        JOptionPane.showMessageDialog(this, "Employee name must contain only letters.");
        return;
    }

    if (!empDepartment.matches("[a-zA-Z ]+")) {
        JOptionPane.showMessageDialog(this, "Department must contain only letters.");
        return;
    }

    if (!empPhone.matches("\\d{10}")) {
        JOptionPane.showMessageDialog(this, "Contact number must be 10 digits.");
        return;
    }

    double empSalary;
    int empYear;

    try {
        empSalary = Double.parseDouble(salaryText);
        if (empSalary <= 0) {
            JOptionPane.showMessageDialog(this, "Salary must be a positive number.");
            return;
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Invalid salary format.");
        return;
    }

    try {
        empYear = Integer.parseInt(yearText);
        if (empYear < 1990 || empYear > java.time.Year.now().getValue()) {
            JOptionPane.showMessageDialog(this, "Enter a valid joining year.");
            return;
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Invalid joining year.");
        return;
    }

    // ---------- ADD EMPLOYEE ----------
    enqueueEmployee(empId, empName, empDepartment,
                    empDesignation, empSalary, empYear,
                    empPhone, empStatus);

    // ---------- CLEAR FIELDS ----------
    EmpIDField.setText("");
    EmpNameField.setText("");
    DepartmentField.setText("");
    DesignationField.setText("");
    SalaryField.setText("");
    jTextField2.setText("");
    ContactField.setText("");
    jCheckBox1.setSelected(false);

    // ---------- REFRESH TABLES ----------
    loadStudentDataToTable3();
    loadStudentDataToTable2();
    ((DefaultTableModel) jTable1.getModel()).fireTableDataChanged();
    ((DefaultTableModel) jTable2.getModel()).fireTableDataChanged();

    JOptionPane.showMessageDialog(this, "✅ Employee added successfully!");

} catch (Exception ex) {
    JOptionPane.showMessageDialog(
            this,
            "Something went wrong: " + ex.getMessage(),
            "System Error",
            JOptionPane.ERROR_MESSAGE
    );
}

    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton5MouseClicked
        // TODO add your handling code here
        
    }//GEN-LAST:event_jButton5MouseClicked

    /*
        This button updates the selected employee record.
        It first checks whether a row is selected in JTable.
        If selected, the corresponding Employee object
        is updated and JTable data is refreshed.
    */
    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
      int selectedRow = jTable1.getSelectedRow();
    if (selectedRow >= 0) {
        try {
            // Get the employee object from your list
            Employee emp = employeeList.get(selectedRow);

            // Update fields from form inputs
            emp.setEmpId(EmpIDField.getText());
            emp.setEmpName(EmpNameField.getText());
            emp.setDepartment(DepartmentField.getText());
            emp.setDesignation(DesignationField.getText());
            emp.setSalary(Double.parseDouble(SalaryField.getText()));
            emp.setContactNumber(ContactField.getText());
            emp.setJoiningDate(Integer.parseInt(jTextField2.getText()));
            emp.setActive(jCheckBox1.isSelected());
            
           

            // Refresh JTable
            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            model.setValueAt(emp.getEmpId(), selectedRow, 0);
            model.setValueAt(emp.getEmpName(), selectedRow, 1);
            
            model.setValueAt(emp.getDepartment(), selectedRow, 2);
            model.setValueAt(emp.getDesignation(), selectedRow, 3);
            model.setValueAt(emp.getSalary(), selectedRow, 4);
            model.setValueAt(emp.getContactNumber(), selectedRow, 6);
            model.setValueAt(emp.getJoiningDate(), selectedRow, 5);
            model.setValueAt(emp.isActive(), selectedRow, 7);

            JOptionPane.showMessageDialog(this, "✅ Employee updated successfully!");
            
            loadStudentDataToTable3();
            loadStudentDataToTable2();
            ((DefaultTableModel) jTable1.getModel()).fireTableDataChanged();
            ((DefaultTableModel) jTable2.getModel()).fireTableDataChanged();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "⚠ Invalid input for salary!");
        }
    } else {
        JOptionPane.showMessageDialog(this, "⚠ Please select a row first!");
    }
    }//GEN-LAST:event_jButton5ActionPerformed

    /*
        This method is triggered when the user clicks on a row
        inside JTable1.
        
        Purpose:
        - To fetch data from the selected table row
        - To display that data into the corresponding input fields
          so the user can view or update employee details.
    */
    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        // TODO add your handling code here:
        int selectedRow = jTable1.getSelectedRow();
           DefaultTableModel model = (DefaultTableModel) jTable1.getModel();

           EmpIDField.setText(model.getValueAt(selectedRow, 0).toString());
           EmpNameField.setText(model.getValueAt(selectedRow, 1).toString());
           DepartmentField.setText(model.getValueAt(selectedRow, 2).toString());
           DesignationField.setText(model.getValueAt(selectedRow, 3).toString());
           SalaryField.setText(model.getValueAt(selectedRow, 4).toString());
           ContactField.setText(model.getValueAt(selectedRow, 6).toString());
           jTextField2.setText(model.getValueAt(selectedRow, 5).toString());
           jCheckBox1.setText(model.getValueAt(selectedRow, 7).toString());
           

           

    }//GEN-LAST:event_jTable1MouseClicked

    /*
        This button performs the DEQUEUE operation.
        
        Functionality:
        - Removes the employee from the front of the queue
        - Updates the employee table after deletion
    */

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
      
       dequeueEmployee();
       loadStudentDataToTable3();
       
       
    
    
    }//GEN-LAST:event_jButton6ActionPerformed

    /*
        This button handles the LOGOUT operation.
        
        A confirmation dialog is displayed
        asking the user if they want to log out.
    */
    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        // TODO add your handling code here:
        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to log out from the system?",
            "Confirm Logout",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
    );

    if (choice == JOptionPane.YES_OPTION) {
        Admin jf1 = new Admin();
        jf1.show();
        
        dispose();
    }
    }//GEN-LAST:event_jButton7ActionPerformed

    /*
        This button sorts the employee list
        based on employee NAME using Selection Sort.
        
        After sorting, the table is refreshed
        to show updated order.
    */
    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        // TODO add your handling code here:
        EmployeeController.SelectionSortByName(employeeList);

    // Reload the table after sorting
         loadStudentDataToTable3();
    }//GEN-LAST:event_jButton8ActionPerformed

     /*
        This button sorts the employee list
        based on DEPARTMENT using Selection Sort.
        
        The table is reloaded after sorting.
    */
    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
        // TODO add your handling code here:
        EmployeeController.SelectionSortByDepartment(employeeList);

    // Reload the table after sorting
         loadStudentDataToTable3();
    }//GEN-LAST:event_jButton9ActionPerformed

    /*
        This button sorts the employee list
        based on JOINING YEAR using Bubble Sort.
        
        Sorting helps organize employees
        in chronological order.
    */
    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
        // TODO add your handling code here:
        EmployeeController.bubbleSortByJoiningYear(employeeList);

    // Reload the table after sorting
         loadStudentDataToTable3();
    }//GEN-LAST:event_jButton10ActionPerformed

    /*
        This button performs a BINARY SEARCH
        on the employee table.
        
        Search can be performed using:
        - Employee Name
        - Department
        - Joining Year
    */

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
    // TODO add your handling code here:
    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    String key = jTextField1.getText().trim();

    if (key.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Enter ID, Name, Department or Joining Year");
        return;
    }

    // Clear table
    model.setRowCount(0);

    boolean found = false;

    for (Employee emp : employeeList) {

        if (emp.getEmpId().equalsIgnoreCase(key) ||
            emp.getEmpName().equalsIgnoreCase(key) ||
            emp.getDepartment().equalsIgnoreCase(key) ||
            String.valueOf((char) emp.getJoiningDate()).equals(key)) {

            model.addRow(new Object[]{
                emp.getEmpId(),
                emp.getEmpName(),
                emp.getDepartment(),
                emp.getDesignation(),
                emp.getSalary(),
                emp.getJoiningDate(),
                emp.getContactNumber(),
                emp.isActive()
            });

            found = true;
            break; // remove this if you want multiple matches
        }
    }

    if (!found) {
        JOptionPane.showMessageDialog(this, "Employee not found");
        loadStudentDataToTable3(); // reload all data
    }

    
    }//GEN-LAST:event_jButton11ActionPerformed

    /*
        This button navigates the user
        back to the Employee Dashboard screen.
    */
    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        EmployeeDashboard ED = new EmployeeDashboard();
        ED.show();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jTable2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable2MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jTable2MouseClicked

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
        // TODO add your handling code here:
        loadStudentDataToTable3();
        jTextField1.setText("");
    }//GEN-LAST:event_jLabel2MouseClicked

   /*
        Main method of the application.
        It sets the Nimbus Look and Feel
        and launches the Employee Management System.
    */

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new EmpManagementSystem().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField ContactField;
    private javax.swing.JTextField DepartmentField;
    private javax.swing.JTextField DesignationField;
    private javax.swing.JTextField EmpIDField;
    private javax.swing.JTextField EmpNameField;
    private javax.swing.JTextField SalaryField;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    // End of variables declaration//GEN-END:variables
  
}