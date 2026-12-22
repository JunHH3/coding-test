package dev.coding_test.day02;

public class CT_27_02 {
    public int solution(int[] weights, int[] reps) {

        int sum = 0;
        for (int i = 0; i < weights.length; i++) {
            if (weights[i] >= 60) {
                sum += weights[i] * reps[i];
            }
        }
        return sum;
    }
}