package dev.coding_test.day01;

public class day16_03 {
    public static void main(String[] args) {

        int[] arr = {9, -3, 7, 12, 0, 5, 15};

        int num = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0 && arr[i] % 3 == 0) {
                num++;
            }
        }
        System.out.println(num);
    }
}