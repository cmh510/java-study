# 메서드 기본 개념과 오버로딩

## 1. 한 줄 요약

메서드는 특정 기능을 이름으로 묶어 재사용할 수 있게 만든 코드 블록이다.

## 2. 왜 필요한가?

- 같은 코드를 여러 번 반복해서 작성하면 코드가 길어지고 수정하기 어려워진다.
- 메서드를 사용하면 기능을 나누어 작성할 수 있고, 필요한 곳에서 다시 호출할 수 있다.
- 메서드 사용의 장점은 다음과 같다.
  - 코드 재사용
  - 코드 가독성 향상
  - 코드 유지보수 편리
  - 기능 단위 분리
  - 중복 코드 감소

## 3. 이름 짓기 관례

변수 이름은 일반적으로 명사를 사용한다.

```java
String customerName;
int totalSum;
```

메서드 이름은 일반적으로 동사로 시작한다.

```java
printReport();
calculateSum();
readNumbers();
```

이름만 보고 역할을 알 수 있도록 작성하는 것이 좋다.

## 4. 메서드 호출과 용어

메서드를 사용하는 흐름은 메서드 정의와 메서드 호출로 나눌 수 있다.

```java
public static int call(String str, int age) {
    return age;
}
```

```java
call("hello", 20);
```

### 메서드 정의

메서드가 어떤 값을 받고, 어떤 기능을 수행하고, 어떤 값을 반환하는지 작성하는 부분이다.

```java
public static int call(String str, int age){}
```

### 메서드 호출

정의된 메서드를 실제로 실행하는 것이다.

```java
call("hello", 20);
```

### 인수, 인자

메서드를 호출할 때 넘기는 실제 값이다.

```java
"hello", 20
```

인수 또는 인자라고 부르며, 영어로는 Argument라고 한다.

### 매개변수

메서드를 정의할 때 선언하는 변수이다.

```java
String str, int age
```

매개변수는 파라미터, 영어로 Parameter라고도 한다.

정리하면:

```text
인수/인자 = 메서드를 호출할 때 넘기는 실제 값
매개변수 = 메서드를 정의할 때 값을 받기 위해 선언한 변수
```

## 5. 메서드 오버로딩

메서드 오버로딩은 같은 이름의 메서드를 여러 개 정의하는 것이다.

단, 매개변수의 타입, 개수, 순서가 달라야 한다.

```java
public static int add(int a, int b) {
    return a + b;
}
```

```java
public static double add(double a, double b) {
    return a + b;
}
```

```java
public static int add(int a, int b, int c) {
    return a + b + c;
}
```

위 메서드들은 모두 이름이 `add`이지만 매개변수가 다르므로 오버로딩이 가능하다.

### 오버로딩이 가능한 경우

```java
add(int a, int b)
add(double a, double b)
add(int a, int b, int c)
add(String a, int b)
add(int a, String b)
```

매개변수의 타입, 개수, 순서가 다르면 오버로딩이 가능하다.

### 오버로딩이 불가능한 경우

반환 타입만 다른 경우는 오버로딩으로 인정되지 않는다.

```java
public static int add(int a, int b) {
    return a + b;
}

public static double add(int a, int b) {
    return a + b;
}
```

위 코드는 매개변수가 같고 반환 타입만 다르기 때문에 컴파일 오류가 발생한다.

## 6. 메서드 시그니처

메서드 시그니처는 메서드를 구분하는 기준이다.

자바에서 메서드 시그니처는 다음으로 구성된다.

```text
메서드 이름 + 매개변수 타입과 순서
```

예를 들어:

```java
add(int, int)
add(double, double)
add(int, String)
add(String, int)
```

반환 타입은 메서드 시그니처에 포함되지 않는다.

그래서 반환 타입만 다른 메서드는 오버로딩할 수 없다.

## 7. 메서드로 기능 분리하기

배열 통계 문제를 메서드로 분리하면 코드 역할이 더 명확해진다.

문제:

```text
입력: N, 정수 N개
출력: 합, 평균, 최솟값, 최댓값, 최댓값 인덱스
```

메서드 분리 예시:

```java
readNumbers(sc, n) -> int[]
sum(numbers) -> int
average(sum, n) -> double
min(numbers) -> int
max(numbers) -> int
maxIndex(numbers) -> int
printResult(...) -> void
```

`main` 메서드는 전체 흐름만 담당하게 만든다.

```text
입력 -> 계산 메서드 호출 -> 출력
```

이렇게 하면 각 메서드는 하나의 역할에 집중할 수 있다.

## 8. 예제 코드

```java
public static int[] readNumbers(Scanner sc, int n) {
    int[] numbers = new int[n];

    for (int i = 0; i < numbers.length; i++) {
        numbers[i] = sc.nextInt();
    }

    return numbers;
}
```

```java
public static int sum(int[] numbers) {
    int total = 0;

    for (int number : numbers) {
        total += number;
    }

    return total;
}
```

```java
public static double average(int sum, int n) {
    return (double) sum / n;
}
```

```java
public static int min(int[] numbers) {
    int min = numbers[0];

    for (int i = 1; i < numbers.length; i++) {
        if (numbers[i] < min) {
            min = numbers[i];
        }
    }

    return min;
}
```

```java
public static int max(int[] numbers) {
    int max = numbers[0];

    for (int i = 1; i < numbers.length; i++) {
        if (numbers[i] > max) {
            max = numbers[i];
        }
    }

    return max;
}
```

```java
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
```

`min`, `max`, `maxIndex`는 `numbers[0]`을 사용하므로 배열이 비어 있으면 오류가 발생한다.

따라서 실제 프로그램에서는 입력 개수 `n`이 1 이상인지 확인하는 것이 안전하다.

## 9. 헷갈린 점 / 주의할 점

- 변수 이름은 보통 명사로 작성한다.
- 메서드 이름은 보통 동사로 시작한다.
- 인수/인자는 메서드 호출 시 전달하는 실제 값이다.
- 매개변수는 메서드 정의에서 값을 받기 위해 선언한 변수이다.
- 오버로딩은 메서드 이름이 같고, 매개변수의 타입, 개수, 순서가 달라야 가능하다.
- 반환 타입만 다른 것은 오버로딩으로 인정되지 않는다.
- 메서드 시그니처에는 반환 타입이 포함되지 않는다.
- 메서드는 하나의 역할에 집중하도록 나누는 것이 좋다.
- `numbers[0]`을 사용하는 메서드는 배열이 비어 있지 않다는 전제가 필요하다.

## 10. 오늘의 결론

- 메서드는 기능을 이름으로 묶어 재사용하기 위한 문법이다.
- 메서드를 사용하면 중복을 줄이고 코드 흐름을 더 읽기 쉽게 만들 수 있다.
- 인수는 호출할 때 넘기는 값이고, 매개변수는 메서드가 값을 받기 위해 선언한 변수이다.
- 메서드 오버로딩은 매개변수의 차이로 같은 이름의 메서드를 여러 개 정의하는 것이다.
- `main`에는 전체 흐름만 남기고, 세부 기능은 메서드로 분리하면 코드가 더 깔끔해진다.