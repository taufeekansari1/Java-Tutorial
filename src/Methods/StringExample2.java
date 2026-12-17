package Methods;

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
}
