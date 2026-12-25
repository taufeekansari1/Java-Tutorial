package Functions.Methods;

import java.util.Scanner;

public class StringExample2 {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name = sc.next();
        String personalised = myGreet(name);
        System.out.println(personalised);
    }

    static String myGreet(String name) {
        String message = "Hello " +name;
        return message;
    }

    public static class Methods1 {
        public static void printJava(){
            System.out.println("Hello Java");
        }

        public static void printName(String name){
            System.out.println(name);
        }
        public static void main(String[] args){
            //METHODS
            printJava();
            printJava();
            printJava();
            printName("Taufeek");

        }
    }
}
