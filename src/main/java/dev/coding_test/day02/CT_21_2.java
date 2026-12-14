package dev.coding_test.day02;

public class CT_21_2 {
    public int solution(int[] distances) {

        int count = 0;
        for (int i = 0; i < distances.length; i++) {
            if (distances[i] > 0)
                count++;
        }
        return count;
    }
}
