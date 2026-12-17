package dev.coding_test.day02;

public class CT_24_07 {
    public int solution(int[] requests, int[] seconds) {

        int sum = 0;
        for (int i = 0; i < requests.length; i++) {
            int count = requests[i] * seconds[i];
            if (count >= 1000) {
                count += 200;
            } else if (count >= 500) {
                count += 100;
            }
            sum += count;
        }
        return sum;
    }
}