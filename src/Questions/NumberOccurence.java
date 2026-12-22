package Questions;

import java.util.Scanner;
public class NumberOccurence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        int count = 0;

        while (n > 0) {
            int rem = n%10;
            if (rem == 3) {
                count++;
            }
            n = n/10;
        }
        System.out.println(count);
    }
}
