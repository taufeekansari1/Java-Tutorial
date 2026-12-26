package DSA;

public class FindMin {
    public static void main(String[] args) {
        int[] arr = {23, 34, 65, -2, -32, 34, 87, 93, 57, 62};
        System.out.println(min(arr));
    }

    static int min(int[] arr) {
        int ans = arr[0];
        for (int i=1; i<arr.length; i++) {
            if (arr[i] < ans) {
                ans = arr[i];
            }
        }
        return ans;
    }
}
