package conditions;

public class LeapYear {

    public static void main(String[] args) {

        int year = 2006;
        boolean isLeap = true;

        if (year % 4 == 0 & year % 100 != 0) {
            System.out.println(isLeap + " the year is a leap year");
        } else {
            System.out.println(!isLeap + " the year is not a leap year");
        }
    }
}