package com.sms.main;

import com.sms.db.DBConnection;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewStudents {

    public static void main(String[] args) {

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement()) {

            String query = "select * from students";

            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                String course = rs.getString("course");

                System.out.println(id + " " + name + " " + email + " " + course);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}