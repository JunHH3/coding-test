package dev.coding_test.day02;

public class CT_23_03 {
    public int solution(int[] kills, int[] gold) {

        int total = 0;
        for (int i = 0; i < gold.length; i++) {
            if (kills[i] >= 5) {
                total = total + (kills[i] * gold[i]);
            }
        }
        return total;
    }
}