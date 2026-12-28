package dev.coding_test.ch02;

public class CH_021_01 {

    public int solution(int power, int weapon) {
        int result = calculatePower(power, weapon);
        return result;
    }

    public int calculatePower(int power, int weapon) {
        return power + weapon;
    }
}