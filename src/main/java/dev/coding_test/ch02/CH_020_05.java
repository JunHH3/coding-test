package dev.coding_test.ch02;

public class CH_020_05 {
    public int[] solution(int[] powers, int[] levels) {

        for (int i = 0; i < powers.length; i++) {
            if (levels[i] >= 10 && powers[i] >= 100) {
                powers[i] += 30;
            } else if (levels[i] >= 10 && powers[i] < 100) {
                powers[i] *= 2;
            }
        }
        return powers;
    }
}