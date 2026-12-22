package dev.coding_test.day02;

public class CT_27_08 {
    public int solution(int[] weights, int[] reps) {

        int max = 0;
        int min = 0;
        for (int i = 0; i < weights.length; i++) {
            int sum = weights[i] * reps[i];

            if (weights[i] >= 60) {
                if (sum > max) {
                    max = sum;
                }
                if (min > sum || min == 0) {
                    min = sum;
                }
            }
        }
        return max - min;
    }
}