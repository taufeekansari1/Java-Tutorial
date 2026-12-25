package Functions.Methods;

public class StringExample {
    public static void main() {
        String message = greet();
        System.out.println(message);

    }

    static String greet() {
        String greeting = "How are you?";
        return greeting;
    }

    public static class Methods2 {
        public static void printSum(int a, int b){
            int sum = a + b;
            System.out.println(sum);
        }
        public static void main(String[] args){
            //METHODS
            printSum(2,6);
        }
    }
}
