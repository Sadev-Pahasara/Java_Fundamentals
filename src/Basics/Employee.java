
package Basics;

import java.util.Scanner;

public class Employee {

    // Private variables
    private int ID;
    private String name;
    private double basic_salary;

    // Setters
    public void setID(int ID) {
        this.ID = ID;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBasicSalary(double basic_salary) {
        this.basic_salary = basic_salary;
    }

    // Getters
    public int getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public double getBasicSalary() {
        return basic_salary;
    }

    // Method to calculate annual salary
    public double calculateAnnualSalary() {
        return basic_salary * 12;
    }

    // Method to display employee details
    public void displayEmployeeDetails() {

        System.out.println("\n----- Employee Details -----");

        System.out.println("Employee ID: " + getID());
        System.out.println("Employee Name: " + getName());
        System.out.println("Basic Salary: " + getBasicSalary());
        System.out.println("Annual Salary: " + calculateAnnualSalary());
    }

    // Main method
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Employee emp = new Employee();

        // Get details from user
        System.out.print("Enter Employee ID: ");
        emp.setID(input.nextInt());
        input.nextLine();

        System.out.print("Enter Employee Name: ");
        emp.setName(input.nextLine());

        System.out.print("Enter Basic Salary: ");
        emp.setBasicSalary(input.nextDouble());

        // Display employee details
        emp.displayEmployeeDetails();

        input.close();
    }
}
