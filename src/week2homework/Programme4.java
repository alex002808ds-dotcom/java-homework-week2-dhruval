package week2homework;

public class Programme4 {
    int a =10;
    int b =20;

    static int c= 10;
    static int d= 20;

    public void m1() {
        System.out.println( "int a =" + a);
        System.out.println( "int b =" + b);
    }
    public static void m2(){
        System.out.println( "static int c =" + c);
        System.out.println( "static int d =" + d);
    }

    public static void main(String[] args) {
        Programme4 obj = new Programme4();
        obj.m1();
        m2();
    }
}




