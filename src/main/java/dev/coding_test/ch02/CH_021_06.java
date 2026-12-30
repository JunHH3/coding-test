package dev.coding_test.ch02;

public class CH_021_06 {

    public int solution(int[] levels) {

        int total = 0;
        for (int i = 0; i < levels.length; i++) {
            int result = calculateExp(levels[i]);
            total += result;
        }
        return total;
    }

    public int calculateExp(int level) {

        if (level >= 50) {
            level *= 4;
        } else if (level >= 20) {
            level *= 2;
        }
        return level;
    }
}