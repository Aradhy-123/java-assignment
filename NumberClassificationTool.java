import java.util.*;
class NumberClassificationTool {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int num = sc.nextInt();
        if (num > 0) {
            System.out.println(num + " is Positive.");
        } else if (num < 0) {
            System.out.println(num + " is Negative.");
        } else {
            System.out.println(num + " is Zero.");
        }
        if (num % 2 == 0) {
            System.out.println(num + " is Even.");
        } else {
            System.out.println(num + " is Odd.");
        }
        if (num % 5 == 0 && num % 7 == 0) {
            System.out.println(num + " is divisible by both 5 and 7.");
        } else {
            System.out.println(num + " is NOT divisible by both 5 and 7.");
        }
        sc.close();
    }
}