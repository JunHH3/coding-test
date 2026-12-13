package dev.coding_test.day02;

public class CT_20_1 {
    public int solution(int[] weights) {

        int total = 0;
        for (int i = 0; i < weights.length; i++) {
            if (weights[i] >= 100) {
                total = total + (weights[i] * 3);
            } else if (weights[i] >= 50) {
                total = total + (weights[i] * 2);
            } else {
                total = total + weights[i];
            }
        }
        return total;
    }
}
