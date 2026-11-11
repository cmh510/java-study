# 래퍼 클래스와 java.lang 유틸리티

## 1. 한 줄 요약

래퍼 클래스는 기본형 값을 객체처럼 다룰 수 있게 감싸는 클래스이며, 컬렉션과 제네릭처럼 객체가 필요한 곳에서 기본형 값을 사용할 수 있게 해준다.

## 2. 왜 필요한가?

- 자바의 기본형은 값 자체를 저장하므로 빠르고 단순하지만, 객체가 아니다.
- 그래서 객체가 필요한 기능에서는 기본형을 그대로 사용할 수 없다.
- 예를 들어 컬렉션 프레임워크와 제네릭은 참조형 타입을 사용해야 한다.

```java
// List<int> numbers = new ArrayList<>(); // 불가능
List<Integer> numbers = new ArrayList<>(); // 가능
```

또한 기본형은 `null`을 가질 수 없다.

```java
int value = null; // 컴파일 오류
Integer value = null; // 가능
```

값이 없음이라는 상태를 표현해야 할 때는 래퍼 클래스가 필요할 수 있다.

## 3. 래퍼 클래스

특정 기본형 값을 감싸서 객체처럼 다룰 수 있게 만든 클래스를 래퍼 클래스라고 한다.

자바는 기본형에 대응하는 래퍼 클래스를 제공한다.

| 기본형 | 래퍼 클래스 |
|---|---|
| `byte` | `Byte` |
| `short` | `Short` |
| `int` | `Integer` |
| `long` | `Long` |
| `float` | `Float` |
| `double` | `Double` |
| `char` | `Character` |
| `boolean` | `Boolean` |

자바가 제공하는 래퍼 클래스는 다음 특징을 가진다.

- 불변 객체이다.
- 값을 비교할 때는 보통 `equals()`를 사용한다.
- 내부 값을 출력하기 좋게 `toString()`이 재정의되어 있다.

## 4. 래퍼 클래스 생성과 박싱

기본형 값을 래퍼 클래스로 바꾸는 것을 박싱이라고 한다.

```java
int value = 10;

Integer integerObj = Integer.valueOf(value);
```

`new Integer(10)`도 과거에는 사용할 수 있었지만, 지금은 권장되지 않는다.

```java
Integer newInteger = new Integer(10); // 권장하지 않음
```

대신 `valueOf()`를 사용한다.

```java
Integer integerObj = Integer.valueOf(10);
Long longObj = Long.valueOf(100);
Double doubleObj = Double.valueOf(10.5);
```

`Integer.valueOf()`는 자주 사용하는 값 일부를 재사용할 수 있다.

예를 들어 `Integer`는 보통 `-128 ~ 127` 범위의 값을 캐싱해서 재사용한다.

```java
Integer a = Integer.valueOf(10);
Integer b = Integer.valueOf(10);

System.out.println(a == b); // true일 수 있음
```

하지만 이 캐싱에 의존해서 `==`로 비교하면 안 된다. 값 비교는 `equals()`를 사용하는 것이 안전하다.

## 5. 언박싱

래퍼 클래스 안에 들어 있는 기본형 값을 다시 꺼내는 것을 언박싱이라고 한다.

```java
Integer integerObj = Integer.valueOf(10);

int intValue = integerObj.intValue();
```

타입별로 값을 꺼내는 메서드가 있다.

```java
int intValue = integerObj.intValue();
long longValue = longObj.longValue();
double doubleValue = doubleObj.doubleValue();
```

정리하면:

```text
박싱 = 기본형 -> 래퍼 클래스
언박싱 = 래퍼 클래스 -> 기본형
```

## 6. 래퍼 클래스 비교

래퍼 클래스는 객체이므로 `==`는 참조값을 비교한다.

```java
Integer a = Integer.valueOf(1000);
Integer b = Integer.valueOf(1000);

System.out.println(a == b);      // false일 수 있음
System.out.println(a.equals(b)); // true
```

래퍼 클래스는 내부 값을 비교하도록 `equals()`를 재정의해두었다.

따라서 값 비교에는 `equals()`를 사용한다.

```java
Integer a = Integer.valueOf(10);
Integer b = Integer.valueOf(10);

System.out.println(a.equals(b)); // true
```

참고로 래퍼 클래스는 `toString()`도 재정의되어 있어서 객체를 출력하면 내부 값이 문자열로 출력된다.

```java
Integer value = Integer.valueOf(10);

System.out.println(value); // 10
```

## 7. 오토 박싱과 오토 언박싱

오토 박싱은 기본형을 래퍼 클래스로 자동 변환하는 기능이다.

```java
int value = 7;

Integer boxedValue = value;
```

컴파일러가 다음 코드처럼 바꿔준다고 이해할 수 있다.

```java
Integer boxedValue = Integer.valueOf(value);
```

오토 언박싱은 래퍼 클래스를 기본형으로 자동 변환하는 기능이다.

```java
Integer boxedValue = Integer.valueOf(7);

int unboxedValue = boxedValue;
```

컴파일러가 다음 코드처럼 바꿔준다고 이해할 수 있다.

```java
int unboxedValue = boxedValue.intValue();
```

즉, 오토 박싱과 오토 언박싱은 컴파일러가 개발자 대신 `valueOf()`와 `xxxValue()`를 추가해주는 기능이다.

## 8. 래퍼 클래스 주요 메서드

### valueOf()

래퍼 타입을 반환한다.

숫자와 문자열을 모두 지원한다.

```java
Integer a = Integer.valueOf(10);
Integer b = Integer.valueOf("10");
```

### parseInt()

문자열을 기본형으로 변환한다.

```java
int value = Integer.parseInt("10");
```

다른 타입에도 비슷한 메서드가 있다.

```java
long longValue = Long.parseLong("100");
double doubleValue = Double.parseDouble("10.5");
```

### compareTo()

현재 값과 인수로 넘어온 값을 비교한다.

```java
Integer a = 10;
Integer b = 20;

int result = a.compareTo(b);
```

결과는 다음과 같다.

```text
내 값이 더 크면 양수
같으면 0
내 값이 더 작으면 음수
```

강의에서는 보통 `1`, `0`, `-1`처럼 설명하지만, 실제로는 양수, 0, 음수로 이해하는 것이 더 정확하다.

### sum(), min(), max()

간단한 연산을 제공하는 static 메서드이다.

```java
int sum = Integer.sum(10, 20);
int min = Integer.min(10, 20);
int max = Integer.max(10, 20);
```

## 9. parseInt()와 valueOf() 차이

`parseInt()`는 기본형을 반환한다.

```java
int value = Integer.parseInt("10");
```

`valueOf()`는 래퍼 타입을 반환한다.

```java
Integer value = Integer.valueOf("10");
```

정리하면:

```text
parseInt("10") = int 반환
valueOf("10") = Integer 반환
```

필요한 타입에 맞게 선택해서 사용하면 된다.

## 10. 래퍼 클래스 성능

기본형 연산이 래퍼 클래스 연산보다 더 빠르다.

래퍼 클래스는 객체이므로 박싱, 언박싱, 객체 생성 또는 참조 처리 비용이 생길 수 있다.

하지만 일반적인 애플리케이션에서는 이 차이가 큰 문제가 되지 않는 경우가 많다.

CPU 연산을 매우 많이 수행하거나, 수만~수십만 번 이상 반복해서 연산해야 하는 특수한 경우에는 기본형을 사용해 성능을 고려할 수 있다.

그렇지 않은 일반적인 경우에는 유지보수하기 좋은 코드를 먼저 고민하는 것이 좋다.

```text
일반적인 코드 = 유지보수 우선
대량 반복 연산 = 기본형 성능 고려
```

## 11. Class 클래스

`Class` 클래스는 클래스의 정보를 다룰 때 사용한다.

주요 기능은 다음과 같다.

- 클래스 이름 조회
- 부모 클래스 정보 조회
- 인터페이스 정보 조회
- 접근 제한자 정보 조회
- 필드, 메서드, 생성자 정보 조회
- 리플렉션을 통한 객체 생성과 메서드 호출
- 애노테이션 조회
- 동적 클래스 로딩

예를 들어 객체의 클래스 정보를 얻을 수 있다.

```java
String str = "hello";

Class<?> clazz = str.getClass();

System.out.println(clazz.getName());
```

클래스를 이름으로 동적으로 로딩할 수도 있다.

```java
Class<?> clazz = Class.forName("java.lang.String");
```

다만 리플렉션은 일반적인 코드보다 복잡하고 성능 비용도 있을 수 있으므로 필요한 경우에 신중하게 사용한다.

## 12. Random 클래스

랜덤 값을 만들 때는 `Math.random()`을 사용할 수도 있지만, `Random` 클래스를 사용하면 더 다양한 형태의 랜덤 값을 만들 수 있다.

```java
Random random = new Random();

int number = random.nextInt(10); // 0부터 9까지
boolean flag = random.nextBoolean();
double value = random.nextDouble();
```

참고로 `Math.random()`도 내부적으로 랜덤 기능을 사용해 `0.0` 이상 `1.0` 미만의 난수를 반환한다.

```java
double value = Math.random();
```

## 13. 헷갈린 점 / 주의할 점

- 기본형은 객체가 아니므로 컬렉션과 제네릭에 직접 사용할 수 없다.
- 기본형은 `null`을 가질 수 없다.
- 래퍼 클래스는 기본형 값을 객체처럼 감싼 클래스이다.
- 래퍼 클래스는 불변 객체이다.
- `new Integer(10)`은 권장되지 않으며 `Integer.valueOf(10)`을 사용한다.
- 박싱은 기본형을 래퍼 클래스로 바꾸는 것이다.
- 언박싱은 래퍼 클래스에서 기본형 값을 꺼내는 것이다.
- 오토 박싱과 오토 언박싱은 컴파일러가 자동으로 처리한다.
- 래퍼 클래스의 `==`는 참조값 비교이다.
- 래퍼 클래스 값 비교는 `equals()`를 사용하는 것이 안전하다.
- `Integer.valueOf()`의 캐싱 때문에 작은 숫자는 `==`가 true처럼 보일 수 있지만, 여기에 의존하면 안 된다.
- `parseInt()`는 기본형을 반환하고, `valueOf()`는 래퍼 타입을 반환한다.
- `compareTo()`는 양수, 0, 음수를 반환한다고 이해하는 것이 정확하다.
- 성능이 매우 중요한 대량 연산이 아니라면 유지보수하기 좋은 코드를 먼저 고려한다.

## 14. 오늘의 결론

- 래퍼 클래스는 기본형 값을 객체처럼 다루기 위해 사용한다.
- 컬렉션과 제네릭에서는 기본형 대신 래퍼 클래스를 사용한다.
- 기본형과 래퍼 클래스 사이에는 박싱과 언박싱이 일어난다.
- 오토 박싱과 오토 언박싱 덕분에 대부분의 경우 변환 코드를 직접 작성하지 않아도 된다.
- 래퍼 클래스는 객체이므로 값 비교에는 `equals()`를 사용하는 것이 안전하다.
- `Class` 클래스는 클래스 메타 정보를 다루고, `Random` 클래스는 다양한 랜덤 값을 만들 때 사용한다.