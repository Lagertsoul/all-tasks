package arrays;

public class CountEvenNumbers {

    public static void main(String[] args) {

        int[] arr = {1, 2, 4, 5, 6, 8, 10, 12, 7, 9, 11, 13};

        int length = arr.length;
        int counter = 0;
        for (int i = 0; i < length; i++) {
            int x = arr[i];
            if (x % 2 == 0) {
//                counter += 1;
                counter++;
            }
        }
        System.out.println(counter);
    }
}