package arrays;

public class AverageValue {

    public static void main(String[] args) {
        int[] myArray = {10, 20, 30, 40, 50};
        int average = 0;
        int sum = 0;

        int length = myArray.length;
        for (int i = 0; i < length; i++) {
            sum += myArray[i];
        }
        average = sum / length;
        System.out.println(average);
    }
}
