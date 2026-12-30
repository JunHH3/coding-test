package dev.coding_test.ch02;

public class CH_021_05 {

    public int solution(int[] minutes) {
        int total = 0;
        for (int i = 0; i < minutes.length; i++) {
            int result = calculateScore(minutes[i]);
            total += result;
        }
        return total;
    }

    public int calculateScore(int minute) {
        if (minute >= 60) {
            minute *= 3;
        } else if (minute >= 30) {
            minute *= 2;
        }
        return minute;
    }
}