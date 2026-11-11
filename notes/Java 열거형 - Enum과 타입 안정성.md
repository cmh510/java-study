# 문자열 타입 안정성과 Enum

## 1. 한 줄 요약

문자열로 정해진 값을 표현하면 오타나 잘못된 값이 들어갈 수 있고, `enum`을 사용하면 정해진 값만 사용하도록 제한할 수 있다.

## 2. 왜 필요한가?

- 회원 등급, 주문 상태, 권한처럼 정해진 값만 허용해야 하는 경우가 있다.
- 이런 값을 문자열로 표현하면 `"GOLD"`, `"gold"`, `"DIAMONDD"`처럼 잘못된 값이 들어가도 컴파일 시점에 막을 수 없다.
- `enum`을 사용하면 미리 정의한 값만 사용할 수 있어 타입 안정성과 데이터 일관성을 높일 수 있다.

## 3. 문자열 사용의 문제점

문자열은 사용하기 쉽지만, 어떤 값이든 넣을 수 있기 때문에 도메인 값을 표현할 때 안전하지 않을 수 있다.

```java
public class DiscountService {

    public int discount(String grade, int price) {
        int discountPercent = 0;

        if (grade.equals("BASIC")) {
            discountPercent = 10;
        } else if (grade.equals("GOLD")) {
            discountPercent = 20;
        } else if (grade.equals("DIAMOND")) {
            discountPercent = 30;
        } else {
            System.out.println(grade + ": 할인X");
        }

        return price * discountPercent / 100;
    }
}
```

```java
public class StringGradeEx {

    public static void main(String[] args) {
        int price = 10000;

        DiscountService discountService = new DiscountService();

        int vip = discountService.discount("VIP", price);
        int diamondd = discountService.discount("DIAMONDD", price);
        int gold = discountService.discount("gold", price);

        System.out.println("VIP 등급의 할인 금액: " + vip);
        System.out.println("DIAMONDD 등급의 할인 금액: " + diamondd);
        System.out.println("gold 등급의 할인 금액: " + gold);
    }
}
```

위 코드의 문제점은 다음과 같다.

- 존재하지 않는 `"VIP"` 등급을 입력할 수 있다.
- `"DIAMONDD"`처럼 오타가 발생해도 컴파일 오류가 나지 않는다.
- `"GOLD"`, `"gold"`, `"Gold"`처럼 표현 방식이 달라질 수 있다.
- 잘못된 값이 런타임에서야 발견되어 디버깅이 어려울 수 있다.

정리하면:

```text
String = 표현은 쉽지만 값의 제한이 약하다.
```

## 4. 타입 안전 열거형 패턴

타입 안전 열거형 패턴은 `enum`이 없던 시절에 정해진 객체만 사용하도록 만들던 방식이다.

외부에서 객체를 마음대로 생성하지 못하게 생성자를 `private`으로 막고, 클래스 내부에 미리 정해진 상수 인스턴스만 제공한다.

```java
public class ClassGrade {

    public static final ClassGrade BASIC = new ClassGrade();
    public static final ClassGrade GOLD = new ClassGrade();
    public static final ClassGrade DIAMOND = new ClassGrade();

    private ClassGrade() {
    }
}
```

이렇게 하면 외부에서는 다음처럼 직접 객체를 만들 수 없다.

```java
ClassGrade grade = new ClassGrade(); // 오류
```

대신 미리 제공된 상수만 사용할 수 있다.

```java
ClassGrade grade = ClassGrade.GOLD;
```

서비스 메서드도 문자열이 아니라 `ClassGrade` 타입을 받도록 만들 수 있다.

```java
public int discount(ClassGrade grade, int price) {
    if (grade == ClassGrade.BASIC) {
        return price * 10 / 100;
    }

    if (grade == ClassGrade.GOLD) {
        return price * 20 / 100;
    }

    if (grade == ClassGrade.DIAMOND) {
        return price * 30 / 100;
    }

    return 0;
}
```

장점:

- 정해진 객체만 사용할 수 있다.
- 잘못된 문자열 입력을 막을 수 있다.
- 메서드 매개변수 타입으로 제한할 수 있어 타입 안정성이 높아진다.
- 데이터 일관성이 보장된다.

단점:

- 직접 구현해야 할 코드가 많다.
- `private` 생성자, 상수 인스턴스 등 신경 써야 할 부분이 많다.
- 상수 이름 출력, 전체 목록 조회 같은 기능을 직접 만들어야 한다.

## 5. Enum Type

`enum`은 타입 안전 열거형 패턴을 언어 차원에서 쉽게 사용할 수 있도록 지원하는 기능이다.

```java
public enum Grade {
    BASIC, GOLD, DIAMOND
}
```

`Grade` 타입에는 `BASIC`, `GOLD`, `DIAMOND`만 들어갈 수 있다.

```java
Grade grade = Grade.GOLD;
```

잘못된 값은 컴파일 시점에 막을 수 있다.

```java
Grade grade = "GOLD"; // 오류
Grade grade = Grade.VIP; // VIP가 없으면 오류
```

`enum`을 사용한 할인 서비스는 다음처럼 작성할 수 있다.

```java
public class DiscountService {

    public int discount(Grade grade, int price) {
        int discountPercent = 0;

        if (grade == Grade.BASIC) {
            discountPercent = 10;
        } else if (grade == Grade.GOLD) {
            discountPercent = 20;
        } else if (grade == Grade.DIAMOND) {
            discountPercent = 30;
        }

        return price * discountPercent / 100;
    }
}
```

장점:

- 미리 정의된 상수만 사용할 수 있다.
- 잘못된 값은 컴파일 시점에 막을 수 있다.
- 문자열보다 오타 위험이 줄어든다.
- 코드가 더 명확하고 간결해진다.
- 새로운 등급을 추가할 때 `enum`에 상수를 추가해 확장할 수 있다.

## 6. Enum 주요 메서드

### values()

모든 enum 상수를 배열로 반환한다.

```java
Grade[] values = Grade.values();

for (Grade grade : values) {
    System.out.println(grade);
}
```

### valueOf(String name)

문자열과 일치하는 enum 상수를 반환한다.

```java
Grade grade = Grade.valueOf("GOLD");
```

일치하는 상수가 없으면 예외가 발생한다.

```java
Grade grade = Grade.valueOf("VIP"); // IllegalArgumentException
```

### name()

enum 상수의 이름을 문자열로 반환한다.

```java
String name = Grade.GOLD.name(); // "GOLD"
```

### ordinal()

enum 상수의 선언 순서를 반환한다. 순서는 `0`부터 시작한다.

```java
int order = Grade.GOLD.ordinal();
```

하지만 `ordinal()`은 가급적 사용하지 않는 것이 좋다.

enum 상수의 선언 위치가 바뀌거나 중간에 새 상수가 추가되면 값이 달라질 수 있기 때문이다.

```text
기존:
BASIC = 0
GOLD = 1
DIAMOND = 2

SILVER 추가 후:
BASIC = 0
SILVER = 1
GOLD = 2
DIAMOND = 3
```

### toString()

기본적으로 enum 상수의 이름을 문자열로 반환하지만, 필요하면 오버라이딩할 수 있다.

```java
String text = Grade.GOLD.toString();
```

디버깅이나 화면 출력용 문자열은 `toString()`을 사용할 수 있지만, 내부 식별용으로는 보통 `name()`을 더 신뢰한다.

### name()과 toString() 차이

`name()`은 enum 상수의 실제 이름을 문자열로 반환한다.  
`toString()`은 기본적으로 `name()`과 같은 값을 반환하지만, 오버라이딩해서 출력용 문자열로 바꿀 수 있다.

```java
Grade.GOLD.name();     // "GOLD"
Grade.GOLD.toString(); // 기본값은 "GOLD"
```

`toString()`을 오버라이딩하면 결과가 달라질 수 있다.

```java
Grade.GOLD.name();     // "GOLD"
Grade.GOLD.toString(); // "골드 등급"
```

`valueOf()`는 `toString()` 값이 아니라 `name()` 값을 기준으로 enum 상수를 찾는다.

```java
Grade.valueOf("GOLD");    // 가능
Grade.valueOf("골드 등급"); // 불가능
```

정리하면 `name()`은 내부 식별용, `toString()`은 출력용에 가깝다.

## 7. Enum과 static import

`static import`를 사용하면 enum 상수를 클래스 이름 없이 사용할 수 있다.

```java
import static Grade.BASIC;
import static Grade.GOLD;
import static Grade.DIAMOND;
```

```java
discountService.discount(GOLD, price);
```

코드가 짧아질 수 있지만, 어떤 enum의 상수인지 헷갈릴 수 있으므로 적절히 사용해야 한다.

## 8. Enum의 특징

열거형은 내부적으로 `java.lang.Enum`을 자동으로 상속받는다.

따라서 enum은 다른 클래스를 추가로 상속받을 수 없다.

```text
enum은 이미 java.lang.Enum을 상속받는다.
따라서 다른 클래스를 extends 할 수 없다.
```

하지만 인터페이스는 구현할 수 있다.

```java
public enum Grade implements Printable {
    BASIC, GOLD, DIAMOND
}
```

또한 enum 안에 필드, 생성자, 메서드를 정의할 수 있다.

```java
public enum Grade {
    BASIC(10),
    GOLD(20),
    DIAMOND(30);

    private final int discountPercent;

    Grade(int discountPercent) {
        this.discountPercent = discountPercent;
    }

    public int getDiscountPercent() {
        return discountPercent;
    }
}
```

이렇게 하면 할인율을 enum이 직접 가질 수 있다.

```java
int percent = Grade.GOLD.getDiscountPercent();
```

## 9. 헷갈린 점 / 주의할 점

- 문자열은 어떤 값이든 들어갈 수 있어 타입 안정성이 낮다.
- 문자열 오타는 컴파일 시점에 잡히지 않는다.
- enum은 미리 정의한 상수만 사용할 수 있다.
- enum에 없는 값은 컴파일 시점에 오류가 난다.
- `valueOf()`는 문자열이 잘못되면 런타임 예외가 발생한다.
- `ordinal()`은 enum 선언 순서에 의존하므로 가급적 사용하지 않는다.
- `toString()`은 오버라이딩할 수 있지만, `name()`은 enum 상수 이름을 그대로 반환한다.
- enum은 다른 클래스를 상속할 수 없지만, 인터페이스는 구현할 수 있다.
- enum도 클래스처럼 필드, 생성자, 메서드를 가질 수 있다.

## 10. 오늘의 결론

- 문자열로 등급이나 상태를 표현하면 오타와 잘못된 값 입력을 막기 어렵다.
- 타입 안전 열거형 패턴은 정해진 객체만 사용하도록 제한하는 방식이다.
- `enum`은 타입 안전 열거형 패턴을 자바가 문법으로 지원하는 기능이다.
- `enum`을 사용하면 타입 안정성, 데이터 일관성, 코드 가독성을 높일 수 있다.
- 도메인에서 정해진 값만 허용해야 한다면 문자열보다 `enum`을 사용하는 것이 좋다.