package dev.coding_test.day01;

public class day17_1 {

    public int[] solution(int[] numbers) {
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = numbers[i] + 1;
        }
        return numbers;
    }
}
