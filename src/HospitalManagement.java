package src;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class HospitalManagement {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in);
             Connection connection = DBConnection.getConnection()) {
            if (connection == null) return;
            while (true) {
                System.out.println("\n1. Add patient  2. View patients  3. Add doctor  4. View doctors  5. Exit");
                String choice = read(scanner, "Choose an option");
                try {
                    switch (choice) {
                        case "1": addPatient(connection, scanner); break;
                        case "2": viewPatients(connection); break;
                        case "3": addDoctor(connection, scanner); break;
                        case "4": viewDoctors(connection); break;
                        case "5": return;
                        default: System.out.println("Invalid choice.");
                    }
                } catch (IllegalArgumentException | DateTimeParseException e) {
                    System.out.println("Invalid input. Check the requested format and try again.");
                } catch (SQLException e) {
                    System.out.println("Database operation failed. Check local configuration.");
                }
            }
        } catch (IllegalStateException | SQLException e) {
            System.out.println("Database configuration or input is unavailable.");
        }
    }

    private static String read(Scanner scanner, String prompt) {
        System.out.print(prompt + ": ");
        if (!scanner.hasNextLine()) throw new IllegalStateException("Input ended");
        String value = scanner.nextLine().trim();
        if (value.isEmpty()) throw new IllegalArgumentException("Empty input");
        return value;
    }

    private static int nonnegative(Scanner scanner, String prompt) {
        int value = Integer.parseInt(read(scanner, prompt));
        if (value < 0) throw new IllegalArgumentException("Negative value");
        return value;
    }

    private static void addPatient(Connection connection, Scanner scanner) throws SQLException {
        String name = read(scanner, "Name");
        int age = nonnegative(scanner, "Age");
        if (age > 130) throw new IllegalArgumentException("Invalid age");
        String gender = read(scanner, "Gender");
        String contact = read(scanner, "Contact");
        String history = read(scanner, "Medical history");
        LocalDate admission = LocalDate.parse(read(scanner, "Admission date (YYYY-MM-DD)"));
        LocalDate discharge = LocalDate.parse(read(scanner, "Discharge date (YYYY-MM-DD)"));
        if (discharge.isBefore(admission)) throw new IllegalArgumentException("Invalid date order");
        String sql = "INSERT INTO patients (name, age, gender, contact, medical_history, admission_date, discharge_date) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, name);
            stmt.setInt(2, age);
            stmt.setString(3, gender);
            stmt.setString(4, contact);
            stmt.setString(5, history);
            stmt.setDate(6, Date.valueOf(admission));
            stmt.setDate(7, Date.valueOf(discharge));
            stmt.executeUpdate();
        }
        System.out.println("Patient added.");
    }

    private static void addDoctor(Connection connection, Scanner scanner) throws SQLException {
        String name = read(scanner, "Name");
        String specialization = read(scanner, "Specialization");
        int experience = nonnegative(scanner, "Experience in years");
        String shift = read(scanner, "Shift timing");
        String sql = "INSERT INTO doctors (name, specialization, experience, shift_timing) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, name);
            stmt.setString(2, specialization);
            stmt.setInt(3, experience);
            stmt.setString(4, shift);
            stmt.executeUpdate();
        }
        System.out.println("Doctor added.");
    }

    private static void viewPatients(Connection connection) throws SQLException {
        try (PreparedStatement stmt = connection.prepareStatement(
                "SELECT patient_id, name, age, gender FROM patients");
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                System.out.println(rs.getInt("patient_id") + " | " + rs.getString("name")
                        + " | " + rs.getInt("age") + " | " + rs.getString("gender"));
            }
        }
    }

    private static void viewDoctors(Connection connection) throws SQLException {
        try (PreparedStatement stmt = connection.prepareStatement(
                "SELECT doctor_id, name, specialization FROM doctors");
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                System.out.println(rs.getInt("doctor_id") + " | " + rs.getString("name")
                        + " | " + rs.getString("specialization"));
            }
        }
    }
}
