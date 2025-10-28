package week2homework;

import java.util.Scanner;

public class Programme7 {

    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Enter the Tempurature in Fahrenheit: ");
            double Fahrenheit = scanner.nextDouble();
            double Celcius = (Fahrenheit -32)*5/9;
            System.out.println("Tempurature in Celcius=" + Fahrenheit + Celcius);
            scanner.close();


        }


}
