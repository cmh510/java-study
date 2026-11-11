# 상속과 메서드 오버라이딩

## 1. 한 줄 요약

상속은 부모 클래스의 필드와 기능을 자식 클래스가 물려받아 재사용하고 확장하는 문법이다.

## 2. 왜 필요한가?

- 여러 클래스에 공통되는 필드나 메서드가 있을 때, 각각의 클래스에 같은 코드를 반복해서 작성하면 중복이 많아진다.
- 상속을 사용하면 공통 기능은 부모 클래스에 두고, 자식 클래스는 필요한 기능을 추가하거나 부모 기능을 재정의할 수 있다.

## 3. 상속 기본 개념

자바에서 상속은 `extends` 키워드를 사용한다.

```java
public class Parent {
    public void parentMethod() {
        System.out.println("부모 메서드");
    }
}
```

```java
public class Child extends Parent {
    public void childMethod() {
        System.out.println("자식 메서드");
    }
}
```

`Child`는 `Parent`를 상속받았으므로 부모의 메서드를 사용할 수 있다.

```java
Child child = new Child();

child.parentMethod();
child.childMethod();
```

## 4. 단일 상속

자바는 클래스의 다중 상속을 지원하지 않는다.

즉, 하나의 자식 클래스는 부모 클래스를 하나만 직접 상속할 수 있다.

```java
class Child extends Parent {
}
```

아래 코드는 불가능하다.

```java
class Child extends ParentA, ParentB {
    // 컴파일 오류
}
```

하지만 부모가 또 다른 부모를 상속받는 구조는 가능하다.

```java
class GrandParent {
}

class Parent extends GrandParent {
}

class Child extends Parent {
}
```

이 경우 `Child`는 `Parent`를 직접 상속받고, `Parent`를 통해 `GrandParent`의 기능도 사용할 수 있다.

## 5. 상속과 메모리 구조

자식 객체를 하나 생성하면, 객체 안에는 자식 클래스 부분뿐 아니라 부모 클래스 부분도 함께 만들어진다.

```java
Child child = new Child();
```

개념적으로는 다음과 같이 이해할 수 있다.

```text
Child 객체
 ├─ Parent 부분
 └─ Child 부분
```

상속 관계의 객체에서 메서드를 호출하면, 먼저 호출자의 타입을 기준으로 메서드를 찾는다.

```java
child.childMethod();
child.parentMethod();
```

메서드를 찾는 흐름은 다음과 같다.

```text
1. 현재 타입에서 메서드를 찾는다.
2. 없으면 부모 타입으로 올라가서 찾는다.
3. 그래도 없으면 컴파일 오류가 발생한다.
```

즉, 자식 클래스는 부모 클래스의 기능을 사용할 수 있지만, 부모 클래스는 자식 클래스에만 있는 기능을 알지 못한다.

## 6. 메서드 오버라이딩

메서드 오버라이딩은 부모 클래스의 메서드를 자식 클래스에서 다시 정의하는 것이다.

```java
class Parent {

    public void sound() {
        System.out.println("부모 소리");
    }
}
```

```java
class Child extends Parent {

    @Override
    public void sound() {
        System.out.println("자식 소리");
    }
}
```

```java
Child child = new Child();
child.sound(); // 자식 소리
```

자식 클래스에서 오버라이딩한 메서드가 있으면, 부모 메서드 대신 자식 메서드가 호출된다.

### 오버라이딩 조건

오버라이딩하려면 다음 조건을 지켜야 한다.

- 메서드 이름이 같아야 한다.
- 매개변수의 타입, 순서, 개수가 같아야 한다.
- 반환 타입이 같거나, 부모 반환 타입의 하위 타입이어야 한다.
- 접근 제어자는 부모 메서드보다 더 좁게 제한할 수 없다.
- `static`, `final`, `private` 메서드는 오버라이딩할 수 없다.

접근 제어자 예시:

```text
부모 메서드가 protected인 경우:
- 자식에서 protected 가능
- 자식에서 public 가능
- 자식에서 default/private 불가능
```

### @Override

`@Override`를 붙이면 컴파일러가 오버라이딩 규칙을 검사해준다.

```java
@Override
public void sound() {
    System.out.println("자식 소리");
}
```

메서드 이름이나 매개변수를 잘못 작성하면 컴파일 오류가 발생하므로 실수를 줄일 수 있다.

오버라이딩할 때는 `@Override`를 붙이는 것이 좋다.

## 7. super

`super`는 부모 클래스의 필드나 메서드에 접근할 때 사용한다.

자식 클래스에서 부모 메서드를 오버라이딩했더라도, `super.메서드명()`을 사용하면 부모 메서드를 직접 호출할 수 있다.

```java
class Parent {

    public void sound() {
        System.out.println("부모 소리");
    }
}
```

```java
class Child extends Parent {

    @Override
    public void sound() {
        super.sound();
        System.out.println("자식 소리");
    }
}
```

```java
Child child = new Child();
child.sound();
```

실행 결과:

```text
부모 소리
자식 소리
```

`super`는 부모의 기능을 완전히 대체하지 않고, 부모 기능을 사용한 뒤 자식 기능을 추가하고 싶을 때 유용하다.

## 8. super와 생성자

상속 관계에서는 자식 클래스의 생성자에서 부모 클래스의 생성자를 반드시 호출해야 한다.

부모 생성자는 `super(...)`로 호출한다.

```java
class Parent {

    public Parent(String name) {
        System.out.println("Parent 생성자: " + name);
    }
}
```

```java
class Child extends Parent {

    public Child(String name) {
        super(name);
        System.out.println("Child 생성자: " + name);
    }
}
```

`super(...)`는 생성자의 첫 줄에서만 호출할 수 있다.

```java
public Child(String name) {
    super(name); // 첫 줄이어야 함
    System.out.println("Child 생성자");
}
```

부모 생성자를 명시하지 않으면 컴파일러가 기본적으로 `super()`를 자동으로 넣는다.

```java
class Child extends Parent {

    public Child() {
        // super(); 자동 추가
    }
}
```

하지만 부모 클래스에 기본 생성자, 즉 매개변수가 없는 생성자가 없으면 오류가 발생한다.

```java
class Parent {

    public Parent(String name) {
    }
}
```

```java
class Child extends Parent {

    public Child() {
        // super(); 자동 추가 시도
        // 하지만 Parent에 기본 생성자가 없으므로 컴파일 오류
    }
}
```

이 경우 자식 생성자에서 부모 생성자를 직접 호출해야 한다.

```java
class Child extends Parent {

    public Child() {
        super("parent");
    }
}
```

## 9. 헷갈린 점 / 주의할 점

- 자바는 클래스의 다중 상속을 지원하지 않는다.
- 하나의 클래스는 부모 클래스를 하나만 직접 상속할 수 있다.
- 부모가 또 다른 부모를 상속받는 구조는 가능하다.
- 자식 객체를 생성하면 부모 부분과 자식 부분이 함께 만들어진다.
- 메서드 호출 시 현재 타입에서 먼저 찾고, 없으면 부모 타입으로 올라가서 찾는다.
- 부모 클래스는 자식 클래스에만 있는 기능을 알지 못한다.
- 오버라이딩은 부모 메서드를 자식 클래스에서 재정의하는 것이다.
- 오버라이딩할 때 접근 제어자는 부모보다 더 좁게 제한할 수 없다.
- `static`, `final`, `private` 메서드는 오버라이딩할 수 없다.
- 오버라이딩할 때는 `@Override`를 붙이는 것이 좋다.
- `super`는 부모의 필드나 메서드에 접근할 때 사용한다.
- 자식 생성자는 반드시 부모 생성자를 호출해야 한다.
- `super(...)`는 생성자의 첫 줄에서만 호출할 수 있다.
- 부모에 기본 생성자가 없으면 자식 생성자에서 `super(...)`를 직접 호출해야 한다.

## 10. 오늘의 결론

- 상속은 공통 기능을 부모 클래스에 두고 자식 클래스가 이를 재사용하거나 확장하는 문법이다.
- 자바 클래스 상속은 단일 상속만 가능하다.
- 자식 객체 안에는 부모 클래스 부분도 함께 만들어진다.
- 오버라이딩을 사용하면 부모 메서드의 동작을 자식 클래스에 맞게 재정의할 수 있다.
- `super`는 부모의 기능이나 생성자에 접근할 때 사용한다.
- 상속 관계에서는 자식 생성자에서 부모 생성자를 반드시 호출해야 한다.