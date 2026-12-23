package Functions;

public class Function1 {
    public static void main() {
        //Function Overloading

        int x = sum(2,4);
        System.out.println(x);

        int y = sum(5,6);
        System.out.println(y);

        int z = sum(2,4,6);
        System.out.println(z);

        double a = sum(2.4, 6.7);
        System.out.println(a);

        greet("Taufeek",25);
    }

    static int sum(int a, int b) {
        return(a+b);
    }

    static int sum(int a,int b, int c) {
        return(a+b+c);
    }

    static double sum(double a, double b) {
        return(a+b);
    }

    static void greet(String name, int age) {
        System.out.println("Hi " + name + ". Your age is " + age);
    }
}
