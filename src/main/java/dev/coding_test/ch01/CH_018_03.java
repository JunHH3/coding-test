package dev.coding_test.ch01;

public class CH_018_03 {
    public int solution(int[] requests, int[] seconds) {

        int min = 0;
        for (int i = 0; i < requests.length; i++) {
            int sum = requests[i] * seconds[i];

            if (requests[i] >= 100) {
                if (min > sum || min == 0) {
                    min = sum;
                }
            }
        }
        return min;
    }
}