package week2homework;

public class Programme1 {
    int a = 10;
    int b = 20;
    int c = 30;

    public void m1() {
        System.out.println("a " + a);
        System.out.println("b " + b);
        System.out.println("The value for c: " + c);
    }

    public static void main(String[] args) {

        Programme1 obj = new Programme1();
        obj.m1();
    }
}
