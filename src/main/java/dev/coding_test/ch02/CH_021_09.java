package dev.coding_test.ch02;

public class CH_021_09 {

    public int solution(int[] powers, int[] multipliers) {

        int max = 0;
        int total = 0;
        for (int i = 0; i < powers.length; i++) {

            int result = calculateReward(powers[i], multipliers[i]);
            if (result > max) {
                max = result;
            }
            total += result;
        }
        return total-max;
    }

    public int calculateReward(int power, int multiplier) {

        int total = power * multiplier;
        if (total >= 1000) {
            total += 200;
        } else if (total >= 500) {
            total += 100;
        }
        return total;
    }
}