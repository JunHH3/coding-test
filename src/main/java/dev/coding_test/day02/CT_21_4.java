package dev.coding_test.day02;

public class CT_21_4 {
    public int[] solution(int[] distances) {

        for (int i = 0; i < distances.length; i++) {
            distances[i] += 5;
        }
        return distances;
    }
}
