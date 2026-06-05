package demo;

public class MaxRowSum {
    public static void main(String[] args) {

        int[][] arr = {
            {3, 5, 1},
            {2, 8, 4},
            {1, 2, 9}
        };

        int maxSum = Integer.MIN_VALUE;
        int rowIndex = -1;

        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = 0; j < arr[i].length; j++) {
                sum += arr[i][j];
            }

            if (sum > maxSum) {
                maxSum = sum;
                rowIndex = i;
            }
        }

        System.out.println("Row with maximum sum: " + rowIndex);
        System.out.println("Maximum sum: " + maxSum);
    }
}