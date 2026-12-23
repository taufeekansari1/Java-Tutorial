package Arrays;

public class MultiDimensionalArray {
    public static void main() {
        int[][] marks = new int[3][3]; // rows, cols
        marks[0][0] = 23;
        marks[0][1] = 24;
        marks[0][2] = 25;

        marks[1][0] = 26;
        marks[1][1] = 27;
        marks[1][2] = 28;

        marks[2][0] = 29;
        marks[2][1] = 30;
        marks[2][2] = 31;

        for (int row=0; row<marks.length; row++) {
            for (int col=0; col<marks.length; col++) {
                System.out.print(marks[row][col] +" ");
            }
            System.out.println();
        }
    }
}
