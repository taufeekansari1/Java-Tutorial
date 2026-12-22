package Questions;

import java.util.Scanner;
public class FindLargest {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a = sc.nextInt();
        System.out.print("Enter a number: ");
        int b = sc.nextInt();
        System.out.print("Enter a number: ");
        int c = sc.nextInt();

        if (a>b && a>c) {
            System.out.println("a is greatesr");
        } else if (b>a && b>c) {
            System.out.println("b is graetest");
        } else {
            System.out.println("c is greatest");
        }
    }
}
