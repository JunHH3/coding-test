package dev.coding_test.day02;

public class CT_27_06 {
    public int solution(int[] weights, int[] reps) {

        int count = 0;
        for (int i = 0; i < weights.length; i++) {
            int sum = weights[i] * reps[i];

            if (weights[i] >= 60 && sum >= 500) {
                count++;
            }
        }
        return count;
    }
}