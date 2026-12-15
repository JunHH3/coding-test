package dev.coding_test.day02;

public class CT_23_07 {
    public int solution(int[] hits, int[] damage) {

        int min = 0;
        for (int i = 0; i < hits.length; i++) {
            int total = hits[i] * damage[i];

            if (hits[i] >= 5 && (min > total || min == 0)) {
                    min = total;
                }
            }
        return min;
    }
}