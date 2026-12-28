package dev.coding_test.ch02;

public class CH_020_03 {
    public int[] solution(int[] powers) {

        for (int i = 0; i < powers.length; i++) {
            if (powers[i] >= 100) {
                powers[i] -= 20;
            } else if (powers[i] >= 50) {
                powers[i] += 10;
            } else {
                powers[i] *= 2;
            }
        }
        return powers;
    }
}