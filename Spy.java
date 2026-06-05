package demo;

import java.util.Scanner;

public class SpyNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int original = num;
        int sum = 0;
        int product = 1;

        while(num > 0) {
            int digit = num % 10;  
            sum += digit;         
            product *= digit;      
            num = num / 10;         
        }

        if(sum == product) {
            System.out.println(original + " is a Spy Number");
        } else {
            System.out.println(original + " is NOT a Spy Number");
        }
    }
}
