# 배열과 향상된 for문

## 1. 한 줄 요약
배열은 같은 타입의 여러 값을 순서대로 저장하는 자료구조이고, 인덱스를 사용해 각 값에 접근한다.

## 2. 왜 필요한가?
- 여러 값을 각각의 변수로 따로 관리하면 코드가 복잡해진다.
- 배열을 사용하면 같은 타입의 데이터를 하나의 묶음으로 관리할 수 있고, 반복문을 사용해 값을 쉽게 처리할 수 있다.

## 3. 핵심 개념

### 1차원 배열
배열은 선언, 생성, 값 대입, 값 사용의 흐름으로 이해할 수 있다.

```java
public class Array0 {
    public static void main(String[] args) {
        int[] students;        // 선언
        students = new int[5]; // 생성

        students[0] = 90;
        students[1] = 80;     // 값 대입

        System.out.println(students[0]); // 값 사용
    }
}
```

선언과 초기화를 한 번에 할 수도 있다.

```java
int[] students = {90, 80, 70, 60, 50};
```

배열의 인덱스는 `0`부터 시작한다.

```text
students[0] = 첫 번째 값
students[1] = 두 번째 값
students[4] = 다섯 번째 값
```

배열은 생성할 때 길이를 정해야 한다.

```java
int[] numbers = new int[5];
```

한 번 생성된 배열의 길이는 바꿀 수 없다. 만약 저장할 데이터 개수가 변할 수 있다면
배열보다 `ArrayList` 같은 컬렉션이 더 적합하다.

### 2차원 배열
2차원 배열은 행과 열을 가진 배열이다.

```java
public class Array0 {
    public static void main(String[] args) {
        int[][] arr = new int[2][3];

        arr[0][0] = 1;
        arr[0][1] = 2;
        arr[0][2] = 3;

        arr[1][0] = 4;
        arr[1][1] = 5;
        arr[1][2] = 6;

        System.out.println(arr[0][0]);
    }
}
```

선언과 초기화를 한 번에 할 수도 있다.

```java
int[][] arr = {
    {1, 2, 3},
    {4, 5, 6}
};
```

2차원 배열은 다음처럼 이해할 수 있다.

```text
arr[0] = 첫 번째 행
arr[1] = 두 번째 행

arr[0][0] = 첫 번째 행의 첫 번째 값
arr[0][1] = 첫 번째 행의 두 번째 값
```

### arr[row].length의 의미
`arr[row]`는 특정 행 하나를 의미한다.

`arr[row]`

이 값은 `int[]`, 즉 1차원 배열이다.

그래서 다음 코드는 특정 행의 길이, 즉 열의 개수를 의미한다.

`arr[row].length`

#### 정리하면:

```text
arr.length = 행의 개수
arr[row].length = row번째 행의 열 개수
```

2차원 배열은 행마다 길이가 다를 수 있으므로,
열 반복문에서는 `arr[row].length`를 사용하는 습관이 좋다.

### 향상된 for문
향상된 for문은 배열의 값을 처음부터 끝까지 하나씩 꺼낼 때 사용한다.

```java
public class Array0 {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};

        for (int number : numbers) {
            System.out.println(number);
        }
    }
}
```

다음처럼 읽으면 된다.

```text
numbers 배열에서 값을 하나씩 꺼내 number에 담는다.
```

### 일반 for문이 필요한 경우
인덱스 값이 필요할 때는 향상된 for문보다 일반 for문을 사용한다.

```
for (int i = 0; i < numbers.length; i++) {
    System.out.println("number " + i + "번의 결과는: " + numbers[i]);
}
```

예를 들어 다음 상황에서는 일반 for문이 더 적합하다.

- 인덱스 번호가 필요할 때
- 특정 위치의 값을 수정해야 할 때
- 최댓값의 위치를 찾아야 할 때

## 4. 예제 코드
### 합계 구하기

```
int sum = 0;

for (int i = 0; i < numbers.length; i++) {     
    sum += numbers[i];
}
```

### 입력값을 배열에 저장하면서 합계 구하기

배열에 입력값을 저장하려면 먼저 배열의 길이를 정해서 생성해야 한다.

```
Scanner sc = new Scanner(System.in);

int n = sc.nextInt();
int[] numbers = new int[n];

int sum = 0;

for (int i = 0; i < numbers.length; i++) {
    numbers[i] = sc.nextInt();
    sum += numbers[i];
}
```

흐름은 다음과 같다.

```text
1. 입력 개수 n을 먼저 입력받는다.
2. n 크기의 배열을 생성한다.
3. numbers.length만큼 반복하면서 값을 입력받는다.
```

### 평균 구하기

평균을 구할 때는 정수 나눗셈에 주의해야 한다.

```java
double average = (double) sum / numbers.length;
```

`sum / numbers.length`처럼 둘 다 정수이면 소수점이 버려질 수 있으므로,
하나를 `double`로 형변환한다.

### 최솟값, 최댓값, 최댓값 인덱스 구하기
```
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
```

`maxIndex`는 최댓값이 들어 있는 위치를 의미한다.

```text
max = 가장 큰 값
maxIndex = 가장 큰 값이 있는 인덱스
```

문제에서 “몇 번째 위치”를 요구하면
`0`번 인덱스 기준인지, `1`번 위치 기준인지 확인해야 한다.

```
System.out.println(maxIndex);     // 0번 인덱스 기준
System.out.println(maxIndex + 1); // 1번 위치 기준
```

## 5. 헷갈린 점 / 주의할 점
- 배열의 인덱스는 `0`부터 시작한다.
- 배열의 마지막 인덱스는 `배열 길이 - 1`이다.
- 배열은 생성할 때 길이를 정해야 하며, 한 번 생성한 배열의 길이는 바꿀 수 없다.
- `arr.length`는 2차원 배열의 행 개수다.
- `arr[row].length`는 특정 행의 열 개수다.
- 인덱스가 필요하면 향상된 for문보다 일반 for문을 사용해야 한다.
- `min`, `max`는 보통 첫 번째 원소로 초기화한다.
- 입력값이 0개일 가능성이 있다면 `numbers[0]`에 접근하기 전에 배열 길이를 확인해야 한다.
- 최댓값이 바뀔 때 `maxIndex`도 함께 바꿔야 한다.
- 평균을 구할 때 정수 나눗셈에 주의해야 한다.

## 6. 오늘의 결론
- 배열은 같은 타입의 여러 값을 순서대로 저장할 때 사용한다.
- 배열은 생성할 때 길이를 정해야 하며, 한 번 생성된 길이는 바꿀 수 없다.
- 향상된 for문은 배열의 값을 순서대로 꺼낼 때 편리하지만, 인덱스가 필요한 경우에는 일반 for문을 사용해야 한다.
- 최솟값과 최댓값을 구할 때는 첫 번째 값을 기준으로 초기화하고, 반복문을 돌면서 값을 비교한다.