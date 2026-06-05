package demo;

import java.util.Scanner;

public class WordCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        int count = 0;
        String[] words = s.trim().split("\\s+");

        if (!s.trim().isEmpty()) {
            count = words.length;
        }

        System.out.println("Number of words = " + count);
    }
}
