// 1차원 배열
int[] students ; // 선언
students = new int[5]; // 생성
students[0] = 90;
students[1] = 80; // 값 대입
System.out.println(students[0]); // 값 사용

int[] students2 = {90, 80, 70, 60, 50}; // 선언 + 초기화

// 2차원 배열
int[][] arr = new int[2][3]; // 선언 및 생성
arr[0][0] = 1;
arr[0][1] = 2;
arr[0][2] = 3;
arr[1][0] = 4;
arr[1][1] = 5;
arr[1][2] = 6; // 값 대입
System.out.println(arr[0][0]); // 값 사용

int[][] arr2 = {
    {1, 2, 3},
    {4, 5, 6}
};                  // 선언 + 초기화

// 향상된 for문 (for-each)
int[] numbers = {1, 2, 3, 4, 5};
for (int number : numbers) {
    System.out.println(number);
}

// 향상된 for문이 불리한 경우: 증가하는 index 값 필요
for(int i = 0; i < numbers.length; ++i) {
    System.out.println("number" + i + "번의 결과는: " + numbers[i]);
}

// 어려웠던 점: arr[row].length의 이유.
// 정리: arr[row]는 row번째 행 자체(int[])이고,
// 그래서 그 길이가 열 개수라서 .length를 붙인다.


// 문제:
// 입력: N, 정수 N개
// 출력: 합/평균/최솟값/최댓값/최댓값 인덱스

// 배열에 입력값 저장하면서 sum 누적
// min/max는 첫 원소로 초기화
// max가 갱신될 때 maxIndex도 갱신

// 핵심 코드
int sum = 0;
for (int i = 0; i < numbers.length; i++) {
    numbers[i] = sc.nextInt();
    sum += numbers[i];
}

int min = numbers[0];
int max = numbers[0];
int maxIndex = 0;

for (int i = 1; i < numbers.length; i++) {
    if (numbers[i] < min) min = numbers[i];
    if (numbers[i] > max) { max = numbers[i]; maxIndex = i; }
}

// 실수
// 최댓값의 위치(maxIndex) 개념을 처음엔 이해하지 못함.