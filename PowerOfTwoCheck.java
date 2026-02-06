import java.util.*;
class PowerOfTwoCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        boolean isPowerOfTwo = (num > 0) && ((num & (num - 1)) == 0);
        System.out.println("Is " + num + " a power of 2? " + isPowerOfTwo);
        sc.close();
    }
}