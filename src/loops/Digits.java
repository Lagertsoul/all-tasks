package loops;

public class Digits {

    public static void main(String[] args) {
        
        int num = 3728;
        int Digit = 0;

        while ( num > 0) {
            num /= 10;
            Digit++ ;
        }
        System.out.println(Digit);
    }
}