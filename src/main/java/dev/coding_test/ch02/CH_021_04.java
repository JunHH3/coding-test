package dev.coding_test.ch02;

public class CH_021_04 {

    public int[] solution(int[] powers) {
        int[] result = upgradePower(powers);
        return result;
    }

    public int[] upgradePower(int[] powers) {
        for (int i = 0; i < powers.length; i++) {

            if (powers[i] >= 100) {
                powers[i] += 50;
            } else if (powers[i] >= 50) {
                powers[i] += 20;
            }
        }
        return powers;
    }
}