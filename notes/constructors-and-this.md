# 생성자와 this

## 1. 한 줄 요약

생성자는 객체가 생성될 때 호출되어 필드의 초기값을 설정하는 특별한 메서드이고, `this`는 현재 인스턴스 자기 자신을 가리킨다.

## 2. 왜 필요한가?

- 객체를 만든 뒤 필드 값을 하나씩 따로 넣으면 초기화가 빠질 수 있다.
- 생성자를 사용하면 객체를 생성하는 시점에 필요한 값을 반드시 넣도록 만들 수 있고, 객체가 처음부터 올바른 상태를 가지게 할 수 있다.

## 3. 핵심 개념

### 생성자

생성자는 객체가 생성될 때 실행되는 특별한 코드다.

```java
public class MemberConstruct {

    String name;
    int age;
    int grade;

    public MemberConstruct(String name, int age, int grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }
}
```

생성자의 특징은 다음과 같다.

- 생성자의 이름은 클래스 이름과 같아야 한다.
- 생성자는 반환 타입이 없다.
- 객체를 생성할 때 `new`와 함께 호출된다.
- 주로 필드 초기화에 사용한다.

```java
MemberConstruct member = new MemberConstruct("userA", 20, 90);
```

주의할 점은 생성자에 `void`를 붙이면 생성자가 아니라 일반 메서드가 된다는 것이다.

```java
public void MemberConstruct(String name) {
    // 생성자가 아니라 메서드
}
```

### 기본 생성자

매개변수가 없는 생성자를 기본 생성자라고 한다.

```java
public MemberConstruct() {
}
```

클래스에 생성자가 하나도 없으면 자바 컴파일러가 기본 생성자를 자동으로 만들어준다.

```java
public class MemberConstruct {
    String name;
    int age;
}
```

위 클래스는 생성자가 없으므로 컴파일러가 다음과 같은 기본 생성자를 자동으로 추가한다고 생각할 수 있다.

```java
public MemberConstruct() {
}
```

하지만 생성자를 하나라도 직접 만들면, 자바는 기본 생성자를 자동으로 만들지 않는다.

```java
public class MemberConstruct {

    String name;
    int age;

    public MemberConstruct(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
```

이 경우 아래 코드는 사용할 수 없다.

```java
MemberConstruct member = new MemberConstruct(); // 오류
```

### 생성자 호출

생성자는 객체를 만들 때 호출한다.

```text
new 생성자이름(인수 목록)
```

예시:

```java
MemberConstruct member1 = new MemberConstruct("userA", 20);
MemberConstruct member2 = new MemberConstruct("userB", 30, 100);
```

전달하는 인수에 맞는 생성자가 호출된다.

### 생성자 오버로딩

생성자도 메서드처럼 오버로딩할 수 있다.

즉, 이름은 같지만 매개변수의 개수나 타입이 다른 생성자를 여러 개 만들 수 있다.

```java
public class MemberConstruct {

    String name;
    int age;
    int grade;

    public MemberConstruct(String name, int age) {
        this.name = name;
        this.age = age;
        this.grade = 50;
    }

    public MemberConstruct(String name, int age, int grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }
}
```

이렇게 하면 성적을 입력하지 않은 경우 기본값 `50`을 사용할 수 있다.

## 4. this

### this의 의미

`this`는 현재 인스턴스 자기 자신을 가리킨다.

멤버 변수와 매개변수의 이름이 같을 때, 이름만 쓰면 더 가까운 범위에 있는 매개변수가 우선된다.

```java
public MemberConstruct(String name, int age) {
    name = name;
    age = age;
}
```

위 코드는 멤버 변수에 값이 들어가는 것이 아니라, 매개변수끼리 대입하는 코드가 된다.

멤버 변수에 접근하려면 `this.`를 붙인다.

```java
public MemberConstruct(String name, int age) {
    this.name = name;
    this.age = age;
}
```

정리하면 다음과 같다.

```text
name = 매개변수 name
this.name = 현재 객체의 멤버 변수 name
```

### this() 생성자 호출

`this()`는 같은 클래스 안의 다른 생성자를 호출할 때 사용한다.

생성자 내부의 중복 코드를 줄일 수 있다.

중복이 있는 코드:

```java
public MemberConstruct(String name, int age) {
    this.name = name;
    this.age = age;
    this.grade = 50;
}

public MemberConstruct(String name, int age, int grade) {
    System.out.println("생성자 호출 name = " + name + ", age = " + age + ", grade = " + grade);
    this.name = name;
    this.age = age;
    this.grade = grade;
}
```

`this()`를 사용해 중복을 줄인 코드:

```java
public MemberConstruct(String name, int age) {
    this(name, age, 50);
}

public MemberConstruct(String name, int age, int grade) {
    System.out.println("생성자 호출 name = " + name + ", age = " + age + ", grade = " + grade);
    this.name = name;
    this.age = age;
    this.grade = grade;
}
```

위 코드에서

```
this(name, age, 50);
```

는 같은 클래스의 아래 생성자를 호출한다.

```java
public MemberConstruct(String name, int age, int grade) {}
```

### this() 사용 규칙

`this()`에는 중요한 규칙이 있다.

- 생성자 안에서만 사용할 수 있다.
- 생성자 코드의 첫 줄에만 사용할 수 있다.

```java
public MemberConstruct(String name, int age) {
    this(name, age, 50); // 가능
}
```

아래처럼 첫 줄이 아니면 오류가 발생한다.

```java
public MemberConstruct(String name, int age) {
    System.out.println("생성자 호출");
    this(name, age, 50); // 오류
}
```

## 5. 헷갈린 점 / 주의할 점

- 생성자는 클래스 이름과 같아야 한다.
- 생성자는 반환 타입을 적지 않는다.
- 생성자에 `void`를 붙이면 생성자가 아니라 일반 메서드가 된다.
- 생성자는 객체를 만들 때 `new`와 함께 호출된다.
- 클래스에 생성자가 하나도 없을 때만 기본 생성자가 자동으로 만들어진다.
- 생성자를 하나라도 직접 만들면 기본 생성자는 자동으로 만들어지지 않는다.
- `this.name`은 현재 객체의 멤버 변수 `name`을 의미한다.
- `this()`는 같은 클래스의 다른 생성자를 호출한다.
- `this()`는 생성자 안에서만 사용할 수 있고, 반드시 첫 줄에 있어야 한다.

## 6. 오늘의 결론

- 생성자는 객체 생성 시점에 필드를 초기화하기 위해 사용한다.
- 생성자를 사용하면 객체가 처음부터 필요한 값을 가진 상태로 만들어질 수 있다.
- `this`는 현재 객체 자기 자신을 가리킨다.
- `this()`는 생성자 중복을 줄이기 위해 같은 클래스의 다른 생성자를 호출할 때 사용한다.