package dev.coding_test.day02;

public class CT_21_3 {
    public int solution(int[] distances) {

        int total = 0;
        for (int i = 0; i < distances.length; i++) {
            if (distances[i] >= 100) {
                total = total + distances[i];
            }
        }
        return total;
    }
}
