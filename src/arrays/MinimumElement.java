package arrays;

public class MinimumElement {

    public static void main(String[] args) {

        int[] arr = {55, 28, 53, 20, 30, 45, 70, 2};
        int minimum = arr[0];

        int lengthArr = arr.length;
        for (int i = 0; i < lengthArr; i++) {
            int num = arr[i];
            if (num < minimum) {
                minimum = num;
            }
        }
        System.out.println(minimum);
    }
}