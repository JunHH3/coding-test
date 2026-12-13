package dev.coding_test.day02;

public class CT_21_1 {
    public int solution(int[] distances) {

        int total = 0;
        for (int i = 0; i < distances.length; i++) {
            total = total + distances[i];
        }
        return total;
    }
}
