package method;

import java.util.Scanner;

public class ArrayStatsRefactor {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("입력받을 정수의 개수 입력하세요:");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("n은 1 이상이어야 합니다.");
            return;
        }

        int[] numbers = readNumbers(sc, n);
        int s = sum(numbers);
        double avg = average(s, n);
        int minVal = min(numbers);
        int maxVal = max(numbers);
        int maxIdx = maxIndex(numbers);

        printResult(s, avg, minVal, maxVal, maxIdx);
    }

    public static int[] readNumbers(Scanner sc, int n) {
        System.out.println(n + "개의 정수를 입력하세요:");
        int[] numbers = new int[n];

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = sc.nextInt();
        }
        return numbers;
    }

    public static int sum(int[] numbers) {
        int sum = 0;
        for (int v : numbers) {
            sum += v;
        }
        return sum;
    }

    public static double average(int sum, int n) {
        return (double) sum / n;
    }

    public static int min(int[] numbers) {
        int min = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }
        return min;
    }

    public static int max(int[] numbers) {
        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        return max;
    }

    public static int maxIndex(int[] numbers) {
        int max = numbers[0];
        int maxIndex = 0;

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
                maxIndex = i;
            }
        }
        return maxIndex;
    }

    public static void printResult(int sum, double avg, int min, int max, int maxIndex) {
        System.out.println("정수의 합: " + sum);
        System.out.println("정수의 평균:" + avg);
        System.out.println("정수의 최솟값:" + min);
        System.out.println("정수의 최댓값:" + max);
        System.out.println("정수의 최댓값 인덱스:" + maxIndex);
    }
}