package com.sms.util;

import java.sql.Connection;
import java.sql.Statement;

public class CreateTable {

    public static void main(String[] args) {
        try (Connection con = DBUtil.getConnection();
             Statement stmt = con.createStatement()) {

            String query = "CREATE TABLE IF NOT EXISTS students ("
                    + "id SERIAL PRIMARY KEY, "
                    + "name VARCHAR(50) NOT NULL, "
                    + "email VARCHAR(100) NOT NULL, "
                    + "age INT NOT NULL, "
                    + "mobile VARCHAR(10) NOT NULL)";

            stmt.executeUpdate(query);
            System.out.println("Students table created successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}