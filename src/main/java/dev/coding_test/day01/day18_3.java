package dev.coding_test.day01;

public class day18_3 {
    public int solution(int[] gold) {
        int total = 0;
        for (int i = 0; i < gold.length; i++) {
            if (gold[i] >= 500) {
                total = total + (gold[i] * 2);
            } else if (gold[i] >= 100) {
                total = total + (gold[i] +50);
            }

        }
        return total;
    }
}
