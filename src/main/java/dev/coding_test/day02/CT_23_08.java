package dev.coding_test.day02;

public class CT_23_08 {
    public int solution(int[] hits, int[] damage) {

        int max = 0;
        int min = 0;
        for (int i = 0; i < hits.length; i++) {
            int total = hits[i] * damage[i];

            if (hits[i] >= 5 && total > max) {
                max = total;
            }
            if (hits[i] >= 5 && (min > total || min == 0)) {
                min = total;
            }
        }
        return max - min;
    }
}