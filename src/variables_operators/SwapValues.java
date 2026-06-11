package variables_operators;

public class SwapValues {

    public static void main(String[] args) {
        int a = 5, b = 10;
        int c = a;
        a = b;
        b = c;
        System.out.println(a + " " + b);
    }
}