import java.util.*;
class MultiplyBySeven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int result = (num << 3) - num;
        System.out.println("Result = " + result);
        sc.close();
    }
}