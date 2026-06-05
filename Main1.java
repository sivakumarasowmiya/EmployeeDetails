package demo;

import java.util.Scanner;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    int countVowels() {
        int count = 0;
        for (char ch : name.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(ch) != -1) {
                count++;
            }
        }
        return count;
    }

    String reverseName() {
        return new StringBuilder(name).reverse().toString();
    }
}

public class Main1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        sc.nextLine();

        Employee[] emp = new Employee[n];
        double totalSalary = 0;

        for (int i = 0; i < n; i++) {
            System.out.println("\nEmployee " + (i + 1));

            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();

            emp[i] = new Employee(id, name, salary);
            totalSalary += salary;
        }

        System.out.println("\nEmployee Details");

        for (Employee e : emp) {
            System.out.println("ID: " + e.id);
            System.out.println("Name: " + e.name);
            System.out.println("Salary: " + e.salary);
            System.out.println("Vowels: " + e.countVowels());
            System.out.println("Reverse Name: " + e.reverseName());
            System.out.println();
        }

        System.out.println("Total Salary: " + totalSalary);
        System.out.println("Average Salary: " + (totalSalary / n));

        sc.close();
    }
}