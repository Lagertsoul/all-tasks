package loops;

public class Factorial {

    public static void main(String[] args) {

        int sum = 1;

        for (int i = 1; i <= 7; i++) {
            sum *= i;
        }
        System.out.println(sum);
    }
}