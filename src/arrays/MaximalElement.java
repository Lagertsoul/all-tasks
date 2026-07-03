package arrays;

public class MaximalElement {

    public static void main(String[] args) {

        int[] myArray = {1, 6, 10, 4, 2, 5};
        int maximum = myArray[0];

        int length = myArray.length;
        for (int i = 0; i < length; i++) {
            if (maximum < myArray[i]) {
                maximum = myArray[i];
            }
        }
        System.out.println(maximum);
    }
}
