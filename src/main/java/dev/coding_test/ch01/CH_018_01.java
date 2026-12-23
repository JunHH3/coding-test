package dev.coding_test.ch01;

public class CH_018_01 {
    public int solution(int[] requests, int[] seconds) {

        int total = 0;
        for (int i = 0; i < requests.length; i++) {
            int sum = requests[i] * seconds[i];

            if (requests[i] >= 100) {
                total += sum;
            }
        }
        return total;
    }
}
