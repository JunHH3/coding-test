package dev.coding_test.ch02;

public class CH_021_08 {

    public int solution(int[] powers) {

        int max = 0;
        for (int i = 0; i < powers.length; i++) {
            int result = calculatePower(powers[i]);
            if (result > max) {
                max = result;
            }
        }
        return max;
    }

    public int calculatePower(int power) {

        if (power >= 100) {
            power *= 3;
        } else if (power >= 50) {
            power *= 2;
        }
        return power;
    }
}