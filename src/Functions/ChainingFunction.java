package Functions;

public class ChainingFunction {
    public static void main(String[] args) {
        //Chaining of Function

        fun1();
    }

    static void fun1() {
        fun2();
        System.out.println("Bye");
    }

    static void fun2() {
        fun3();
        System.out.println("Taufeek");
    }

    static void fun3() {
        System.out.println("Hii");
    }
}


