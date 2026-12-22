package dev.coding_test.day02;

public class CT_27_04 {
    public int solution(int[] weights, int[] reps) {

        int sum = 0;
        int min = weights[0] * reps[0];
        for (int i = 0; i < weights.length; i++) {
            sum = weights[i] * reps[i];

            if (min > sum) {
                min = sum;
            }
        }
        return min;
    }
}