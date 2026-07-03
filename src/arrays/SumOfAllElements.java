package arrays;

public class SumOfAllElements {

    public static void main(String[] args) {

        int[] myArr = {5, 10, 15, 20, 25, 30,35, 50};

        int length = myArr.length;
        int sum = 0;
        for (int i = 0; i < length; i++) {
            sum += myArr[i];
            System.out.println(sum);
        }
    }
}
