package dev.coding_test.day01;

public class day19_1 {
        public int solution(int[] fish) {

            int totalScore = 0;
            for (int i = 0; i < fish.length; i++) {
                if (fish[i] >= 1000) {
                    totalScore = totalScore + (fish[i] * 3);
                } else if (fish[i] >= 500) {
                    totalScore = totalScore + fish[i];
                }
            }
            return totalScore;
        }
    }
