package dsa;

public class MaximumElement {

    public static int findMax(int[] arr) {

        int max = arr[0];

        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }

        return max;
    }

    public static void main(String[] args) {

        int[] arr = {10, 20, 99, 45, 67};

        System.out.println(findMax(arr));
    }
}
