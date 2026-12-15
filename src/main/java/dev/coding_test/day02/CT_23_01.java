package dev.coding_test.day02;

public class CT_23_01 {
    public int solution(int[] kills, int[] exp) {

        int total = 0;
        for (int i = 0; i < exp.length; i++) {
            total = total + (kills[i] * exp[i]);
        }
        return total;
    }
}