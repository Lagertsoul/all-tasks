package conditions;

public class Check {

    public static void main(String[] args) {

        int number = 0;

        if (number > 0) {
            System.out.println("positive");
        } else if (number == 0) {
            System.out.println(number + " is zero");
        } else {
            System.out.println("negative");
        }
    }
}