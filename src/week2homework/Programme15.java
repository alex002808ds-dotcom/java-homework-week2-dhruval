package week2homework;

import java.util.Scanner;

public class Programme15 {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        System.out.print ("Enter first number");
        int a= obj.nextInt();

        System.out.print("Enter second number");
        int b= obj.nextInt();

        int temp = a;
        a = b;
        b = temp;

        System.out.println("After swapping");
        System.out.println("First number" + a);
        System.out.println("Second number" + b);
    }
}
