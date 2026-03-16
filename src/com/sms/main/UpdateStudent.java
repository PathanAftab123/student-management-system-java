package com.sms.main;

import com.sms.db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateStudent {

    public static void main(String[] args) {

        String query = "update students set name=?, email=?, course=? where id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, "Aaftab Khan");
            ps.setString(2, "aftabkhan@gmail.com");
            ps.setString(3, "BSc Computer Science");
            ps.setInt(4, 1);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Updated Successfully");
            } else {
                System.out.println("Student Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}