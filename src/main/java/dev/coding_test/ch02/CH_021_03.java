package dev.coding_test.ch02;

public class CH_021_03 {

    public int solution(int[] minutes) {
        int result = calculateExp(minutes);
        return result;
    }

    public int calculateExp(int[] minutes) {

        int total = 0;
        for (int i = 0; i < minutes.length; i++) {
            int result = minutes[i];
            if (minutes[i] >= 60) {
                result *= 3;
            } else if (minutes[i] >= 30) {
                result *= 2;
            }
            total += result;
        }
        return total;
    }
}