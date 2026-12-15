package dev.coding_test.day02;

public class CT_23_06 {
    public int solution(int[] hits, int[] damage) {

        int max = 0;
        for (int i = 0; i < hits.length; i++) {
            int total = hits[i] * damage[i];

            if (hits[i] >= 5 && total > max) {
                max = total;
            }
        }
        return max;
    }
}