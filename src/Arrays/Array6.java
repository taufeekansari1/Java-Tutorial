package Arrays;

public class Array6 {
    public static void main() {
        int rollnums[] = new int[3];

        int x = 101;
        for(int i=0; i<rollnums.length; i++){
            rollnums[i] = x;
            x++;
        }

        for(int i=0; i<rollnums.length; i++) {
            System.out.println(rollnums[i]);
        }
    }
}
