package dev.coding_test.day02;

public class CT_23_05 {
    public int solution(int[] hits, int[] damage) {

        int min = damage[0] * hits[0];
        for (int i = 0; i < damage.length; i++) {
            int total = damage[i] * hits[i];

            if (total < min) {
                min = total;
            }
        }
        return min;
    }
}