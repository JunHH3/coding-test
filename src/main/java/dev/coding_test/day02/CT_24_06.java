package dev.coding_test.day02;

public class CT_24_06 {
    public int solution(int[] requests, int[] seconds) {

        int sum = 0;
        for (int i = 0; i < requests.length; i++) {
            int count = requests[i] * seconds[i];
            if (requests[i] >= 100 && count >= 500) {
                sum++;
            }
        }
        return sum;
    }
}