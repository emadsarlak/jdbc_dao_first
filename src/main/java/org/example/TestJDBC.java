package org.example;

import java.sql.*;

public class TestJDBC {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/project_1"; // جایگزینی با نام دیتابیس شما
        String user = "root"; // نام کاربری دیتابیس
        String password = "emad1356"; // رمز عبور دیتابیس

        try {
            // 1. ایجاد اتصال
            Connection connection = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to the database!");

            // 2. ایجاد یک statement برای INSERT
            Statement statement = connection.createStatement();

            // 3. INSERT یک رکورد جدید
            String insertSQL = "INSERT INTO customers (name, email) VALUES ('John Doe', 'john.doe@example.com')";
            int rowsInserted = statement.executeUpdate(insertSQL);
            System.out.println(rowsInserted + " row(s) inserted.");

            // 4. SELECT و نمایش تمام رکوردها
            String selectSQL = "SELECT * FROM customers";
            ResultSet resultSet = statement.executeQuery(selectSQL);

            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String email = resultSet.getString("email");
                System.out.println("ID: " + id + ", Name: " + name + ", Email: " + email);
            }

            // 5. بستن اتصال
            connection.close();
        } catch (SQLException e) {
            System.out.println("Connection failed!");
            e.printStackTrace();
        }
    }
}