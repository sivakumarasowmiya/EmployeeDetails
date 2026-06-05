package demo;

import java.util.Scanner;

public class Arrayevenoddcount {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int evenCount = 0, oddCount = 0;

        for (int i = 0; i < n; i++) {
            if (a[i] % 2 == 0)
                evenCount++;
            else
                oddCount++;
        }

        System.out.println("Number of even elements: " + evenCount);
        System.out.println("Number of odd elements: " + oddCount);

        sc.close();
    }
}

