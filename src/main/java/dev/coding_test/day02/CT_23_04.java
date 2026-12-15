package dev.coding_test.day02;

public class CT_23_04 {
    public int solution(int[] hits, int[] damage) {

        int max = 0;
        for (int i = 0; i < damage.length; i++) {
            int total = damage[i] * hits[i];

            if (total > max) {
               max = total;
            }
        }
        return max;
    }
}