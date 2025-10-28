package week2homework;

import java.util.Scanner;

public class Programme13 {
    public static void main(String[] args) {
        Scanner obj =new Scanner(System.in);

        System.out.print("Enter first number: ");
        double num1 = obj.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = obj.nextDouble();

        System.out.print("Enter third number: ");
        double num3 = obj.nextDouble();

        double average= (num1 + num2 + num3) /3;



        System.out.println("Average = " +  average);

        obj.close();
    }
}
