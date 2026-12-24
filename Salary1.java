package day10;

import java.util.Scanner;

class Employee {

    // Instance variables
    String name;
    int employeeId;
    double basicSalary;
    String department;

    // Method to get employee details
    void getDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee Name: ");
        name = sc.nextLine();

        System.out.print("Enter Employee ID: ");
        employeeId = sc.nextInt();

        System.out.print("Enter Basic Salary: ");
        basicSalary = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter Department: ");
        department = sc.nextLine();
    }

    // Method to display employee details
    void display() {
        System.out.println("\n--- Employee Details ---");
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Department: " + department);
    }
}

public class Salary1 {

    public static void main(String[] args) {

        Employee e1 = new Employee();

        e1.getDetails();
        e1.display();
    }
}