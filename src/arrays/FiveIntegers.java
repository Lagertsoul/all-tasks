package arrays;

import java.util.Arrays;

public class FiveIntegers {

    public static void main(String[] args) {
        int[] array = new int[5];

        array[0] = 1;
        array[1] = 3;
        array[2] = 5;
        array[3] = 7;
        array[4] = 10;

        int length = array.length;
        for (int i = 0; i < length / 2.0; i++) {
            int temp = array[i];
            int i1 = length - 1 - i;
            array[i] = array[i1];
            array[i1] = temp;
        }
        for (int i = 0; i < length; i++) {
            System.out.println(array[i]);
        }
    }
}