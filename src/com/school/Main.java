package com.school;

class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the School Management System");

        Student[] student = new Student[2];

        student[0] = new Student("Alice");
        student[1] = new Student("Bob");
        for (Student s : student) {
            s.displayDetails();
            System.out.println();
        }
        Course[] course = new Course[2];
        course[0] = new Course("Mathematics");
        course[1] = new Course("Science");
        for (Course c : course) {
            c.displayDetails();
            System.out.println();
        }


         System.out.println("Thank you for using the School Management System");
    }
}