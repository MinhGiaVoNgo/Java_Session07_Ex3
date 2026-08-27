package vn.edu.rikkei.session07.ex03;

public class Main {
    public static void main(String[] args) {
        Employee[] team = new Employee[3];
        team[0] = new Employee("EMP-001", "Trần Văn Bình", 5_000_000.0, 2.5, 800_000.0);
        team[1] = new Employee("EMP-002", "Lê Thị Hoa", 5_000_000.0, 3.0, 1_000_000.0);
        team[2] = new Employee("EMP-003", "Phạm Minh Đức", 6_000_000.0, 2.2, 900_000.0);

        System.out.println("--- DANH SÁCH PHIẾU LƯƠNG NHÂN VIÊN RIKKEI HR ---");
        for (Employee employee : team) {
            employee.displayPayrollTicket();
            System.out.println();
        }
    }
}
