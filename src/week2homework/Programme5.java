package week2homework;

public class Programme5 {
    //addition method
    public void add(int a, int b) {
        System.out.println("Addition:" + a + "+" + b + "=" + (a + b));
    }

    //Subtraction method
    public void sub(int a, int b) {
        System.out.println("Subtraction:" + a + "-" + b + "=" + (a - b));
    }

    public static void mult(int a, int b) {
        System.out.println("Multiply:" + a + "*" + b + "=" + (a * b));
    }

    public static void div(int a, int b) {
        System.out.println("Division:" + a + "/" + b + "=" + (a / b));
    }

    public static void main(String[] args) {
        Programme5 obj = new Programme5();
        obj.add(10,5);
        obj.sub(10,5);

        mult(10,5);
        div(10,5);

    }

}
