package week2homework;

import java.util.Scanner;

public class Programme9 {
    public static void main(String[] args) {
        Scanner obj =new Scanner(System.in);
        System.out.println( "Enter string in uppercase: ");
        String uppercase = obj.nextLine();
        String lowercase = uppercase.toLowerCase();

        System.out.println("String lowercase:" + lowercase);
        obj.close();

    }
}
