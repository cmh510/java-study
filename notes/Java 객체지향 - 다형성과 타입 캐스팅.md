# 다형성과 캐스팅

## 1. 한 줄 요약

다형성은 하나의 객체를 여러 부모 타입으로 참조할 수 있는 성질이며, 오버라이딩된 메서드는 실제 객체 타입을 기준으로 실행된다.

## 2. 왜 필요한가?

- 다형성을 사용하면 구체적인 자식 클래스에 직접 의존하지 않고, 부모 타입이나 인터페이스 타입으로 여러 객체를 통합해서 다룰 수 있다.
- 이를 통해 코드의 유연성이 높아지고, 새로운 자식 클래스가 추가되어도 기존 코드를 덜 수정할 수 있다.

## 3. 다형적 참조

부모 타입의 변수는 자기 자신뿐 아니라 자식 타입의 객체도 참조할 수 있다.

```java
Parent poly1 = new Parent();
Parent poly2 = new Child();
Parent poly3 = new Grandson();
```

상속 구조가 다음과 같다고 가정한다.

```text
Parent
 └─ Child
     └─ Grandson
```

`Parent` 타입 변수는 `Parent`, `Child`, `Grandson` 객체를 모두 참조할 수 있다.

```text
부모 타입 변수는 자식 객체를 담을 수 있다.
```

이것이 다형적 참조이다.

## 4. 참조 변수 타입과 호출 가능한 메서드

중요한 점은 메서드 호출 가능 여부는 참조 변수의 타입을 기준으로 판단된다는 것이다.

```java
Parent poly = new Child();
```

위 코드에서 실제 객체는 `Child`지만, 변수 타입은 `Parent`이다.

따라서 컴파일러는 `Parent`에 정의된 멤버만 호출할 수 있다고 판단한다.

```java
poly.parentMethod(); // 가능
poly.childMethod();  // 컴파일 오류
```

`childMethod()`가 실제 객체인 `Child`에 있더라도, 참조 변수 타입이 `Parent`라면 직접 호출할 수 없다.

이유는 상속 관계에서 메서드 탐색은 현재 타입에서 부모 방향으로 올라갈 수 있지만, 자식 방향으로 내려가서 찾지는 않기 때문이다.

정리하면:

```text
호출 가능한 메서드 = 참조 변수 타입 기준
실행되는 오버라이딩 메서드 = 실제 객체 타입 기준
```

## 5. 업캐스팅

업캐스팅은 자식 타입을 부모 타입으로 변환하는 것이다.

```java
Child child = new Child();
Parent parent = child;
```

또는 다음처럼 바로 대입할 수 있다.

```java
Parent parent = new Child();
```

업캐스팅은 안전하기 때문에 자동으로 처리된다.

```java
Parent parent = new Child(); // 자동 업캐스팅
```

명시적으로 캐스팅할 수도 있지만 보통 생략하는 것이 좋다.

```java
Parent parent = (Parent) new Child(); // 가능하지만 보통 생략
```

## 6. 다운캐스팅

다운캐스팅은 부모 타입으로 참조하던 객체를 자식 타입으로 변환하는 것이다.

```java
Parent parent = new Child();

Child child = (Child) parent;
child.childMethod();
```

다운캐스팅은 명시적 캐스팅이 필요하다.

```java
Child child = (Child) parent;
```

다운캐스팅을 하면 자식 타입에만 있는 메서드를 호출할 수 있다.

하지만 실제 객체가 해당 자식 타입이 아니면 런타임 오류가 발생한다.

```java
Parent parent = new Parent();

Child child = (Child) parent; // 런타임 오류
```

이런 오류를 `ClassCastException`이라고 한다.

정리하면:

```text
업캐스팅 = 자식 -> 부모, 안전, 자동
다운캐스팅 = 부모 -> 자식, 위험 가능, 명시 필요
```

## 7. instanceof

`instanceof`는 참조 변수가 특정 타입의 인스턴스인지 확인하는 연산자이다.

다운캐스팅 전에 안전성을 확인할 때 자주 사용한다.

```java
Parent parent = new Child();

if (parent instanceof Child) {
    Child child = (Child) parent;
    child.childMethod();
}
```

Java 16 이후에는 패턴 매칭을 사용해 더 간단히 작성할 수 있다.

```java
if (parent instanceof Child child) {
    child.childMethod();
}
```

이렇게 하면 타입 확인과 다운캐스팅을 한 번에 처리할 수 있다.

## 8. 자식 타입 변수는 부모 객체를 바로 참조할 수 없다

부모 타입 변수는 자식 객체를 참조할 수 있다.

```java
Parent parent = new Child();
```

하지만 자식 타입 변수는 부모 객체를 바로 참조할 수 없다.

```java
Child child = new Parent(); // 컴파일 오류
```

왜냐하면 `Parent` 객체에는 `Child`에만 있는 필드나 메서드가 없을 수 있기 때문이다.

자식 타입 변수는 더 많은 기능을 기대하는데, 부모 객체는 그 기능을 보장하지 못한다.

## 9. 오버라이딩 메서드와 다형성

오버라이딩된 메서드는 실제 객체 타입의 메서드가 우선 실행된다.

```java
class Parent {
    public void method() {
        System.out.println("Parent.method");
    }
}
```

```java
class Child extends Parent {
    @Override
    public void method() {
        System.out.println("Child.method");
    }
}
```

```java
Parent poly = new Child();

poly.method(); // Child.method
```

참조 변수 타입은 `Parent`이지만, 실제 객체는 `Child`이므로 `Child`의 오버라이딩 메서드가 실행된다.

만약 손자 클래스도 같은 메서드를 오버라이딩했다면 가장 하위 타입의 메서드가 실행된다.

```java
Parent poly = new Grandson();

poly.method(); // Grandson.method
```

정리하면:

```text
오버라이딩된 메서드는 항상 실제 객체 기준으로 실행된다.
더 하위 자식의 오버라이딩 메서드가 우선권을 가진다.
```

## 10. 헷갈린 점 / 주의할 점

- 다형성은 하나의 객체를 여러 부모 타입으로 참조할 수 있는 성질이다.
- 부모 타입 변수는 자식 객체를 참조할 수 있다.
- 자식 타입 변수는 부모 객체를 바로 참조할 수 없다.
- 참조 변수 타입을 기준으로 호출 가능한 메서드가 결정된다.
- 실제 객체가 자식 타입이어도 부모 타입 변수로는 자식 전용 메서드를 직접 호출할 수 없다.
- 자식 전용 메서드를 사용하려면 다운캐스팅이 필요하다.
- 업캐스팅은 자동으로 가능하고 안전하다.
- 다운캐스팅은 명시적으로 해야 하며, 잘못하면 `ClassCastException`이 발생한다.
- 다운캐스팅 전에는 `instanceof`로 확인하는 것이 안전하다.
- 오버라이딩된 메서드는 참조 변수 타입이 아니라 실제 객체 타입을 기준으로 실행된다.

## 11. 오늘의 결론

- 다형적 참조를 사용하면 부모 타입으로 여러 자식 객체를 다룰 수 있다.
- 부모 타입 변수는 자식 객체를 담을 수 있지만, 부모 타입에 정의된 메서드만 직접 호출할 수 있다.
- 자식 클래스에만 있는 기능을 호출하려면 다운캐스팅이 필요하다.
- 다운캐스팅은 위험할 수 있으므로 `instanceof`로 확인하는 것이 좋다.
- 오버라이딩된 메서드는 실제 객체 타입 기준으로 실행되므로 다형성의 핵심이 된다.