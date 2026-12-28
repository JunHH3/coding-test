package dev.coding_test.ch02;

public class CH_020_07 {
    public int[] solution(int[] powers, int[] defenses) {

        for (int i = 0; i < powers.length; i++) {
            int total = powers[i] - defenses[i];

            if (total >= 100) {
                total += 50;
            } else if (total >= 50) {
                total += 20;
            } else if (total < 0) {
                total = 0;
            }
            powers[i] = total;
        }
        return powers;
    }
}