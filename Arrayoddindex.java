package demo;
import java.util.Scanner;
public class Arrayoddindex {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Elements at odd index positions:");
        for (int i = 1; i < n; i += 2) { 
            System.out.print(a[i] + " ");
        }

        sc.close();
    }
}
