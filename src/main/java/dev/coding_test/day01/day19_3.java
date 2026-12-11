package dev.coding_test.day01;

public class day19_3 {

    public int solution(int[] weights, int[] grades) {
        int total = 0;
        for (int i = 0; i < weights.length; i++) {
            if (grades[i] == 1) {
                total = total + (weights[i]);
            } else if (grades[i] == 2) {
                total = total + (weights[i] * 2);
            } else if (grades[i] == 3) {
                total = total + (weights[i] * 5);
            }
        }
        return total;
    }
}
