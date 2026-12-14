package dev.coding_test.day02;

public class CT_21_6 {
    public int solution(int[] distances) {

        int max = 0;
        for (int i = 0; i < distances.length; i++) {
            if (distances[i] > max) {
                max = distances[i];
            }
        }
        return max;
    }
}