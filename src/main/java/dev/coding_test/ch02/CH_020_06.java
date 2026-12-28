package dev.coding_test.ch02;

public class CH_020_06 {
    public int[] solution(int[] powers, int[] multipliers) {

        for (int i = 0; i < powers.length; i++) {
            int sum = powers[i] * multipliers[i];

            if (sum >= 1000) {
                sum += 200;
            } else if (sum >= 500) {
                sum += 100;
            }
            powers[i] = sum;
        }
        return powers;
    }
}