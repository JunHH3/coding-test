package dev.coding_test.ch02;

public class CH_021_10 {

    public int solution(int[] exps, int[] rates) {

        int max = 0;
        int total = 0;
        for (int i = 0; i < exps.length; i++) {

            int result = calculateExp(exps[i], rates[i]);
            if (result >= max) {
                max = result;
            }
            total += result;
        }
        return total - max;
    }

    public int calculateExp(int exp, int rate) {

        int total = exp * rate;
        if (total >= 500) {
            total += 100;
        } else if (total >= 200) {
            total += 50;
        }
        return total;
    }
}