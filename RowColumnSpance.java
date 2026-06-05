package demo;

import java.util.Scanner;

public class RowColumnSpance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

      
        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] a = new int[r][c];

      
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                a[i][j] = sc.nextInt();
            }
        }

       
        for (int i = 0; i < r; i++) {
            int rowSum = 0;
            for (int j = 0; j < c; j++) {
                rowSum += a[i][j];
            }
            System.out.println("Sum of row " + (i + 1) + " = " + rowSum);
        }

        // Column sum
        for (int j = 0; j < c; j++) {
            int colSum = 0;
            for (int i = 0; i < r; i++) {
                colSum += a[i][j];
            }
            System.out.println("Sum of column " + (j + 1) + " = " + colSum);
        }
    }
}
