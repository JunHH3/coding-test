package dev.coding_test.ch01;

public class CH_018_05 {
    public int solution(int[] requests, int[] seconds) {

        int count = 0;
        for (int i = 0; i < requests.length; i++) {
            int sum = requests[i] * seconds[i];

            if (requests[i] >= 100 && sum >= 1000) {
                count++;
            }
        }
        return count;
    }
}