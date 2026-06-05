package demo;
import java.util.Scanner;

public class ArrayOdd {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Odd numbers in the array are:");
        for (int i = 0; i < n; i++) {
            if (a[i] % 2 != 0) {         
                System.out.print(a[i] + " ");
            }
        }

        sc.close();
    }
}

