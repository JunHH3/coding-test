package dev.coding_test.ch02;

public class CH_020_04 {
    public int[] solution(int[] powers) {

        for (int i = 0; i < powers.length; i++) {
            if (powers[i] >= 50 && powers[i] % 2 == 0) {
                powers[i] /= 2;
            } else if (powers[i] < 50 && powers[i] % 2 != 0) {
                powers[i] *= 2;
            }
        }
        return powers;
    }
}