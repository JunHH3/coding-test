package dev.coding_test.day02;

public class CT_26_01 {
    public int solution(int[] liters, int[] prices) {

        int sum = 0;
        for (int i = 0; i < prices.length; i++) {
            sum += liters[i] * prices[i];
        }
        return sum;
    }
}