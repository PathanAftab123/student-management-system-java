package com.sms.main;

import com.sms.db.DBConnection;
import java.sql.*;
import java.util.Scanner;

public class MainMenu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Student Management System =====");
            System.out.println("1 Add Student");
            System.out.println("2 View Students");
            System.out.println("3 Update Student");
            System.out.println("4 Delete Student");
            System.out.println("5 Exit");

            System.out.print("Enter choice: ");
            int choice;
            if(sc.hasNextInt()){
                 choice = sc.nextInt();
                sc.nextLine();
            }else{
                System.out.println("Invalid input! Enter number.");
                sc.nextLine();
                continue;
            }

            try (Connection con = DBConnection.getConnection()) {

                switch (choice) {

                    case 1:

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Email: ");
                        String email = sc.next();

                        System.out.print("Enter Course: ");
                        String course = sc.nextLine();

                        String insertQuery = "insert into students(name,email,course) values(?,?,?)";

                        PreparedStatement ps1 = con.prepareStatement(insertQuery);
                        ps1.setString(1, name);
                        ps1.setString(2, email);
                        ps1.setString(3, course);

                        ps1.executeUpdate();

                        System.out.println("Student Added Successfully");
                        break;

                    case 2:

                        String selectQuery = "select * from students";

                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery(selectQuery);

                        while (rs.next()) {

                            System.out.println(
                                    rs.getInt("id") + " "
                                            + rs.getString("name") + " "
                                            + rs.getString("email") + " "
                                            + rs.getString("course"));
                        }

                        break;

                    case 3:
                        System.out.print("Enter Student ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();   // important

                        System.out.print("Enter New Name: ");
                        String newName = sc.nextLine();

                        System.out.print("Enter New Email: ");
                        String newEmail = sc.nextLine();

                        System.out.print("Enter New Course: ");
                        String newCourse = sc.nextLine();

                        String updateQuery = "update students set name=?,email=?,course=? where id=?";

                        PreparedStatement ps2 = con.prepareStatement(updateQuery);

                        ps2.setString(1, newName);
                        ps2.setString(2, newEmail);
                        ps2.setString(3, newCourse);
                        ps2.setInt(4, id);

                        ps2.executeUpdate();

                        System.out.println("Student Updated Successfully");

                        break;

                    case 4:

                        System.out.print("Enter Student ID: ");
                        int deleteId = sc.nextInt();

                        String deleteQuery = "delete from students where id=?";

                        PreparedStatement ps3 = con.prepareStatement(deleteQuery);
                        ps3.setInt(1, deleteId);

                        ps3.executeUpdate();

                        System.out.println("Student Deleted Successfully");

                        break;

                    case 5:

                        System.out.println("Exiting...");
                        System.exit(0);

                    default:

                        System.out.println("Invalid Choice");

                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}