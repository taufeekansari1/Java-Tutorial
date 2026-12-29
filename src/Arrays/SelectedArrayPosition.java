package Arrays;

import java.util. Scanner;

public class SelectedArrayPosition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int arr[] = new int[n];

        for (int i = 0; i <= n - 1; i++) {
            arr[i] = sc.nextInt();

            int index = sc.nextInt();
            System.out.println(arr[index]);

        }
    }
}
