package conditions;

public class WhoIsLarger {

    public static void main(String[] args) {

        int num1 = 500, num2 = 1000;

        if (num1 > num2) {
            System.out.println(num1 + " is greater than " + num2);
        } else if (num1 < num2) {
            System.out.println(num2 + " Larger than " + num1);
        } else {
            System.out.println("I don't know what to write in this case");
        }
    }
}