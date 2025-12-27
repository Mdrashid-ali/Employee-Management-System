/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author mdras
 */
public class Employee {
    
    private String empId;
    public String empName;
    public String department;
    private String designation;
    private double salary;
    public int joiningYear;
    private String contactNumber;
    private boolean active; // Employment Status

    public Employee(String empId, String empName, String department, String designation, double salary, int joiningYear, String contactNumber, boolean active) {
        this.empId = empId;
        this.empName = empName;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
        this.joiningYear = joiningYear;
        this.contactNumber = contactNumber;
        this.active = active;
    }

    public Employee(String toString, String toString0, int parseInt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    // Getters and Setters
    public String getEmpId() { 
        return empId;
    }
    public String getEmpName() {
        return empName; 
    }
    public String getDepartment() {
        return department; 
    }
    public String getDesignation() {
        return designation; 
    }
    public double getSalary() {
        return salary; 
    }
    public int getJoiningDate() { 
        return joiningYear; 
    }
    public String getContactNumber() {
        return contactNumber; 
    }
    public boolean isActive() { 
        return active; 
    }

    public void setEmpId(String empId) { 
        this.empId = empId; 
    }
    
    public void setEmpName(String empName) { 
        this.empName = empName; 
    }
    public void setDepartment(String department) { 
        this.department = department; 
    }
    public void setDesignation(String designation) {
        this.designation = designation; 
    }
    public void setSalary(double salary) {
        this.salary = salary; 
    }
    public void setJoiningDate(int joiningYear) { 
        this.joiningYear = joiningYear;
    }
    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber; 
    }
    public void setActive(boolean active) { 
        this.active = active; 
    }
    
    @Override
    public String toString() {
        return "Employee ID: " + empId +
                "\nEmployee Name: " + empName +
                "\nDepartment: " + department +
                "\nDesignation: " + designation +
                "\nSalary: Rs" + salary  +
                "\nJoining Date: " + joiningYear +
                "\nContact Number: " + contactNumber +
                "\nStatus: " + active +"\n";
    }
    
}
