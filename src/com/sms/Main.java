package com.sms;

import java.sql.*;
import java.util.Scanner;

public class Main {

    static final String URL = "jdbc:mysql://localhost:3306/student_db";
    static final String USER = "root";
    static final String PASSWORD = "050404";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Delete Student");
            System.out.println("4. Search Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addStudent(sc);
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    deleteStudent(sc);
                    break;

                case 4:
                    searchStudent(sc);
                    break;

                case 5:
                    System.out.println("Exiting... Bye 😄");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    public static void addStudent(Scanner sc) {

        try {
            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Department: ");
            String dept = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();

            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            String query =
                    "INSERT INTO students(id,name,department,age) VALUES (?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, dept);
            ps.setInt(4, age);

            ps.executeUpdate();

            System.out.println("Student Added Successfully!");

            con.close();

        } catch (java.sql.SQLIntegrityConstraintViolationException e) {
            System.out.println("Student ID already exists!");
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void viewStudents() {

        try {

            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM students");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("department") + " | " +
                                rs.getInt("age")
                );
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteStudent(Scanner sc) {

        try {

            System.out.print("Enter ID to delete: ");
            int id = sc.nextInt();

            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            String query = "DELETE FROM students WHERE id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Student Deleted Successfully!");
            else
                System.out.println("Student Not Found!");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void searchStudent(Scanner sc) {

        try {

            System.out.print("Enter ID to search: ");
            int id = sc.nextInt();

            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            String query = "SELECT * FROM students WHERE id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("department") + " | " +
                                rs.getInt("age")
                );

            } else {
                System.out.println("Student Not Found!");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}