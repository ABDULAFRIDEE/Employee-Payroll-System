package employee.payrollsystem;

import java.sql.*;

public class PayrollOperations {

    // Save employee (check duplicates by ID, email, or phone)
    public static void saveEmployee(Employee emp) {
        String checkQuery = "SELECT * FROM employee WHERE id=? OR email=? OR phone=?";
        String insertQuery = "INSERT INTO employee(id, name, designation, email, phone, basic_salary, hra, da, tax, net_salary, days_worked) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement checkPst = con.prepareStatement(checkQuery);
             PreparedStatement insertPst = con.prepareStatement(insertQuery)) {

            checkPst.setInt(1, emp.getId());
            checkPst.setString(2, emp.getEmail());
            checkPst.setString(3, emp.getPhone());
            ResultSet rs = checkPst.executeQuery();

            if (rs.next()) {
                System.out.println("❌ Employee with same ID, email, or phone already exists.");
                return;
            }

            insertPst.setInt(1, emp.getId());
            insertPst.setString(2, emp.getName());
            insertPst.setString(3, emp.getDesignation());
            insertPst.setString(4, emp.getEmail());
            insertPst.setString(5, emp.getPhone());
            insertPst.setDouble(6, emp.getBasicSalary());
            insertPst.setDouble(7, emp.getHra());
            insertPst.setDouble(8, emp.getDa());
            insertPst.setDouble(9, emp.getTax());
            insertPst.setDouble(10, emp.getNetSalary());
            insertPst.setInt(11, emp.getDaysWorked());
            insertPst.executeUpdate();

            System.out.println("Employee Saved Successfully!");

        } catch (Exception e) {
            System.out.println("Error while saving employee: " + e.getMessage());
        }
    }

    // View all employees
    public static void showAllEmployees() {
        String query = "SELECT * FROM employee";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            System.out.println("\n--- Employee Payroll Records ---");
            System.out.printf("%-5s %-20s %-20s %-25s %-15s %-10s %-10s %-10s %-10s %-5s%n",
                    "ID", "Name", "Designation", "Email", "Phone", "Basic", "HRA", "DA", "Net", "Days");
            System.out.println("-----------------------------------------------------------------------------------------------------------");

            while (rs.next()) {
                System.out.printf("%-5d %-20s %-20s %-25s %-15s %-10.2f %-10.2f %-10.2f %-10.2f %-5d%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("designation"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getDouble("basic_salary"),
                        rs.getDouble("hra"),
                        rs.getDouble("da"),
                        rs.getDouble("net_salary"),
                        rs.getInt("days_worked"));
            }

        } catch (Exception e) {
            System.out.println("❌ Error while fetching records: " + e.getMessage());
        }
    }

    // Update employee (salary and days worked)
    public static void updateEmployee(int id, double basic, int days) {
        String query = "UPDATE employee SET basic_salary=?, days_worked=? WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            double hra = 0.10 * basic;
            double da = 0.15 * basic;
            double tax = 0.05 * basic;
            double net = ((basic / 30) * days) + hra + da - tax;

            pst.setDouble(1, basic);
            pst.setInt(2, days);
            pst.setInt(3, id);

            int rows = pst.executeUpdate();
            if (rows > 0) System.out.println(" Employee updated successfully!");
            else System.out.println(" Employee ID not found.");

        } catch (Exception e) {
            System.out.println(" Error while updating: " + e.getMessage());
        }
    }

    // Delete employee
    public static void deleteEmployee(int id) {
        String query = "DELETE FROM employee WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, id);
            int rows = pst.executeUpdate();
            if (rows > 0) System.out.println(" Employee deleted successfully!");
            else System.out.println(" Employee ID not found.");

        } catch (Exception e) {
            System.out.println(" Error while deleting: " + e.getMessage());
        }
    }

    // Search by name
    public static void searchEmployeeByName(String name) {
        String query = "SELECT * FROM employee WHERE LOWER(name) LIKE ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setString(1, "%" + name.trim().toLowerCase() + "%");
            ResultSet rs = pst.executeQuery();

            boolean found = false;
            System.out.println("\n--- Search Results ---");
            System.out.printf("%-5s %-20s %-20s %-25s %-15s %-10s %-10s %-10s %-10s %-5s%n",
                    "ID", "Name", "Designation", "Email", "Phone", "Basic", "HRA", "DA", "Net", "Days");
            System.out.println("-----------------------------------------------------------------------------------------------------------");

            while (rs.next()) {
                found = true;
                System.out.printf("%-5d %-20s %-20s %-25s %-15s %-10.2f %-10.2f %-10.2f %-10.2f %-5d%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("designation"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getDouble("basic_salary"),
                        rs.getDouble("hra"),
                        rs.getDouble("da"),
                        rs.getDouble("net_salary"),
                        rs.getInt("days_worked"));
            }

            if (!found) System.out.println(" No employee found with that name.");

        } catch (Exception e) {
            System.out.println(" Error while searching: " + e.getMessage());
        }
    }
}
