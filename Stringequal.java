package demo;
import java.util.Scanner;

public class Stringequal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 1st String:");
        String s1 = sc.nextLine();

        System.out.println("Enter 2nd String:");
        String s2 = sc.nextLine();

        if (s1.equals(s2)) {
            System.out.println("Strings are Equal");
        } else {
            System.out.println("Strings are Not Equal");
        }

        sc.close();
    }
}
