/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import java.util.LinkedList;
import Model.*;
import View.*;
import View.EmpManagementSystem;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author mdras
 */
public class EmployeeController extends JFrame{

    
    
    final int Size = 10;
    String[][] queue = new String[Size][8];
    String[][] stack = new String[Size][4];
    int front = -1;
    int rear = -1;
    int top = -1;
    
    
    
    public void enqueueEmployee(
        String empId,
        String empName,
        String department,
        String designation,
        double salary,
        int joiningYear,
        String contactNumber
   
) {

    // Queue overflow
    if (rear == Size - 1) {
        JOptionPane.showMessageDialog(this, "⚠ Employee Queue is Full!");
        return;
    }

    // First insertion
    if (front == -1) {
        front = 0;
    }

    rear++;

    // Store employee data in queue
    queue[rear][0] = empId;
    queue[rear][1] = empName;
    queue[rear][2] = department;
    queue[rear][3] = designation;
    queue[rear][4] = String.valueOf(salary);
    queue[rear][5] = String.valueOf(joiningYear);
    queue[rear][6] = contactNumber;
    

    JOptionPane.showMessageDialog(this,
            "✅ Employee added using ENQUEUE\nID: " + empId);
}
    
    public static void SelectionSortByName(LinkedList<Employee> list){
        int size =list.size();
        int step;
        for(step = 0; step < size -1; step++ ){
            int min_idx=step;
            
            for(int i=step+1; i<size; i++){
                if(list.get(i).getEmpName().compareToIgnoreCase(list.get(min_idx).getEmpName())<0){
                    min_idx=i;
                }
            }
            
            Employee temp = list.get(step);
            
            list.set(step, list.get(min_idx));
            
            list.set(min_idx,temp);
        }
    }
    
    public static void SelectionSortByDepartment(LinkedList<Employee> list){
        int size =list.size();
        int step;
        for(step = 0; step < size -1; step++ ){
            int min_idx=step;
            
            for(int i=step+1; i<size; i++){
                if(list.get(i).getDepartment().compareToIgnoreCase(list.get(min_idx).getDepartment())<0){
                    min_idx=i;
                }
            }
            
            Employee temp = list.get(step);
            
            list.set(step, list.get(min_idx));
            
            list.set(min_idx,temp);
        }
    }
    
    public static void bubbleSortByJoiningYear(LinkedList<Employee> list) {
        int n = list.size();
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;

            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j).getJoiningDate() > list.get(j + 1).getJoiningDate()) {
                    // Swap
                    Employee temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                    swapped = true;
                }
            }

            if (!swapped) {
                break; // already sorted
            }
        }
    }
    
   
    
    
 public static int binarySearchEmployee(DefaultTableModel model, String key) {

    int low = 0;
    int high = model.getRowCount() - 1;

    boolean isYear = key.matches("\\d+"); // check if numeric

    while (low <= high) {
        int mid = (low + high) / 2;
        int cmp;

        if (isYear) {
            // Search by Joining Year (column 5)
            int midYear = Integer.parseInt(model.getValueAt(mid, 5).toString());
            int searchYear = Integer.parseInt(key);
            cmp = Integer.compare(midYear, searchYear);

        } else {
            // Search by Name OR Department
            String midName = model.getValueAt(mid, 1).toString();
            String midDept = model.getValueAt(mid, 2).toString();

            if (midName.equalsIgnoreCase(key) || midDept.equalsIgnoreCase(key)) {
                return mid;
            }

            // Binary decision based on Name
            cmp = midName.compareToIgnoreCase(key);
        }

        if (cmp == 0) return mid;
        else if (cmp < 0) low = mid + 1;
        else high = mid - 1;
    }
    return -1;
}






    
    
    
}
