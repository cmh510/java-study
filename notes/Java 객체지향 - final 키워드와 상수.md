# final과 상수

## 1. 한 줄 요약

`final`은 변수, 클래스, 메서드에 붙여 변경을 제한하는 키워드이다.

## 2. 왜 필요한가?

- 프로그램에서 값이 바뀌면 안 되는 경우가 있다.
- 예를 들어 최대 사용자 수, 할인율, 기본 설정값처럼 한 번 정해지면 변하지 않아야 하는 값은 실수로 변경되면 문제가 생길 수 있다.
- `final`을 사용하면 값을 한 번만 할당하도록 제한해 코드의 안정성을 높일 수 있다.

## 3. final 변수

`final`이 붙은 변수는 한 번만 값을 할당할 수 있다.

```java
final int value = 10;

value = 20; // 컴파일 오류
```

`final` 변수는 반드시 한 번은 초기화해야 한다.

초기화 방법은 대표적으로 두 가지가 있다.

```java
final int value = 10; // 선언 시 바로 초기화
```

또는 생성자에서 초기화할 수 있다.

```java
public class Member {

    private final String name;

    public Member(String name) {
        this.name = name;
    }
}
```

생성자에서 초기화하는 `final` 필드는 객체마다 다른 값을 가질 수 있다.

```java
Member member1 = new Member("userA");
Member member2 = new Member("userB");
```

이 경우 `member1`의 `name`과 `member2`의 `name`은 서로 다를 수 있지만, 각 객체 안에서는 한 번 정해진 뒤 바뀌지 않는다.

## 4. 상수

상수는 단 하나만 존재하는 변하지 않는 고정된 값이다.

자바에서는 보통 `static final`을 사용해 상수를 만든다.

```java
public static final int MAX_USERS = 100;
```

`static final`로 선언된 변수는 클래스 단위로 하나만 존재하고, 모든 객체가 함께 공유한다.

상수 이름은 관례상 대문자를 사용하고, 단어 구분은 `_`로 한다.

```java
public static final double DEFAULT_DISCOUNT_RATE = 0.1;
public static final int MAX_RETRY_COUNT = 3;
```

상수를 사용하면 숫자나 문자열을 코드에 직접 쓰는 것보다 의미가 명확해진다.

```java
if (retryCount > MAX_RETRY_COUNT) {
    System.out.println("재시도 횟수를 초과했습니다.");
}
```

## 5. final과 참조형 변수

참조형 변수에 `final`이 붙으면 참조값을 다른 객체로 바꿀 수 없다.

```java
final Member member = new Member("userA");

member = new Member("userB"); // 컴파일 오류
```

하지만 참조하고 있는 객체의 내부 값은 변경될 수 있다.

```java
final Member member = new Member("userA");

member.changeName("userB"); // 가능할 수 있음
```

즉, `final`은 참조 변수가 가리키는 대상을 바꾸지 못하게 할 뿐, 객체 내부 상태 변경까지 막는 것은 아니다.

객체 내부 상태까지 바꾸지 못하게 하려면 객체 자체를 불변 객체로 설계해야 한다.

## 6. 클래스와 메서드에 사용되는 final

### final 클래스

클래스에 `final`을 붙이면 더 이상 상속할 수 없다.

```java
public final class MyClass {
}
```

```java
public class Child extends MyClass {
    // 컴파일 오류
}
```

즉, `final class`는 상속을 막는 클래스이다.

대표적으로 `String` 클래스는 `final` 클래스이다.

### final 메서드

메서드에 `final`을 붙이면 자식 클래스에서 오버라이딩할 수 없다.

```java
public class Parent {

    public final void print() {
        System.out.println("부모 메서드");
    }
}
```

```java
public class Child extends Parent {

    @Override
    public void print() {
        // 컴파일 오류
    }
}
```

즉, `final method`는 자식 클래스가 해당 메서드의 동작을 바꾸지 못하게 한다.

## 7. 헷갈린 점 / 주의할 점

- `final` 변수는 한 번만 값을 할당할 수 있다.
- `final` 변수는 반드시 한 번은 초기화해야 한다.
- 지역 변수에 `final`을 붙이면 해당 변수는 이후 재할당할 수 없다.
- 필드에 `final`을 붙이면 선언 시 초기화하거나 생성자에서 초기화해야 한다.
- `static final`은 클래스 단위로 하나만 존재하는 상수를 만들 때 사용한다.
- 상수 이름은 관례상 대문자와 `_`를 사용한다.
- 참조형 변수에 `final`이 붙으면 참조값 변경은 불가능하지만, 객체 내부 상태는 변경될 수 있다.
- 객체 내부 상태까지 바꾸지 못하게 하려면 불변 객체로 설계해야 한다.
- 클래스에 `final`을 붙이면 상속할 수 없다.
- 메서드에 `final`을 붙이면 오버라이딩할 수 없다.

## 8. 오늘의 결론

- `final`은 값을 한 번만 할당하도록 제한하는 키워드이다.
- `static final`은 변하지 않는 공유 값인 상수를 만들 때 사용한다.
- 참조형 변수의 `final`은 참조 대상 변경을 막지만, 객체 내부 변경까지 막지는 않는다.
- 클래스의 `final`은 상속을 막고, 메서드의 `final`은 오버라이딩을 막는다.