package dev.coding_test.day02;

public class CT_24_04 {
    public int solution(int[] requests, int[] seconds) {

        int min = requests[0] * seconds[0];
        for (int i = 0; i < requests.length; i++) {
            int count = requests[i] * seconds[i];
            if (min > count) {
                min = count;
            }
        }
        return min;
    }
}