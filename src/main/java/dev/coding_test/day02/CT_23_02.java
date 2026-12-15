package dev.coding_test.day02;

public class CT_23_02 {
    public int solution(int[] gold, int[] levels) {

        int total = 0;
        for (int i = 0; i < levels.length; i++) {
            if (levels[i] >= 3) {
                gold[i] += 1000;
            } else if (levels[i] >= 2) {
                gold[i] += 500;
            } else {
                gold[i] += 0;
            }
            total += gold[i];
        }
        return total;
    }
}