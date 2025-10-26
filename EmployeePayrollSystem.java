package employee.payrollsystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class EmployeePayrollSystem {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        if (!login()) {
            System.out.println("❌ Invalid credentials. Exiting...");
            return;
        }

        int choice = -1;
        do {
            System.out.println("\n=== Employee Payroll System ===");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Search Employee by Name");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            String input = sc.nextLine();
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input! Enter a number 1-6.");
                continue;
            }

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> PayrollOperations.showAllEmployees();
                case 3 -> updateEmployee();
                case 4 -> deleteEmployee();
                case 5 -> searchEmployee();
                case 6 -> System.out.println("👋 Exiting... Goodbye!");
                default -> System.out.println("❌ Invalid Choice! Enter 1-6.");
            }
        } while (choice != 6);
    }

    private static boolean login() {
        System.out.println("=== Admin Login ===");
        System.out.print("Enter Username: ");
        String username = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement("SELECT * FROM admin WHERE username=? AND password=?")) {
            pst.setString(1, username);
            pst.setString(2, password);
            ResultSet rs = pst.executeQuery();
            return rs.next();
        } catch (Exception e) {
            System.out.println("❌ Login Error: " + e.getMessage());
            return false;
        }
    }

    private static void addEmployee() {
        int id = readInt("Employee ID");
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Designation: ");
        String designation = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();
        double basic = readDouble("Basic Salary");
        int days = readInt("Days Worked (0-30)");

        Employee emp = new Employee(id, name, designation, email, phone, basic, days);
        PayrollOperations.saveEmployee(emp);
    }

    private static void updateEmployee() {
        int id = readInt("Employee ID to update");
        double basic = readDouble("New Basic Salary");
        int days = readInt("New Days Worked (0-30)");
        PayrollOperations.updateEmployee(id, basic, days);
    }

    private static void deleteEmployee() {
        int id = readInt("Employee ID to delete");
        PayrollOperations.deleteEmployee(id);
    }

    private static void searchEmployee() {
        System.out.print("Enter Name to search: ");
        String name = sc.nextLine();
        PayrollOperations.searchEmployeeByName(name);
    }

    private static int readInt(String prompt) {
        int value;
        while (true) {
            System.out.print(prompt + ": ");
            try {
                value = Integer.parseInt(sc.nextLine());
                if (value < 0) System.out.println("❌ Enter a positive number.");
                else return value;
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid number. Try again.");
            }
        }
    }

    private static double readDouble(String prompt) {
        double value;
        while (true) {
            System.out.print(prompt + ": ");
            try {
                value = Double.parseDouble(sc.nextLine());
                if (value < 0) System.out.println("❌ Enter a positive number.");
                else return value;
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid number. Try again.");
            }
        }
    }
}
