package Arrays;

public class EvenOddInArray {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6};

        for (int num : arr) {

            if (num % 2 == 0) {
                System.out.println(num + " is Even");
            } else {
                System.out.println(num + " is Odd");
            }
        }
    }
}