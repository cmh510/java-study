# String, StringBuilder, 메서드 체이닝

## 1. 한 줄 요약

`String`은 불변 문자열 객체이고, `StringBuilder`는 문자열을 효율적으로 변경할 수 있는 가변 문자열 객체이다.

## 2. 왜 필요한가?

- 문자열은 자바에서 매우 자주 사용된다.
- `String`은 불변 객체라 안전하게 공유할 수 있지만, 문자열을 반복해서 변경할 때는 새 객체가 계속 만들어질 수 있다.
- 이런 경우 `StringBuilder`를 사용하면 하나의 객체 내부 값을 변경하면서 문자열을 효율적으로 조합할 수 있다.

## 3. String 생성 방법

`String` 클래스로 문자열을 만드는 방법은 크게 두 가지가 있다.

```java
String str1 = "hello";
String str2 = new String("hello");
```

### 문자열 리터럴

```java
String str1 = "hello";
```

문자열 리터럴은 보통 문자열 풀에 저장되어 재사용된다.

같은 문자열 리터럴을 여러 번 사용하면 같은 객체를 공유할 수 있다.

```java
String a = "hello";
String b = "hello";

System.out.println(a == b); // true일 수 있음
```

### new String()

```java
String str2 = new String("hello");
```

`new String("hello")`는 새로운 `String` 객체를 직접 생성한다.

```java
String a = "hello";
String b = new String("hello");

System.out.println(a == b);      // false
System.out.println(a.equals(b)); // true
```

`String`은 참조형이므로 변수에는 문자열 객체를 가리키는 참조값이 들어간다.

## 4. String은 불변 객체

`String`은 불변 객체이다.

즉, 한 번 생성된 문자열의 내부 값은 변경할 수 없다.

```java
String str = "hello";

str.concat(" java");

System.out.println(str); // hello
```

문자열을 변경하는 것처럼 보이는 메서드도 실제로는 새로운 `String` 객체를 반환한다.

따라서 변경 결과를 사용하려면 반환값을 변수에 다시 담아야 한다.

```java
String str = "hello";

str = str.concat(" java");

System.out.println(str); // hello java
```

`String`이 불변 객체인 이유는 다음과 같다.

- 사이드 이펙트를 줄일 수 있다.
- 문자열 풀에서 안전하게 공유할 수 있다.
- 문자열 값이 중간에 바뀌지 않아 안정적이다.

## 5. String 비교

`String`을 비교할 때는 보통 `equals()`를 사용한다.

```java
String a = "hello";
String b = new String("hello");

System.out.println(a == b);      // false
System.out.println(a.equals(b)); // true
```

`==`는 참조값을 비교한다.

```text
== = 같은 객체를 가리키는가?
```

`equals()`는 문자열 내용을 비교한다.

```text
equals() = 문자열 내용이 같은가?
```

문자열 리터럴끼리는 `==`가 `true`로 나올 수 있지만, 문자열 비교에서는 항상 `equals()`를 사용하는 것이 안전하다.

## 6. StringBuilder

`StringBuilder`는 문자열을 변경할 수 있는 가변 객체이다.

문자열을 반복해서 추가, 삭제, 수정해야 할 때 사용하면 효율적이다.

```java
StringBuilder sb = new StringBuilder();

sb.append("A");
sb.append("B");
sb.append("C");
sb.append("D");

System.out.println("sb = " + sb);
```

`StringBuilder`는 내부 값을 직접 변경한다.

대표적인 메서드는 다음과 같다.

```java
sb.insert(4, "Java");
sb.delete(4, 8);
sb.reverse();
```

최종 문자열이 필요하면 마지막에 `toString()`으로 `String`으로 변환한다.

```java
String string = sb.toString();
```

문자열 변경 작업이 모두 끝난 후 마지막에 `String`으로 바꾸는 것이 좋다.

## 7. StringBuilder 예제

```java
public class StringBuilderMain {

    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();

        sb.append("A");
        sb.append("B");
        sb.append("C");
        sb.append("D");

        System.out.println("sb = " + sb);

        sb.insert(4, "Java");
        System.out.println("insert = " + sb);

        sb.delete(4, 8);
        System.out.println("delete = " + sb);

        sb.reverse();
        System.out.println("reverse = " + sb);

        String string = sb.toString();
        System.out.println("string = " + string);
    }
}
```

## 8. String 최적화

자바 컴파일러는 문자열 리터럴끼리 더하는 코드를 자동으로 합쳐준다.

```java
String helloWorld = "Hello, " + "World!";
```

컴파일 시점에 다음과 비슷하게 최적화될 수 있다.

```java
String helloWorld = "Hello, World!";
```

문자열 변수를 더하는 경우에는 컴파일 시점에 실제 값을 알 수 없기 때문에 단순히 하나의 문자열로 합칠 수 없다.

```java
String result = str1 + str2;
```

이런 경우 자바는 내부적으로 `StringBuilder`를 사용하는 방식으로 최적화할 수 있다.

```java
String result = new StringBuilder()
        .append(str1)
        .append(str2)
        .toString();
```

그래서 간단한 문자열 연결에서는 직접 `StringBuilder`를 쓰지 않아도 괜찮은 경우가 많다.

## 9. 루프 안에서 문자열 더하기

루프 안에서 문자열을 반복해서 더하는 경우에는 주의해야 한다.

```java
String result = "";

for (int i = 0; i < 100000; i++) {
    result += "Hello Java ";
}
```

이 코드는 반복할 때마다 새로운 문자열 객체가 계속 만들어질 수 있다.

개념적으로는 다음과 비슷하게 동작한다.

```java
String result = "";

for (int i = 0; i < 100000; i++) {
    result = new StringBuilder()
            .append(result)
            .append("Hello Java ")
            .toString();
}
```

반복 횟수만큼 객체 생성과 복사가 발생할 수 있으므로 성능이 나빠질 수 있다.

이럴 때는 `StringBuilder`를 반복문 밖에서 한 번 만들고, 반복문 안에서는 `append()`를 사용하는 것이 좋다.

```java
StringBuilder sb = new StringBuilder();

for (int i = 0; i < 100000; i++) {
    sb.append("Hello Java ");
}

String result = sb.toString();
```

## 10. StringBuilder를 직접 쓰면 좋은 경우

다음 상황에서는 `StringBuilder`를 직접 사용하는 것이 좋다.

- 반복문에서 문자열을 반복해서 연결할 때
- 조건문을 통해 동적으로 문자열을 조합할 때
- 복잡한 문자열의 특정 부분을 변경해야 할 때
- 매우 긴 문자열이나 대용량 문자열을 다룰 때

반대로 짧고 단순한 문자열 연결은 `+` 연산자를 사용해도 괜찮은 경우가 많다.

## 11. 메서드 체이닝

메서드 체이닝은 메서드가 자기 자신을 반환해서, 여러 메서드 호출을 이어서 작성하는 방식이다.

일반적인 호출 방식은 다음과 같다.

```java
ValueAdder adder = new ValueAdder();

adder.add(1);
adder.add(2);
adder.add(3);

int result = adder.getValue();
```

메서드가 자기 자신을 반환하면 다음처럼 이어서 호출할 수 있다.

```java
ValueAdder adder = new ValueAdder();

int result = adder.add(1)
        .add(2)
        .add(3)
        .getValue();
```

이런 방식이 메서드 체이닝이다.

```text
adder.add(1) -> adder 반환
adder.add(2) -> adder 반환
adder.add(3) -> adder 반환
getValue() -> 최종 값 반환
```

## 12. StringBuilder와 메서드 체이닝

`StringBuilder`의 많은 메서드는 자기 자신을 반환한다.

그래서 메서드 체이닝 방식으로 사용할 수 있다.

```java
StringBuilder sb = new StringBuilder();

String string = sb.append("A")
        .append("B")
        .append("C")
        .append("D")
        .insert(4, "Java")
        .delete(4, 8)
        .reverse()
        .toString();

System.out.println("string = " + string);
```

`append()`, `insert()`, `delete()`, `reverse()`는 같은 `StringBuilder` 객체를 변경하고 자기 자신을 반환한다.

마지막에 `toString()`을 호출해 `String`으로 변환한다.

## 13. 헷갈린 점 / 주의할 점

- `String`은 참조형이다.
- `String`은 불변 객체이다.
- 문자열을 변경하는 것처럼 보이는 메서드도 실제로는 새로운 `String`을 반환한다.
- 변경 결과를 사용하려면 반환값을 변수에 다시 담아야 한다.
- 문자열 비교에는 보통 `equals()`를 사용한다.
- `==`는 참조값 비교이고, `equals()`는 문자열 내용 비교이다.
- 문자열 리터럴은 문자열 풀에서 재사용될 수 있다.
- `new String("hello")`는 별도의 객체를 만든다.
- 단순 문자열 연결은 `+`를 사용해도 괜찮은 경우가 많다.
- 반복문에서 문자열을 계속 더할 때는 `StringBuilder`를 사용하는 것이 좋다.
- `StringBuilder`는 가변 객체이다.
- `StringBuilder` 작업이 끝나면 `toString()`으로 `String`으로 변환한다.
- 메서드 체이닝은 메서드가 자기 자신을 반환할 때 가능하다.

## 14. 오늘의 결론

- `String`은 불변 객체라 안전하게 공유할 수 있지만, 반복 변경에는 비효율적일 수 있다.
- 문자열 비교는 참조값이 아니라 내용을 비교해야 하므로 `equals()`를 사용한다.
- `StringBuilder`는 문자열을 자주 변경할 때 효율적인 가변 객체이다.
- 루프 안에서 문자열을 반복해서 더할 때는 `StringBuilder`를 사용하는 것이 좋다.
- 메서드 체이닝을 사용하면 여러 메서드 호출을 이어서 간결하게 작성할 수 있다.