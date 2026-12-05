package dev.coding_test.day01;

public class day16_02 {
    public static void main(String[] args) {

        int[] arr = {8, 7, -3, 5, 12, 9};

        int min = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0 && arr[i] > 0) {
                if (min == 0 || arr[i] < min)
                    min = arr[i];
            }
        }
        System.out.println(min);
    }
}