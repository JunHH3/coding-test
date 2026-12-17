package dev.coding_test.day02;

public class CT_24_01 {
    public int solution(int[] requests, int[] seconds) {

        int count = 0;
        for (int i = 0; i < seconds.length; i++) {
            count = count + (requests[i] * seconds[i]);
        }
        return count;
    }
}