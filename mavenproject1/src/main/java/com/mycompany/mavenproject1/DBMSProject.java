
package com.mycompany.mavenproject1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBMSProject {

    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:5432/postgres";
        String user = "postgres";
        String password = System.getenv("DB_PASSWORD");

if (password == null || password.isEmpty()) {
    System.out.println("DB_PASSWORD is missing!");
    return;
}

        try {
            Connection con = DriverManager.getConnection(
                url, user, password 
            );

            System.out.println("Connected to PostgreSQL successfully!");

            con.close();

        } catch (SQLException e) {
            System.out.println("Connection failed!");
            System.out.println(e.getMessage());
        }
    }
}
