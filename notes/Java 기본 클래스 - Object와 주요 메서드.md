# java.lang 패키지와 Object 클래스

## 1. 한 줄 요약

`java.lang` 패키지는 자바 언어의 가장 기본이 되는 클래스들을 제공하며, `Object`는 모든 자바 클래스의 최상위 부모 클래스이다.

## 2. 왜 필요한가?

- 자바의 모든 객체는 공통으로 사용할 수 있는 기본 기능이 필요하다.
- `Object` 클래스는 `toString()`, `equals()`, `getClass()`, `hashCode()` 같은 공통 기능을 제공하고, 모든 객체를 하나의 타입으로 다룰 수 있게 해준다.

## 3. java.lang 패키지

`java.lang`은 자바가 기본으로 제공하는 가장 핵심적인 패키지이다.

`lang`은 `language`의 줄임말로, 자바 언어를 이루는 기본 클래스들이 들어 있다.

대표적인 클래스는 다음과 같다.

| 클래스 | 역할 |
|---|---|
| `Object` | 모든 자바 객체의 최상위 부모 클래스 |
| `String` | 문자열 |
| `Integer`, `Long`, `Double` | 기본형 값을 객체로 다루기 위한 래퍼 클래스 |
| `Class` | 클래스 메타 정보 |
| `System` | 시스템 관련 기본 기능 제공 |

`java.lang` 패키지는 자동으로 import 되므로 별도의 `import` 없이 바로 사용할 수 있다.

```java
String text = "hello";
System.out.println(text);
```

## 4. Object 클래스

자바에서 모든 클래스의 최상위 부모 클래스는 항상 `Object`이다.

클래스가 다른 클래스를 명시적으로 상속하지 않으면 컴파일러가 자동으로 `Object`를 상속하도록 처리한다.

```java
class Parent {
}
```

위 코드는 개념적으로 다음과 비슷하다.

```java
class Parent extends Object {
}
```

이처럼 개발자가 직접 코드에 적지 않아도 자동으로 처리되는 것을 묵시적이라고 한다.

반대로 개발자가 코드에 직접 적는 것은 명시적이라고 한다.

```java
class Child extends Parent {
}
```

`Child`는 `Parent`를 명시적으로 상속하지만, 상속 구조의 최상위에는 결국 `Object`가 있다.

```text
Object
 └─ Parent
     └─ Child
```

## 5. Object가 최상위 부모인 이유

### 공통 기능 제공

모든 객체는 `Object`가 제공하는 기본 메서드를 사용할 수 있다.

대표적인 메서드는 다음과 같다.

| 메서드 | 역할 |
|---|---|
| `toString()` | 객체의 문자열 표현 제공 |
| `equals()` | 객체의 같음 비교 |
| `hashCode()` | 객체의 해시 코드 제공 |
| `getClass()` | 객체의 클래스 정보 제공 |
| `clone()` | 객체 복사 |
| `wait()`, `notify()`, `notifyAll()` | 멀티스레드 관련 기능 |

### 다형성의 기본 제공

부모 타입은 자식 객체를 참조할 수 있다.

`Object`는 모든 클래스의 부모이므로 모든 객체를 참조할 수 있다.

```java
Dog dog = new Dog();
Car car = new Car();

Object obj1 = dog;
Object obj2 = car;
```

따라서 서로 다른 타입의 객체도 `Object` 타입으로 통합해서 다룰 수 있다.

```java
public static void action(Object obj) {
    System.out.println(obj);
}
```

```java
action(new Dog());
action(new Car());
```

## 6. Object 다형성의 장점과 한계

### 장점

`Object`는 모든 객체의 부모이므로 어떤 객체든 매개변수로 받을 수 있다.

```java
public static void action(Object obj) {
    System.out.println(obj.toString());
}
```

```java
action(new Dog());
action(new Car());
action("hello");
```

또한 여러 타입의 객체를 하나의 배열에 담을 수 있다.

```java
Object[] objects = new Object[3];

objects[0] = new Dog();
objects[1] = new Car();
objects[2] = "hello";
```

### 한계

`Object` 타입으로는 `Object`에 정의된 메서드만 직접 호출할 수 있다.

```java
public static void action(Object obj) {
    obj.sound(); // 컴파일 오류
}
```

`obj`의 실제 객체가 `Dog`라 하더라도, 변수 타입이 `Object`이면 컴파일러는 `Object`에 있는 메서드만 허용한다.

`Dog`의 기능을 사용하려면 다운캐스팅이 필요하다.

```java
public static void action(Object obj) {
    if (obj instanceof Dog dog) {
        dog.sound();
    }
}
```

정리하면:

```text
Object는 모든 객체를 담을 수 있다.
하지만 Object 타입으로는 Object의 기능만 직접 사용할 수 있다.
```

## 7. Object가 없다면?

`Object`가 없다면 모든 객체를 공통으로 다루는 기준 타입이 사라진다.

각 프로젝트나 개발자가 직접 `MyObject`, `BaseObject` 같은 공통 부모 클래스를 만들 수는 있다.

하지만 전 세계 개발자가 서로 다른 기준 클래스를 만들게 되면, 서로 호환되지 않는 수많은 공통 타입이 생기게 된다.

`Object`가 최상위 부모로 존재하기 때문에 자바의 모든 객체는 공통 기준 아래에서 통합적으로 다뤄질 수 있다.

## 8. toString()

`toString()`은 객체의 정보를 문자열 형태로 제공하는 메서드이다.

`Object`에 정의되어 있으므로 모든 클래스가 상속받아 사용할 수 있다.

기본 `Object.toString()`은 보통 다음 형태의 문자열을 반환한다.

```text
패키지명.클래스명@해시코드의 16진수 표현
```

예시:

```text
lang.object.toString.Parent@1ab3c
```

기본 `toString()`은 객체를 구분할 수 있는 문자열을 제공하지만, 객체의 실제 필드 상태를 자세히 보여주지는 않는다.

또한 여기서 출력되는 값은 실제 메모리 주소가 아니라 객체를 구분하기 위한 해시 코드 기반 문자열이다.

### println()과 toString()

`System.out.println(객체)`를 실행하면 출력 과정에서 객체의 문자열 표현이 사용된다.

보통 객체의 `toString()` 결과가 출력된다고 이해하면 된다.

```java
Dog dog = new Dog();

System.out.println(dog);
System.out.println(dog.toString());
```

위 두 코드는 비슷한 결과를 출력한다.

### toString() 오버라이딩

기본 `toString()`은 객체의 상태를 충분히 표현하지 못하는 경우가 많다.

그래서 보통 `toString()`을 오버라이딩해서 객체의 필드 값을 보기 좋게 출력한다.

```java
class Dog {

    private String name;
    private int age;

    @Override
    public String toString() {
        return "Dog{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
```

IDE의 생성 기능을 사용하면 `toString()`을 쉽게 만들 수 있다.

```text
Alt + Insert
```

## 9. 객체의 기본 참조값 확인

`toString()`이나 `hashCode()`를 오버라이딩하면 기본 `Object.toString()` 형태의 문자열을 볼 수 없다.

이때 객체의 기본 해시 코드 기반 값을 확인하려면 `System.identityHashCode()`를 사용할 수 있다.

```java
String refValue = Integer.toHexString(System.identityHashCode(dog1));
System.out.println("refValue = " + refValue);
```

`System.identityHashCode()`는 `hashCode()`를 오버라이딩했는지와 관계없이 객체의 기본 식별용 해시 코드를 반환한다.

다만 이것도 실제 메모리 주소를 직접 보여주는 것은 아니다.

## 10. equals(): 동일성과 동등성

자바에서 두 객체가 같다는 표현은 두 가지로 나누어 생각할 수 있다.

### 동일성

동일성은 두 참조 변수가 완전히 같은 객체를 가리키는지 비교하는 것이다.

`==` 연산자를 사용한다.

```java
User user1 = new User("id1");
User user2 = user1;

System.out.println(user1 == user2); // true
```

### 동등성

동등성은 두 객체가 논리적으로 같은 값을 가지는지 비교하는 것이다.

`equals()` 메서드를 사용한다.

```java
User user1 = new User("id1");
User user2 = new User("id1");

System.out.println(user1.equals(user2));
```

두 객체가 서로 다른 인스턴스라도, 같은 회원 ID를 가진다면 논리적으로 같은 회원으로 볼 수 있다.

```text
동일성 = 참조가 같은가?
동등성 = 논리적으로 같은 값인가?
```

### Object.equals()

`Object`가 기본으로 제공하는 `equals()`는 `==`와 같은 동일성 비교를 한다.

```java
public boolean equals(Object obj) {
    return (this == obj);
}
```

따라서 논리적인 동등성 비교가 필요하다면 `equals()`를 오버라이딩해야 한다.

```java
class User {

    private String id;

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof User user)) {
            return false;
        }

        return id.equals(user.id);
    }
}
```

`equals()`를 오버라이딩했다면 보통 `hashCode()`도 함께 오버라이딩해야 한다.

이 내용은 `HashSet`, `HashMap` 같은 컬렉션에서 중요하게 사용된다.

## 11. Object의 기타 메서드

### clone()

객체를 복사할 때 사용한다.

하지만 사용 조건이 복잡하고 잘못 사용하면 문제가 생길 수 있어 일반적으로 자주 사용하지 않는다.

### hashCode()

객체의 해시 코드를 반환한다.

`equals()`와 함께 사용되는 경우가 많고, 특히 해시 기반 컬렉션에서 중요하다.

### getClass()

객체의 클래스 정보를 반환한다.

```java
Class<?> clazz = dog.getClass();
```

### wait(), notify(), notifyAll()

멀티스레드 환경에서 객체 간 대기와 알림을 처리할 때 사용하는 메서드이다.

## 12. 헷갈린 점 / 주의할 점

- `java.lang` 패키지는 자동으로 import 된다.
- 모든 클래스의 최상위 부모는 `Object`이다.
- 명시적으로 다른 클래스를 상속하더라도 상속 계층의 최상위에는 `Object`가 있다.
- `Object`는 모든 객체를 참조할 수 있다.
- `Object` 타입으로는 `Object`에 정의된 메서드만 직접 호출할 수 있다.
- 실제 객체가 `Dog`여도 변수 타입이 `Object`이면 `dog.sound()`처럼 사용할 수 없다.
- 기본 `toString()`은 클래스명과 해시 코드 기반 문자열을 반환한다.
- 기본 `toString()` 결과는 실제 메모리 주소가 아니다.
- `System.out.println(객체)`는 출력 과정에서 객체의 문자열 표현을 사용한다.
- 동일성은 `==`로 비교하고, 동등성은 `equals()`로 비교한다.
- `Object.equals()`의 기본 구현은 `==`와 같다.
- 논리적 동등성을 비교하려면 `equals()`를 오버라이딩해야 한다.
- `equals()`를 오버라이딩하면 보통 `hashCode()`도 함께 오버라이딩해야 한다.

## 13. 오늘의 결론

- `java.lang`은 자바의 기본 클래스들이 들어 있는 핵심 패키지이다.
- `Object`는 모든 클래스의 최상위 부모 클래스이다.
- `Object` 덕분에 모든 객체는 공통 기능을 상속받고, 하나의 타입으로 다룰 수 있다.
- `toString()`은 객체의 문자열 표현을 제공하며, 보통 객체 상태를 보기 좋게 출력하도록 오버라이딩한다.
- `==`는 동일성 비교이고, `equals()`는 동등성 비교에 사용한다.
- 기본 `equals()`는 `==`와 같으므로, 논리적 비교가 필요하면 직접 오버라이딩해야 한다.