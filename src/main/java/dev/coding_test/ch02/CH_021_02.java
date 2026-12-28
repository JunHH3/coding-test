package dev.coding_test.ch02;

public class CH_021_02 {

    public int solution(int minutes) {
        int result = calculateScore(minutes);
        return result;
    }

    public int calculateScore(int minutes) {
        int result = minutes;
        if (minutes >= 60) {
            result *= 3;
        } else if (minutes >= 30) {
            result *= 2;
        }
        return result;
    }
}