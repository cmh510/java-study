# 자바 예외 처리와 예외 계층

## 1. 한 줄 요약

예외 처리는 프로그램 실행 중 발생한 문제를 잡아서 처리하거나, 처리할 수 없는 경우 밖으로 던지는 자바의 오류 처리 방식이다.

## 2. 왜 필요한가?

- 프로그램 실행 중에는 파일 없음, 네트워크 오류, 잘못된 입력, 데이터 전송 실패 같은 예상치 못한 상황이 발생할 수 있다.
- 예외 처리를 사용하면 이런 상황에서도 프로그램이 갑자기 종료되지 않도록 흐름을 제어하고, 필요한 마무리 작업을 안정적으로 수행할 수 있다.

## 3. 예외 처리 키워드

자바 예외 처리에서 사용하는 주요 키워드는 다음과 같다.

- `try`: 예외가 발생할 수 있는 코드를 작성한다.
- `catch`: 발생한 예외를 잡아서 처리한다.
- `finally`: 예외 발생 여부와 관계없이 실행할 마무리 코드를 작성한다.
- `throw`: 예외 객체를 직접 발생시킨다.
- `throws`: 메서드 밖으로 예외를 던질 수 있음을 선언한다.

```java
try {
    // 예외가 발생할 수 있는 코드
} catch (Exception e) {
    // 예외 처리 코드
} finally {
    // 마무리 코드
}
```

## 4. 예외 계층

자바의 예외도 객체이며, 최상위 부모는 `Object`이다.

```text
Object
 └─ Throwable
     ├─ Error
     └─ Exception
         └─ RuntimeException
```

### Throwable

`Throwable`은 예외 계층의 최상위 타입이다.

`Exception`과 `Error`는 모두 `Throwable`의 자식이다.

### Error

`Error`는 메모리 부족, JVM 문제처럼 애플리케이션에서 복구하기 어려운 심각한 시스템 오류를 의미한다.

일반적인 애플리케이션 로직에서는 `Error`를 잡아서 처리하려고 하면 안 된다.

### Exception

`Exception`은 애플리케이션 로직에서 사용할 수 있는 실질적인 최상위 예외이다.

`Exception`과 그 하위 예외는 기본적으로 체크 예외이다.  
단, `RuntimeException`과 그 하위 예외는 언체크 예외이다.

### RuntimeException

`RuntimeException`은 컴파일러가 예외 처리를 강제하지 않는 언체크 예외이다.

`RuntimeException`과 그 자식 예외를 런타임 예외라고도 부른다.

## 5. 체크 예외와 언체크 예외

### 체크 예외

체크 예외는 컴파일러가 예외 처리를 강제하는 예외이다.

예외를 직접 처리하지 않으면 `throws`로 밖으로 던져야 한다.

```java
public void call() throws Exception {
    throw new Exception("체크 예외 발생");
}
```

처리하지도 않고 던지지도 않으면 컴파일 오류가 발생한다.

### 언체크 예외

언체크 예외는 컴파일러가 예외 처리를 강제하지 않는 예외이다.

`throws`를 생략해도 자동으로 밖으로 던져질 수 있다.

```java
public void call() {
    throw new RuntimeException("언체크 예외 발생");
}
```

정리하면:

```text
체크 예외 = 처리하거나 throws로 선언해야 한다.
언체크 예외 = 처리하지 않아도 컴파일 오류가 나지 않는다.
```

언체크 예외의 장점은 처리할 수 없는 예외를 매번 `throws`로 선언하지 않아도 된다는 점이다.

단점은 개발자가 실수로 예외 처리를 놓쳐도 컴파일러가 알려주지 않는다는 점이다.

## 6. 예외 기본 규칙

예외가 발생하면 두 가지 중 하나를 해야 한다.

```text
1. 잡아서 처리한다.
2. 처리할 수 없으면 밖으로 던진다.
```

예외를 잡거나 던질 때는 지정한 예외뿐 아니라 그 자식 예외도 함께 처리된다.

```java
catch (Exception e) {
    // Exception의 하위 예외도 함께 잡힌다.
}
```

주의할 점은 상위 예외를 먼저 잡으면 하위 예외를 따로 잡을 수 없다는 것이다.

```java
try {
    // 예외 발생 가능 코드
} catch (Exception e) {
    // 상위 예외
} catch (RuntimeException e) {
    // 오류: 이미 Exception에서 잡힌다.
}
```

따라서 구체적인 하위 예외를 먼저 잡고, 상위 예외는 나중에 잡아야 한다.

```java
try {
    // 예외 발생 가능 코드
} catch (RuntimeException e) {
    // 하위 예외
} catch (Exception e) {
    // 상위 예외
}
```

`Throwable`을 잡으면 `Error`까지 함께 잡을 수 있으므로, 일반 애플리케이션 로직에서는 보통 `Exception`부터 필요한 예외만 잡는다.

예외를 처리하지 못하고 계속 밖으로 던지면, 최종적으로 `main()` 밖까지 전달될 수 있다.  
이 경우 예외 로그가 출력되고 프로그램이 종료된다.

## 7. finally

`finally`는 예외 발생 여부와 관계없이 실행되는 마무리 블록이다.

```java
try {
    // 정상 흐름
} catch (Exception e) {
    // 예외 흐름
} finally {
    // 마무리 흐름
}
```

`try`가 시작되면, 정상 종료되든 예외가 발생하든 `finally`는 실행된다.

주로 다음과 같은 마무리 작업에 사용한다.

- 연결 종료
- 파일 닫기
- 네트워크 자원 해제
- 임시 상태 정리

다만 `System.exit()` 호출, JVM 강제 종료, 프로세스 종료처럼 프로그램 자체가 강제로 종료되는 상황에서는 `finally`가 실행되지 않을 수 있다.

외부 자원을 닫는 용도라면 Java 7 이후에는 `try-with-resources`를 더 많이 사용한다.

## 8. 사용자 정의 예외와 예외 계층화

예외도 객체이기 때문에 직접 예외 클래스를 만들 수 있다.

예외를 계층화하면 상황별로 더 세밀하게 예외를 처리할 수 있다.

```text
NetworkClientException
 ├─ ConnectException
 └─ SendException
```

예를 들어 네트워크 관련 공통 예외를 부모로 두고, 연결 실패와 전송 실패를 하위 예외로 나눌 수 있다.

```java
try {
    client.connect();
    client.send(data);
} catch (ConnectException e) {
    System.out.println("[연결 오류] 메시지: " + e.getMessage());
} catch (SendException e) {
    System.out.println("[전송 오류] 메시지: " + e.getMessage());
} finally {
    client.disconnect();
}
```

특정 예외는 따로 처리하고, 나머지는 상위 예외로 묶어서 처리할 수도 있다.

```java
try {
    client.connect();
    client.send(data);
} catch (ConnectException e) {
    System.out.println("[연결 오류] 메시지: " + e.getMessage());
} catch (NetworkClientException e) {
    System.out.println("[네트워크 오류] 메시지: " + e.getMessage());
} catch (Exception e) {
    System.out.println("[알 수 없는 오류] 메시지: " + e.getMessage());
} finally {
    client.disconnect();
}
```

## 9. 여러 예외를 한 번에 잡기

`|`를 사용하면 여러 예외를 한 번에 잡을 수 있다.

```java
try {
    client.connect();
    client.send(data);
} catch (ConnectException | SendException e) {
    System.out.println("[연결 또는 전송 오류] 메시지: " + e.getMessage());
} finally {
    client.disconnect();
}
```

단, 서로 부모-자식 관계인 예외를 멀티 catch로 함께 잡을 수는 없다.

```java
catch (NetworkClientException | ConnectException e) {
    // 오류: ConnectException이 NetworkClientException의 자식이면 함께 잡을 수 없다.
}
```

멀티 catch에서 잡은 예외 변수 `e`는 사실상 변경할 수 없는 값처럼 다뤄진다.  
따라서 `e = new Exception()`처럼 다시 대입할 수 없다.

## 10. try-with-resources

외부 자원을 사용하는 경우 사용 후 반드시 자원을 해제해야 한다.

예전에는 `finally`에서 직접 `close()`를 호출했다.

Java 7부터는 `try-with-resources`를 사용해 자원을 자동으로 닫을 수 있다.

이 기능을 사용하려면 자원이 `AutoCloseable` 인터페이스를 구현해야 한다.

```java
public interface AutoCloseable {
    void close() throws Exception;
}
```

사용 예시는 다음과 같다.

```java
try (Resource resource = new Resource()) {
    // resource 사용
}
```

`try` 블록이 끝나면 `resource.close()`가 자동으로 호출된다.

장점:

- 리소스 누수를 방지한다.
- `finally`에서 직접 `close()`를 호출하지 않아도 된다.
- 코드가 더 간결하고 읽기 쉬워진다.
- 리소스 변수의 스코프가 `try` 블록 안으로 제한된다.
- `try` 블록이 끝나는 즉시 자원을 해제한다.

여러 자원을 함께 사용할 수도 있다.

```java
try (
    Resource resource1 = new Resource();
    Resource resource2 = new Resource()
) {
    // resource1, resource2 사용
}
```

여러 자원을 사용하면 나중에 선언한 자원부터 먼저 닫힌다.

```text
resource2.close()
resource1.close()
```

## 11. 헷갈린 점 / 주의할 점

- 예외도 객체이며 예외 계층을 가진다.
- `Error`는 애플리케이션에서 복구하기 어려운 시스템 오류이므로 보통 잡지 않는다.
- `Exception`은 애플리케이션 로직에서 사용할 수 있는 실질적인 최상위 예외이다.
- `RuntimeException`과 그 하위 예외는 언체크 예외이다.
- 체크 예외는 처리하거나 `throws`로 선언해야 한다.
- 언체크 예외는 `throws`를 생략할 수 있다.
- 상위 예외를 `catch`하면 하위 예외도 함께 잡힌다.
- `catch`는 하위 예외부터 작성하고 상위 예외를 나중에 작성해야 한다.
- `Throwable`을 잡으면 `Error`까지 잡을 수 있으므로 일반 애플리케이션에서는 피하는 것이 좋다.
- `finally`는 보통 예외 발생 여부와 관계없이 실행되지만, 프로그램이 강제로 종료되면 실행되지 않을 수 있다.
- 외부 자원 해제에는 `try-with-resources`를 우선 고려한다.
- 멀티 catch에서는 부모-자식 관계인 예외를 함께 잡을 수 없다.
- `try-with-resources`에서 여러 자원을 사용하면 나중에 선언한 자원부터 먼저 닫힌다.

## 12. 오늘의 결론

- 예외 처리는 문제 상황을 잡아서 처리하거나 밖으로 던지는 방식이다.
- 자바 예외는 `Throwable`, `Error`, `Exception`, `RuntimeException`의 계층 구조를 가진다.
- 체크 예외와 언체크 예외의 핵심 차이는 예외 처리를 컴파일러가 강제하는지 여부이다.
- 예외 계층을 잘 설계하면 공통 예외와 구체적인 예외를 나누어 처리할 수 있다.
- `finally`는 마무리 작업에 사용할 수 있지만, 외부 자원 해제에는 `try-with-resources`가 더 적합한 경우가 많다.
- 외부 자원은 반드시 해제해야 하며, 가능하면 `try-with-resources`를 사용한다.