package day3.basic;

import java.util.Scanner;

public class Addition {
    public static void main(String[] args) {
     Scanner input = new Scanner(System.in);
        System.out.println("Enter First Number: ");
        int a = input.nextInt();
        System.out.println("Enter Second Number: ");
        int b = input.nextInt();
        int sum = a + b;
        System.out.println("sum of two numbers " + sum);
    }
}
