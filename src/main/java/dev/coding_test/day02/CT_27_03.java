package dev.coding_test.day02;

public class CT_27_03 {
    public int solution(int[] weights, int[] reps) {

        int sum = 0;
        int max = 0;
        for (int i = 0; i < weights.length; i++) {
            sum = weights[i] * reps[i];

            if (weights[i] >= 60) {
                if (sum > max) {
                    max = sum;
                }
            }
        }
        return max;
    }
}