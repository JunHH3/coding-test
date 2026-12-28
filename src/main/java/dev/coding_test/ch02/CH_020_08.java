package dev.coding_test.ch02;

public class CH_020_08 {
    public int[] solution(int[] powers, int[] multipliers) {

        int max = 0;
        int maxIndex = 0;
        for (int i = 0; i < powers.length; i++) {
            int sum = powers[i] * multipliers[i];

            if (sum >= 1000) {
                sum += 200;
            } else if (sum >= 500) {
                sum += 100;
            }
            powers[i] = sum;

            if (powers[i] > max) {
                max = powers[i];
                maxIndex = i;
            }
        }
        powers[maxIndex] += 500;
        return powers;
    }
}