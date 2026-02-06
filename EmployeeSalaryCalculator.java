import java.util.*;
class EmployeeSalaryCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter basic salary: ");
        double basic = sc.nextDouble();
        double hra, da, pf, netSalary;
        if (basic >= 30000) {
            hra = 0.20 * basic;
            da = 0.15 * basic;
        } else {
            hra = 0.10 * basic;
            da = 0.08 * basic;
        }
        pf = 0.12 * basic;
        netSalary = basic + hra + da - pf;
        System.out.println("\n--- Salary Slip ---");
        System.out.println("Basic Salary: " + basic);
        System.out.println("HRA: " + hra);
        System.out.println("DA: " + da);
        System.out.println("PF Deduction: " + pf);
        System.out.println("Net Salary: " + netSalary);
        sc.close();
    }
}