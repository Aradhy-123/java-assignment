import java.util.*;
class SmartBillingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter item price: ");
        double price = sc.nextDouble();
        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();
        double totalBill = price * quantity;
        double discount = 0;
        if (totalBill >= 2000) {
            if (totalBill >= 5000) {
                discount = 0.10 * totalBill;
            } else {
                discount = 0.05 * totalBill;
            }
        }
        double discountedAmount = totalBill - discount;
        double gst = 0.18 * discountedAmount;
        double finalAmount = discountedAmount + gst;
        System.out.println("\n--- Bill Summary ---");
        System.out.println("Total Bill (before discount): " + totalBill);
        System.out.println("Discount Applied: " + discount);
        System.out.println("Amount after Discount: " + discountedAmount);
        System.out.println("GST (18%): " + gst);
        System.out.println("Final Payable Amount: " + finalAmount);
        sc.close();
    }
}