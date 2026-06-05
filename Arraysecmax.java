package demo;

import java.util.Scanner;

public class Arraysecmax {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int max = Integer.MIN_VALUE;
        int secondMax= Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (a[i] > max) {
                secondMax = max;
                max = a[i];
            } else if (a[i] > max && a[i] < secondMax) {
                secondMax = a[i];
            }
        }

        System.out.println("Second maximum element: " + secondMax);

        sc.close();
    }
}