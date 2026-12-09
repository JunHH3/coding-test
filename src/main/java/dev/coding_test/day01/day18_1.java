package dev.coding_test.day01;

public class day18_1 {
    public int solution(int[] exp) {
        int total = 0;
        for (int i = 0; i < exp.length; i++) {
            total =  total + exp[i];
            if (exp[i] >= 100) {
                total = total + 50;
            }
        }
        return total;
    }
}
