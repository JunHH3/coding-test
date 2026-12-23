package dev.coding_test.ch01;

public class CH_018_07 {
    public int solution(int[] requests, int[] seconds) {

        int max = 0;
        int total = 0;
        int min = 0;
        for (int i = 0; i < requests.length; i++) {
            int sum = requests[i] * seconds[i];

            if (requests[i] >= 100) {
                if (sum > max) {
                    max = sum;
                }
                if (min > sum || min == 0) {
                    min = sum;
                }
            }
        }
        return max - min;
    }
}