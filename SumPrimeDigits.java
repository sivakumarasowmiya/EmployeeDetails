package demo;
import java.util.Scanner;

public class SumPrimeDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int sum = 0;

        while (n > 0) {
            int d = n % 10;   // get last digit
            if (d == 2 || d == 3 || d == 5 || d == 7) {
                sum += d;
            }
            n = n / 10;       // remove last digit
        }

        System.out.println("Sum of prime digits = " + sum);
    }
}
