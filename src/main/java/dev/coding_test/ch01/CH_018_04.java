package dev.coding_test.ch01;

public class CH_018_04 {
    public int solution(int[] requests, int[] seconds) {

        int min = requests[0] * seconds[0];
        for (int i = 0; i < requests.length; i++) {
            int sum = requests[i] * seconds[i];

            if (min > sum) {
                min = sum;
            }
        }
        return min;
    }
}