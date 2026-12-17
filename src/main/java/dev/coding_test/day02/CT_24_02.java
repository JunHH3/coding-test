package dev.coding_test.day02;

public class CT_24_02 {
    public int solution(int[] requests, int[] seconds) {

        int count = 0;
        for (int i = 0; i < requests.length; i++) {
            if (requests[i] >= 100) {
                count = count + (requests[i] * seconds[i]);
            }
        }
        return count;
    }
}