package DSA;

import java.util.Arrays;

public class SearchInRange {
    public static void main(String[] args) {
        int[] arr = {23, 34, 65, -2, -32, 34, 87, 93, 57, 62};
        int target = 3456;
        System.out.println(linearSearch(arr,target,1,4));

    }

    static int linearSearch(int[] arr, int target, int start, int end) {
        if (arr.length == 0) {
            return -1;
        }
        for (int index=start; index<= end; index++){
            int element = arr[index];
            if (element == target) {
                return index;
            }
        }
        return -1;
    }
}
