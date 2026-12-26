package DSA;


public class LinearSearch {
    public static void main() {
        int[] nums = {23, 34, 65, -2, -32, 34, 87, 93, 57, 62};
        int target = 23 ;
        int ans = linearSearch(nums, target);
        System.out.println(ans);


    }
    // Search in the Array : return the index if item found
    // otherwise if item not found return -1
    static int linearSearch(int[] nums, int target) {
        if (nums.length == 0) {
            return -1;
        }

        for (int index=0; index<nums.length; index++) {
            int element = nums[index];
            if (element == target) {
                return index;
            }

        }
        return -1;
    }
}
