package dev.coding_test.day01;

public class day17_2 {

    public int[] solution(int[] numbers) {
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 0)
                numbers[i] = numbers[i] + 1;
        }
        return numbers;
    }
}
