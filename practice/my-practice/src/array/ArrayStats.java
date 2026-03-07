package array;

import java.util.Scanner;

public class ArrayStats {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("입력받을 정수의 개수 입력하세요:");
        int n = sc.nextInt();

        int[] numbers = new int[n];
        int sum = 0;
        double average;

        System.out.println(n + "개의 정수를 입력하세요:");
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = sc.nextInt();
            sum += numbers[i];
        }
        average = (double) sum / numbers.length;

        int min = numbers[0];
        int max = numbers[0];
        int maxIndex = 0;
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
            }
            if (numbers[i] > max) {
                max = numbers[i];
                maxIndex = i;
            }
        }
        System.out.println("정수의 합: " + sum);
        System.out.println("정수의 평균: " + average);
        System.out.println("정수의 최솟값: " + min);
        System.out.println("정수의 최댓값: " + max);
        System.out.println("정수의 최댓값 인덱스: " + maxIndex);
    }
}
