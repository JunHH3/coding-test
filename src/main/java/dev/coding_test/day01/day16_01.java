package dev.coding_test.day01;

public class day16_01 {
    public static void main(String[] args) {


        int[] arr = {3, 8, -4, 12, 7, 6};

        int max = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0 && arr[i] > 0) {
                if (max < arr[i]) {
                    max = arr[i];
                }
            }
        }
        System.out.println(max);
    }
}