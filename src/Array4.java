import java.util.Scanner;
public class Array4 {
    public static void main(String[] args){
        int[] rollno = new int[3];
        // 101, 102, 103

        int x = 101;
        for(int i=0; i<rollno.length; i++){
            rollno[i] = x;
            x++;
        }

        for(int i=0; i<rollno.length; i++){
            System.out.println(rollno[i]);
        }

        System.out.println(rollno.length);

    }
}
