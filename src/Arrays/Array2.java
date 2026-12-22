package Arrays;

import java.util.*;
public class Array2 {
    public static void main(String[] args){
        int[] arr = new int[5];
        arr[0] = 23;
        arr[1] = 45;
        arr[2] = 44;
        arr[3] = 76;
        arr[4] = 87;
//        System.out.println(arr[3]);
        Scanner in = new Scanner(System.in);
        //Input using for loops
        for(int i=0; i < arr.length; i++){
            arr[i] = in.nextInt();
        }

        for (int i=0; i<arr.length; i++){
            System.out.println(arr[i] + "  ");
        }
    }
}
