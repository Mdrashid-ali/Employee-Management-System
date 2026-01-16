/*
 * This class acts as the Controller for Employee-related operations.
 * It manages employee data using Queue and Stack,
 * and provides sorting and searching algorithms.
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

    
    /* ===================== SORTING ALGORITHMS ===================== */

    /**
     * Selection Sort by Employee Name
     * Sorts employees in ascending alphabetical order of name
     */
    public static void SelectionSortByName(LinkedList<Employee> list){
        int size =list.size();
        int step;
        // Loop through list elements
        for(step = 0; step < size -1; step++ ){
            int min_idx=step;
            
            // Find minimum element
            for(int i=step+1; i<size; i++){
                if(list.get(i).getEmpName().compareToIgnoreCase(list.get(min_idx).getEmpName())<0){
                    min_idx=i;
                }
            }
            
            // Swap elements
            Employee temp = list.get(step);
            
            list.set(step, list.get(min_idx));
            
            list.set(min_idx,temp);
        }
    }
    
     /**
     * Selection Sort by Department
     * Sorts employees alphabetically by department
     */
    public static void SelectionSortByDepartment(LinkedList<Employee> list){
        int size =list.size();
        int step;
        
        // Loop through list elements
        for(step = 0; step < size -1; step++ ){
            int min_idx=step;
            
            // Find department with minimum value
            for(int i=step+1; i<size; i++){
                if(list.get(i).getDepartment().compareToIgnoreCase(list.get(min_idx).getDepartment())<0){
                    min_idx=i;
                }
            }
            
            // Swap elements
            Employee temp = list.get(step);
            
            list.set(step, list.get(min_idx));
            
            list.set(min_idx,temp);
        }
    }
    
    /**
     * Bubble Sort by Joining Year
     * Sorts employees based on joining year in ascending order
     */
    public static void bubbleSortByJoiningYear(LinkedList<Employee> list) {
        int n = list.size();
        boolean swapped;

        // Perform bubble sort
        for (int i = 0; i < n - 1; i++) {
            swapped = false;

            for (int j = 0; j < n - i - 1; j++) {
                
                // Compare adjacent joining years
                if (list.get(j).getJoiningDate() > list.get(j + 1).getJoiningDate()) {
                    // Swap elements
                    Employee temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                    swapped = true;
                }
            }

            // Stop early if already sorted
            if (!swapped) {
                break; // already sorted
            }
        }
    }
    
   public static int binarySearchById(LinkedList<Employee> list, String keyId) {
    int low = 0, high = list.size() - 1;

    while (low <= high) {
        int mid = (low + high) / 2;
        int cmp = list.get(mid).getEmpId().compareToIgnoreCase(keyId);

        if (cmp == 0)
            return mid;
        else if (cmp < 0)
            low = mid + 1;
        else
            high = mid - 1;
    }
    return -1;
}

    public static int binarySearchByName(LinkedList<Employee> list, String keyName) {
    int low = 0, high = list.size() - 1;

    while (low <= high) {
        int mid = (low + high) / 2;
        int cmp = list.get(mid).getEmpName().compareToIgnoreCase(keyName);

        if (cmp == 0)
            return mid;
        else if (cmp < 0)
            low = mid + 1;
        else
            high = mid - 1;
    }
    return -1;
}

    
 public static int binarySearchByDepartment(LinkedList<Employee> list, String keyDept) {
    int low = 0, high = list.size() - 1;

    while (low <= high) {
        int mid = (low + high) / 2;
        int cmp = list.get(mid).getDepartment().compareToIgnoreCase(keyDept);

        if (cmp == 0)
            return mid;
        else if (cmp < 0)
            low = mid + 1;
        else
            high = mid - 1;
    }
    return -1;
}

 public static int binarySearchByJoiningYear(LinkedList<Employee> list, int year) {
    int low = 0, high = list.size() - 1;

    while (low <= high) {
        int mid = (low + high) / 2;

        if (list.get(mid).getJoiningDate() == year)
            return mid;
        else if (list.get(mid).getJoiningDate() < year)
            low = mid + 1;
        else
            high = mid - 1;
    }
    return -1;
}

    
}
