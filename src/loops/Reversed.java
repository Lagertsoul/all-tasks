package loops;

public class Reversed {

    public static void main(String[] args) {
        
        int num = 3479;
        int reverseNumber = 0;
        
        while (num > 0) {    
            reverseNumber = reverseNumber * 10 + num % 10;
            num /= 10;
        }
        System.out.println(reverseNumber);
    }
}