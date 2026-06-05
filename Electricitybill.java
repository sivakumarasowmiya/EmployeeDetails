package demo;
import java.util.Scanner;
public class Electricitybill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter units consumed: ");
        int units = sc.nextInt();
        double bill = 0;

        if (units <= 100) {
            bill = units * 1;
        } 
        else if (units <= 200) {
            bill = 100 * 1 + (units - 100) * 2;
        } 
        else {
            bill = 100 * 1 + 100 * 2 + (units - 200) * 3;
        }

        System.out.println("Electricity Bill = Rs. " + bill);
    }
}

