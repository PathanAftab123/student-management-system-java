package com.sms.main;

import com.sms.db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddStudent {

    public static void main(String[] args) {

        String query = "insert into students(name,email,course) values(?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, "Aaftab");
            ps.setString(2, "aaftab@gmail.com");
            ps.setString(3, "BSc CS");

            ps.executeUpdate();

            System.out.println("Student Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}