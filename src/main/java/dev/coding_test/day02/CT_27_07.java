package dev.coding_test.day02;

public class CT_27_07 {
    public int solution(int[] weights, int[] reps) {

        int total = 0;
        for (int i = 0; i < weights.length; i++) {
            int sum = weights[i] * reps[i];

            if (sum >= 1000) {
                sum += 200;
            } else if (sum >= 500) {
                sum += 100;
            }
            total += sum;
        }
        return total;
    }
}