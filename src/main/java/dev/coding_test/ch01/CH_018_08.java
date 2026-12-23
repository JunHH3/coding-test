package dev.coding_test.ch01;

public class CH_018_08 {
    public int solution(int[] requests, int[] seconds) {
        
        int min = 0;
        for (int i = 0; i < requests.length; i++) {
            int sum = requests[i] * seconds[i];

            if (requests[i] >= 100) {
                if (sum >= 1000) {
                    sum += 200;
                } else if (sum >= 500) {
                    sum += 100;
                }
                if (min > sum || min == 0) {
                    min = sum;
                }
            }
        }
        return min;
    }
}