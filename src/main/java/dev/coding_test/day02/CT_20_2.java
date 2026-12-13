package dev.coding_test.day02;

public class CT_20_2 {
    public int[] solution(int[] weights) {
       
        for (int i = 0; i < weights.length; i++) {
            if (weights[i] >= 100) {
                weights[i] += 10;
            } else if (weights[i] >= 50) {
                weights[i] += 5;
            } else {
                weights[i] += 2;
            }
        }
        return weights;
    }
}
