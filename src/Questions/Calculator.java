package Questions;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int ans = 0;

        while (true) {

            System.out.println("Enter operator (+, -, *, /, %) or x to exit:");

            char op = sc.next().trim().charAt(0);

            if (op == 'x' || op == 'X') {
                System.out.println("Questions.Calculator closed");
                break;
            }

            if (op == '+' || op == '-' || op == '*' ||
                    op == '/' || op == '%') {

                int num1 = sc.nextInt();
                int num2 = sc.nextInt();

                if (op == '+') {
                    ans = num1 + num2;
                }
                else if (op == '-') {
                    ans = num1 - num2;
                }
                else if (op == '*') {
                    ans = num1 * num2;
                }
                else if (op == '/') {
                    if (num2 == 0) {
                        System.out.println("Cannot divide by zero");
                        continue;
                    }
                    ans = num1 / num2;
                }
                else if (op == '%') {
                    if (num2 == 0) {
                        System.out.println("Cannot divide by zero");
                        continue;
                    }
                    ans = num1 % num2;
                }

                System.out.println("Answer = " + ans);
            }
            else {
                System.out.println("Invalid operator");
            }
        }

        sc.close();
    }
}
