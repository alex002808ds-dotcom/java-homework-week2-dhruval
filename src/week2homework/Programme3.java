package week2homework;

public class Programme3 {
    int a= 10;
    static int b =20;

    public void m3(){
        System.out.println( "The value for a =" + a);


    }
    public static void m4(){
        System.out.println(" The value for b =" + b);

    }

    public static void main(String[] args) {
        Programme3 obj = new Programme3();
        obj.m3();
        m4();

    }
}
