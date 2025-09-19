package com.mycompany.employeedetails;
public class EmployeeDetails {

    public static void main(String[] args) {
       String name = "John Doe";
        int id = 101;
        double salary = 25000;
        double annualSalary = salary * 12;

        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Monthly Salary: " + salary);
        System.out.println("Annual Salary: " + annualSalary);
    }
}