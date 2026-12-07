

package org.example;

public class App {

    public static void main(String[] args) {

        String studentName = "Vamshi";
        int rollNumber = 101;

        int java = 85;
        int dbms = 90;
        int devops = 88;

        int total = java + dbms + devops;
        double average = total / 3.0;

        System.out.println("================================");
        System.out.println("     STUDENT MANAGEMENT SYSTEM");
        System.out.println("================================");

        System.out.println("Student Name: " + studentName);
        System.out.println("Roll Number: " + rollNumber);

        System.out.println("\nSubject Marks:");
        System.out.println("Java: " + java);
        System.out.println("DBMS: " + dbms);
        System.out.println("DevOps: " + devops);

        System.out.println("\nTotal Marks: " + total);
        System.out.println("Average Marks: " + average);

        System.out.println("================================");
    }
}
