package Questions;

import java.util.Scanner;
public class PracticeQuestion {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            int time = scanner.nextInt();
            int hours = time/60;
            int minutes = time%60;

            System.out.println("Hours: " +hours);
            System.out.println("Minutes: " +minutes);

            scanner.close();

        }

    }