package dev.coding_test.day02;

public class CT_20_3 {
    public int solution(int[] weights, int[] reps) {

        int total = 0;
        for (int i = 0; i < reps.length; i++) {
            int volume = reps[i] * weights[i];

            if (volume >= 1000) {
                total = total + (volume + 200);
            } else if (volume >= 500) {
                total = total + (volume + 100);
            } else {
                total = total + volume;
            }
        }
        return total;
    }
}
