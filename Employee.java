package employee.payrollsystem;

public class Employee {
    private int id; // Unique ID
    private String name;
    private String designation;
    private String email;
    private String phone;
    private double basicSalary;
    private double hra, da, tax, netSalary;
    private int daysWorked;

    public Employee(int id, String name, String designation, String email, String phone, double basicSalary, int daysWorked) {
        this.id = id;
        this.name = name.trim();
        this.designation = designation.trim();
        this.email = email.trim().toLowerCase();
        this.phone = phone.trim();
        this.basicSalary = basicSalary;
        this.daysWorked = daysWorked;
        calculateSalary();
    }

    private void calculateSalary() {
        hra = 0.10 * basicSalary;
        da = 0.15 * basicSalary;
        tax = 0.05 * basicSalary;
        netSalary = ((basicSalary / 30) * daysWorked) + hra + da - tax;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getDesignation() { return designation; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public double getBasicSalary() { return basicSalary; }
    public double getHra() { return hra; }
    public double getDa() { return da; }
    public double getTax() { return tax; }
    public double getNetSalary() { return netSalary; }
    public int getDaysWorked() { return daysWorked; }
}
