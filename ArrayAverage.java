package demo;
import java.util.Scanner;
public class ArrayAverage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        int sum = 0;
        int avg = 0;
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println("Array elements are:");
        for (int i = 0; i < n; i++) {
            System.out.println(a[i]);
            sum = sum + a[i];
            avg=sum/n;
        }
        System.out.println("Average of array elements: " + avg);
        sc.close();
    }
}