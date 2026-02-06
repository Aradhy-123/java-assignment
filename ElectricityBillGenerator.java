import java.util.*;
class ElectricityBillGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter units consumed: ");
        int units = sc.nextInt();
        double billAmount;
        if (units <= 100) {
            billAmount = units * 2;
        } else if (units <= 200) {
            billAmount = (100 * 2) + ((units - 100) * 3);
        } else {
            billAmount = (100 * 2) + (100 * 3) + ((units - 200) * 5);
        }
        billAmount += 150;
        System.out.println("\n--- Electricity Bill ---");
        System.out.println("Units Consumed: " + units);
        System.out.println("Fixed Meter Charge: 150");
        System.out.println("Total Payable Amount: ₹" + billAmount);
        sc.close();
    }
}