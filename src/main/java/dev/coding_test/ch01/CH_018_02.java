package dev.coding_test.ch01;

public class CH_018_02 {
    public int solution(int[] requests, int[] seconds) {

        int max = 0;
        for (int i = 0; i < requests.length; i++) {
            int sum = requests[i] * seconds[i];

            if (requests[i] >= 100) {
                if (sum >= max) {
                    max = sum;
                }
            }
        }
        return max;
    }
}