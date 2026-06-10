package ru.netology.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SQLHelper {

    private SQLHelper() {
    }

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/app",
                "app",
                "pass"
        );
    }

    public static String getPaymentStatus() {
        String status = null;

        String query = "SELECT status " +
                "FROM payment_entity " +
                "ORDER BY created DESC " +
                "LIMIT 1";

        try (
                Connection conn = getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(query)
        ) {
            if (rs.next()) {
                status = rs.getString("status");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return status;
    }

    public static String getCreditStatus() {
        String status = null;

        String query = "SELECT status " +
                "FROM credit_request_entity " +
                "ORDER BY created DESC " +
                "LIMIT 1";

        try (
                Connection conn = getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(query)
        ) {
            if (rs.next()) {
                status = rs.getString("status");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return status;
    }

    public static void cleanDatabase() {
        try (
                Connection conn = getConnection();
                Statement stmt = conn.createStatement()
        ) {
            stmt.executeUpdate("DELETE FROM order_entity");
            stmt.executeUpdate("DELETE FROM payment_entity");
            stmt.executeUpdate("DELETE FROM credit_request_entity");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}