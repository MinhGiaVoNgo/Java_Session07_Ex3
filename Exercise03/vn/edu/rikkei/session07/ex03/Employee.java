package vn.edu.rikkei.session07.ex03;

import java.util.Locale;

public class Employee {
    private static final String BORDER = "+---------------------------------------------------------------------+";
    private static final String SEPARATOR = "|---------------------------------------------------------------------|";

    private String empId;
    private String empName;
    private double baseSalary;
    private double rate;
    private double allowance;

    public Employee(String empId, String empName, double baseSalary,
                    double rate, double allowance) {
        this.empId = empId;
        this.empName = empName;
        this.baseSalary = baseSalary;
        this.rate = rate;
        this.allowance = allowance;
    }

    public double calculateTotalSalary() {
        return (baseSalary * rate) + allowance;
    }

    public void displayPayrollTicket() {
        System.out.println(BORDER);
        printRow("PHIẾU LƯƠNG NHÂN VIÊN RIKKEI");
        System.out.println(BORDER);
        printRow(String.format("Mã NV: %-15s | Họ tên: %s", empId, empName));
        printRow(String.format(Locale.US,
                "Lương cơ bản: %,.2f VNĐ | Hệ số: %.2f", baseSalary, rate));
        printRow(String.format(Locale.US, "Phụ cấp: %,.2f VNĐ", allowance));
        System.out.println(SEPARATOR);
        printRow(String.format(Locale.US,
                "THU NHẬP THỰC LĨNH: %,.2f VNĐ", calculateTotalSalary()));
        System.out.println(BORDER);
    }

    private static void printRow(String content) {
        System.out.printf("| %-67s |%n", content);
    }
}
