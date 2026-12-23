package dev.coding_test.ch01;

public class CH_018_06 {
    public int solution(int[] requests, int[] seconds) {

        int total = 0;
        for (int i = 0; i < requests.length; i++) {
            int sum = requests[i] * seconds[i];

            if (sum >= 1000) {
                sum += 200;
            } else if (sum >= 500) {
                sum += 100;
            }
            total += sum;
        }
        return total;
    }
}