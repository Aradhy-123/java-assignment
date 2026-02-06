import java.util.*;
class QuotientWithoutDivision {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter dividend: ");
        int dividend = sc.nextInt();
        System.out.print("Enter divisor: ");
        int divisor = sc.nextInt();
        boolean negative = false;
        if (dividend < 0) {
            dividend = -dividend;
            negative = !negative;
        }
        if (divisor < 0) {
            divisor = -divisor;
            negative = !negative;
        }
        int quotient = 0;
        for (int i = 31; i >= 0; i--) {
            if ((dividend >> i) >= divisor) {
                dividend -= (divisor << i);
                quotient |= (1 << i);
            }
        }
        if (negative) {
            quotient = -quotient;
        }
        System.out.println("Quotient = " + quotient);
        sc.close();
    }
}