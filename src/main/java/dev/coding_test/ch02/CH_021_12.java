package dev.coding_test.ch02;

public class CH_021_12 {

    public int solution(int[] requests, int[] rates) {

        int min = calculateLoad(requests[0], rates[0]);
        int max = 0;
        int total = 0;
        for (int i = 0; i < rates.length; i++) {

            int result = calculateLoad(requests[i], rates[i]);
            if (result > max) {
                max = result;
            }
            if (min > result) {
                min = result;
            }
            total += result;
        }
        return total - (max + min);
    }

    public int calculateLoad(int request, int rate) {

        int total = request * rate;
        if (total >= 1000) {
            total += 300;
        } else if (total >= 500) {
            total += 100;
        }
        return total;
    }
}