package demo;
import java.util.Scanner;

public class PangramCheck {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        int count = 0;

        for (char ch = 'a'; ch <= 'z'; ch++) {
            boolean found = false;

            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);

                if (c == ch || c == ch - 32) {
                    found = true;
                    break;
                }
            }

            if (found) {
                count++;
            }
        }

        if (count == 26)
            System.out.println("Pangram");
        else
            System.out.println("Not Pangram");
    }
}

