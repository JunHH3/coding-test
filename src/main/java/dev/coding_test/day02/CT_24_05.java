package dev.coding_test.day02;

public class CT_24_05 {
    public int solution(int[] requests, int[] seconds) {

        int min = 0;
        for (int i = 0; i < requests.length; i++) {
            int count = requests[i] * seconds[i];
            if (requests[i] >= 100 && (min == 0 || min > count)) {
                    min = count;
            }
        }
        return min;
    }
}