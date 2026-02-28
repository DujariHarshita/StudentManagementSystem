package com.sms.main;

import java.util.List;
import java.util.Scanner;

import com.sms.dao.StudentDAO;
import com.sms.doa.impl.PostgreSQLStudentDAO;
import com.sms.exception.InvalidStudentDataException;
import com.sms.model.Student;

public class StudentManagementSystem {

    private static void validate(Student student) throws InvalidStudentDataException {

        if (student.getName() == null || student.getName().isEmpty() || student.getName().matches("\\d+")) {
            throw new InvalidStudentDataException("Invalid Name!");
        }

        if (!student.getEmail().contains("@")) {
            throw new InvalidStudentDataException("Invalid Email!");
        }

        if (student.getAge() <= 0) {
            throw new InvalidStudentDataException("Age must be positive!");
        }

        if (!student.getMobile().matches("\\d{10}")) {
            throw new InvalidStudentDataException("Mobile must contain exactly 10 digits!");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new PostgreSQLStudentDAO();

        while (true) {

            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Email by Mobile");
            System.out.println("4. Delete Student by ID");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Name: ");
                        String name = sc.nextLine();

                        System.out.print("Email: ");
                        String email = sc.nextLine();

                        System.out.print("Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Mobile: ");
                        String mobile = sc.nextLine();

                        Student s = new Student(name, email, age, mobile);
                        validate(s);
                        dao.addStudent(s);
                        break;

                    case 2:
                        List<Student> list = dao.getAllStudents();
                        for (Student st : list) {
                            System.out.println(st.getId() + " | " +
                                    st.getName() + " | " +
                                    st.getEmail() + " | " +
                                    st.getAge() + " | " +
                                    st.getMobile());
                        }
                        break;

                    case 3:
                        System.out.print("Enter Mobile Number: ");
                        String mobileToUpdate = sc.nextLine();

                        if (!mobileToUpdate.matches("\\d{10}")) {
                            throw new InvalidStudentDataException("Mobile must contain exactly 10 digits!");
                        }

                        System.out.print("Enter New Email: ");
                        String newEmail = sc.nextLine();

                        if (!newEmail.contains("@")) {
                            throw new InvalidStudentDataException("Invalid Email!");
                        }

                        dao.updateEmailByMobile(mobileToUpdate, newEmail);
                        break;

                    case 4:
                        System.out.print("Enter ID to delete: ");
                        int id = sc.nextInt();
                        dao.deleteStudent(id);
                        break;

                    case 5:
                        System.out.println("Exiting...");
                        System.exit(0);

                    default:
                        System.out.println("Invalid Choice!");
                }

            } catch (InvalidStudentDataException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}