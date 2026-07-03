package arrays;

public class ReverseArray {

    public static void main(String[] args) {

        int[] myArr = new int[5];
        myArr[0] = 3;
        myArr[1] = 7;
        myArr[2] = 10;
        myArr[3] = 15;
        myArr[4] = 20;

        int length = myArr.length;
        for (int i = 0; i < length; i++) {
            int num = myArr[i];
            System.out.println(num);
            int temp = myArr[0];

        }
    }
}
