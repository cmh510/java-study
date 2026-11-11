# 제네릭

## 1. 한 줄 요약

제네릭은 클래스나 메서드에서 사용할 타입을 미리 고정하지 않고, 사용하는 시점에 타입을 정할 수 있게 해주는 기능이다.

## 2. 왜 필요한가?

- 여러 타입을 처리하는 코드를 만들 때 타입마다 클래스를 따로 만들면 중복이 많아진다.
- 제네릭을 사용하면 하나의 코드로 여러 타입을 처리할 수 있고, 컴파일 시점에 타입을 검사해 타입 안정성을 높일 수 있다.
- 제네릭의 핵심 목적은 다음 두 가지이다.
    - 타입 안정성 제공
    - 캐스팅 제거

## 3. 제네릭 클래스

`<>`를 사용한 클래스를 제네릭 클래스라고 한다.

```java
public class GenericBox<T> {

    private T value;

    public void set(T value) {
        this.value = value;
    }

    public T get() {
        return value;
    }
}
```

여기서 `T`는 타입 매개변수이다.

`T`는 클래스를 정의할 때는 아직 정해지지 않은 타입이고, 객체를 생성하는 시점에 실제 타입으로 바뀐다.

```java
GenericBox<String> stringBox = new GenericBox<>();
stringBox.set("hello");

String value = stringBox.get();
```

```java
GenericBox<Integer> integerBox = new GenericBox<>();
integerBox.set(10);

Integer value = integerBox.get();
```

`GenericBox<T>` 하나로 `String`, `Integer` 같은 여러 타입을 안전하게 다룰 수 있다.

## 4. 제네릭 용어

### 제네릭

`Generic`은 일반적인, 범용적인이라는 뜻이다.

특정 타입에 고정되지 않고 여러 타입에 범용적으로 사용할 수 있다는 의미이다.

### 제네릭 타입

클래스나 인터페이스를 정의할 때 타입 매개변수를 사용하는 것을 제네릭 타입이라고 한다.

```java
class GenericBox<T> {
    private T value;
}
```

여기서 `GenericBox<T>`를 제네릭 타입이라고 한다.

### 타입 매개변수

제네릭 타입이나 제네릭 메서드에서 사용되는 타입 변수이다.

```java
GenericBox<T>
```

여기서 `T`가 타입 매개변수이다.

### 타입 인자

제네릭 타입을 실제로 사용할 때 전달하는 구체적인 타입이다.

```java
GenericBox<Integer> box = new GenericBox<>();
```

여기서 `Integer`가 타입 인자이다.

정리하면:

```text
GenericBox<T> = 제네릭 타입
T = 타입 매개변수
GenericBox<Integer> = Integer 타입 인자를 전달한 사용 예
Integer = 타입 인자
```

## 5. 제네릭 명명 관례

타입 매개변수 이름은 소문자로 작성해도 문법적으로는 문제가 없다.

하지만 관례상 대문자 한 글자를 사용하고, 의미에 맞는 글자를 사용한다.

| 이름 | 의미 |
|---|---|
| `T` | Type |
| `E` | Element |
| `K` | Key |
| `V` | Value |
| `N` | Number |
| `S`, `U`, `V` | 두 번째, 세 번째, 네 번째 타입 |

여러 타입 매개변수를 한 번에 선언할 수도 있다.

```java
class Data<K, V> {
}
```

## 6. 타입 매개변수 제한

타입 매개변수에 `extends`를 사용하면 받을 수 있는 타입을 제한할 수 있다.

```java
class AnimalHospital<T extends Animal> {
}
```

위 코드는 `T`에 `Animal` 또는 `Animal`의 자식 타입만 들어올 수 있다는 뜻이다.

```java
AnimalHospital<Dog> dogHospital = new AnimalHospital<>();
AnimalHospital<Cat> catHospital = new AnimalHospital<>();
```

제한을 걸면 제한한 타입의 기능을 사용할 수 있다.

```java
class AnimalHospital<T extends Animal> {

    public void checkup(T animal) {
        animal.sound();
    }
}
```

`T`가 최소한 `Animal` 타입이라는 것이 보장되므로 `Animal`의 메서드를 사용할 수 있다.

### 인터페이스로 타입 매개변수 제한하기

타입 매개변수 제한에서 `extends`는 클래스뿐 아니라 인터페이스에도 사용한다.

```java
class Box<T extends Comparable<T>> {
}
```

위 코드는 `T`가 `Comparable<T>`를 구현한 타입이어야 한다는 뜻이다.

`Comparable<T>`는 자기 자신과 같은 타입의 다른 객체와 비교할 수 있다는 규칙이다.

예를 들어 `String`과 `Integer`는 각각 다음과 비슷한 구조를 가진다.

```java
class String implements Comparable<String> {
}
```

```java
class Integer implements Comparable<Integer> {
}
```

따라서 다음 코드는 가능하다.

```java
Box<String> stringBox = new Box<>();
Box<Integer> integerBox = new Box<>();
```

반면 `Comparable`을 구현하지 않은 타입은 사용할 수 없다.

```java
class Member {
}

Box<Member> memberBox = new Box<>(); // 컴파일 오류
```

`Member`를 사용하고 싶다면 `Comparable<Member>`를 구현해야 한다.

```java
class Member implements Comparable<Member> {

    private int age;

    @Override
    public int compareTo(Member other) {
        return Integer.compare(this.age, other.age);
    }
}
```

그러면 다음 코드가 가능해진다.

```java
Box<Member> memberBox = new Box<>();
```

`<T>`를 사용하는 이유는 단순히 `Comparable` 타입만 받기 위해서가 아니라,
`String`, `Integer`, `Member`처럼 실제 타입 정보를 유지하기 위해서이다.

```java
class Box<T extends Comparable<T>> {

    private T value;

    public void set(T value) {
        this.value = value;
    }

    public T get() {
        return value;
    }
}
```

이렇게 하면 `Box<String>`은 `String`만 담고 꺼낼 수 있다.

```java
Box<String> stringBox = new Box<>();

stringBox.set("hello");

String value = stringBox.get(); // 형변환 필요 없음
```

정리하면 다음과 같다.

```text
<T>를 쓰는 이유:
타입을 하나로 고정하고 유지하기 위해서

<T extends Comparable<T>>를 쓰는 이유:
T가 자기 자신과 비교 가능한 타입임을 보장하기 위해서

제네릭 제한 문법:
클래스 제한도 extends
인터페이스 제한도 extends

Comparable<T>인 이유:
Comparable 자체가 제네릭 인터페이스이기 때문
```

한 줄로 정리하면:

```text
<T extends Comparable<T>>는 아무 Comparable이나 받겠다는 뜻이 아니라,
자기 자신과 비교 가능한 타입 T만 받겠다는 뜻이다.
```

## 7. 제네릭 메서드

제네릭 메서드는 클래스 전체가 아니라 특정 메서드 단위로 제네릭을 적용하는 방식이다.

제네릭 메서드는 반환 타입 왼쪽에 타입 매개변수를 선언한다.

```java
public static <T> T genericMethod(T value) {
    return value;
}
```

메서드를 호출하는 시점에 타입이 결정된다.

```java
String str = genericMethod("hello");
Integer num = genericMethod(10);
```

명시적으로 타입 인자를 전달할 수도 있다.

```java
String str = GenericMethod.<String>genericMethod("hello");
Integer num = GenericMethod.<Integer>genericMethod(10);
```

보통은 컴파일러가 타입을 추론하므로 명시적으로 적지 않아도 된다.

### 제네릭 타입과 제네릭 메서드 차이

```text
제네릭 타입:
- 정의: GenericClass<T>
- 타입 결정 시점: 객체 생성 시점
- 예: new GenericClass<String>()

제네릭 메서드:
- 정의: <T> T genericMethod(T value)
- 타입 결정 시점: 메서드 호출 시점
- 예: genericMethod("hello")
```

## 8. 인스턴스 메서드와 static 메서드

제네릭 메서드는 인스턴스 메서드와 `static` 메서드 모두에 사용할 수 있다.

```java
class Box<T> {

    public <Z> Z instanceMethod(Z value) {
        return value;
    }

    public static <V> V staticMethod(V value) {
        return value;
    }
}
```

주의할 점은 제네릭 타입의 타입 매개변수 `T`는 `static` 메서드에서 사용할 수 없다는 것이다.

```java
class Box<T> {

    public T instanceMethod(T value) {
        return value;
    }

    public static T staticMethod(T value) {
        return value; // 컴파일 오류
    }
}
```

이유는 `T`가 객체를 생성할 때 결정되기 때문이다.

반면 `static` 메서드는 객체 생성과 관계없이 클래스 단위로 동작한다.

따라서 `static` 메서드에서 제네릭을 사용하려면 메서드 자체에 타입 매개변수를 선언해야 한다.

```java
class Box<T> {

    public static <V> V staticMethod(V value) {
        return value;
    }
}
```

## 9. 제네릭 메서드 타입 제한

제네릭 메서드도 타입 매개변수를 제한할 수 있다.

```java
public static <T extends Number> T numberMethod(T value) {
    return value;
}
```

위 코드는 `Number`와 그 자식 타입만 받을 수 있다.

```java
numberMethod(10);      // Integer
numberMethod(10.5);    // Double
numberMethod("Hello"); // 컴파일 오류
```

`Integer`, `Double`, `Long` 같은 숫자 타입은 `Number`의 자식이다.

## 10. 와일드카드

와일드카드 `?`는 이미 만들어진 제네릭 타입을 사용할 때, 타입을 정확히 지정하지 않고 유연하게 받기 위해 사용한다.

```java
static void printWildcard(Box<?> box) {
}
```

제네릭 메서드와 비슷하게 보일 수 있다.

```java
static <T> void printGeneric(Box<T> box) {
}

static void printWildcard(Box<?> box) {
}
```

단순히 값을 읽거나 출력하는 정도라면 와일드카드가 더 간단하다.

타입 매개변수를 메서드 내부에서 다시 사용해야 하거나, 반환 타입과 연결해야 한다면 제네릭 메서드가 더 적합하다.

```java
static <T> T getValue(Box<T> box) {
    return box.get();
}
```

정리하면:

```text
와일드카드 = 이미 만들어진 제네릭 타입을 유연하게 받을 때 사용
제네릭 메서드 = 메서드 안에서 타입을 직접 선언하고 재사용할 때 사용
```

## 11. 상한 와일드카드

상한 와일드카드는 `? extends 타입` 형태로 사용한다.

```java
static void printAnimal(Box<? extends Animal> box) {
}
```

위 코드는 `Animal` 또는 `Animal`의 자식 타입을 담은 `Box`를 받을 수 있다.

```java
Box<Animal> animalBox = new Box<>();
Box<Dog> dogBox = new Box<>();
Box<Cat> catBox = new Box<>();

printAnimal(animalBox);
printAnimal(dogBox);
printAnimal(catBox);
```

상한 와일드카드는 주로 값을 읽는 용도에 적합하다.

```java
static void printAnimal(Box<? extends Animal> box) {
    Animal animal = box.get();
    animal.sound();
}
```

다만 정확한 타입이 `Dog`인지 `Cat`인지 알 수 없기 때문에, 값을 넣는 작업에는 제한이 생긴다.

## 12. 하한 와일드카드

하한 와일드카드는 `? super 타입` 형태로 사용한다.

```java
static void writeBox(Box<? super Animal> box) {
}
```

위 코드는 `Animal` 또는 `Animal`의 부모 타입을 담은 `Box`를 받을 수 있다.

```java
Box<Object> objectBox = new Box<>();
Box<Animal> animalBox = new Box<>();
Box<Dog> dogBox = new Box<>();

writeBox(objectBox);
writeBox(animalBox);
writeBox(dogBox); // 컴파일 오류
```

하한이 `Animal`이라는 것은 `Animal` 또는 그 부모 타입까지만 허용한다는 뜻이다.

하한 와일드카드는 주로 값을 넣는 용도에 적합하다.

```java
static void writeBox(Box<? super Animal> box, Animal animal) {
    box.set(animal);
}
```

정리하면 다음과 같이 외우면 쉽다.

```text
? extends Animal = Animal 또는 Animal의 자식
? super Animal = Animal 또는 Animal의 부모
```

## 13. 타입 이레이저

자바의 제네릭은 컴파일 단계에서 타입을 검사하고, 컴파일 이후에는 제네릭 타입 정보가 제거된다.

이를 타입 이레이저라고 한다.

```java
GenericBox<String> stringBox = new GenericBox<>();
GenericBox<Integer> integerBox = new GenericBox<>();
```

컴파일 이후 런타임에서는 `String`, `Integer` 같은 제네릭 타입 정보가 대부분 사라진다.

타입 제한이 없는 경우 타입 매개변수는 `Object`처럼 처리된다.

```java
class Box<T> {
    private T value;
}
```

컴파일 이후에는 개념적으로 다음과 비슷하게 동작한다.

```java
class Box {
    private Object value;
}
```

타입 제한이 있는 경우에는 제한한 타입으로 처리된다.

```java
class AnimalHospital<T extends Animal> {
    private T animal;
}
```

개념적으로는 다음과 비슷하다.

```java
class AnimalHospital {
    private Animal animal;
}
```

## 14. 타입 이레이저의 한계

런타임에는 제네릭 타입 정보가 제거되기 때문에, 타입 매개변수 `T`를 직접 검사하거나 생성할 수 없다.

```java
public class EraserBox<T> {

    public boolean instanceCheck(Object param) {
        return param instanceof T; // 오류
    }

    public T create() {
        return new T(); // 오류
    }
}
```

`T`는 런타임에 정확한 타입 정보를 가지고 있지 않으므로 `instanceof T`나 `new T()`를 사용할 수 없다.

정리하면:

```text
제네릭은 컴파일 시점에 타입 안정성을 제공한다.
하지만 런타임에는 타입 정보가 제거되므로 T로 직접 검사하거나 생성할 수 없다.
```

## 15. 헷갈린 점 / 주의할 점

- 제네릭의 핵심 목적은 타입 안정성과 캐스팅 제거이다.
- `T`는 타입 매개변수이고, `Integer` 같은 실제 타입은 타입 인자이다.
- 제네릭 타입은 객체 생성 시점에 타입이 결정된다.
- 제네릭 메서드는 메서드 호출 시점에 타입이 결정된다.
- 제네릭 메서드의 타입 매개변수는 반환 타입 왼쪽에 선언한다.
- 제네릭 타입의 `T`는 `static` 메서드에서 사용할 수 없다.
- `static` 메서드에서 제네릭을 쓰려면 `static <T>`처럼 제네릭 메서드로 선언해야 한다.
- 타입 매개변수 제한에는 클래스와 인터페이스 모두 `extends`를 사용한다.
- `<T extends Comparable<T>>`는 `T`가 자기 자신과 비교 가능한 타입임을 보장한다.
- 와일드카드는 제네릭 타입이나 제네릭 메서드를 새로 선언하는 것이 아니라, 이미 만들어진 제네릭 타입을 활용할 때 사용한다.
- `? extends 타입`은 해당 타입과 자식 타입을 허용한다.
- `? super 타입`은 해당 타입과 부모 타입을 허용한다.
- 제네릭 타입 인자로는 `int` 같은 기본형을 직접 사용할 수 없고, `Integer` 같은 래퍼 클래스를 사용해야 한다.
- 타입 이레이저 때문에 `instanceof T`와 `new T()`는 사용할 수 없다.

## 16. 오늘의 결론

- 제네릭은 타입을 사용하는 시점에 정해 범용성과 타입 안정성을 함께 제공한다.
- 제네릭을 사용하면 불필요한 캐스팅을 줄이고, 잘못된 타입 사용을 컴파일 시점에 막을 수 있다.
- 제네릭 타입과 제네릭 메서드는 타입이 결정되는 시점이 다르다.
- 와일드카드는 이미 만들어진 제네릭 타입을 유연하게 받을 때 사용한다.
- 타입 이레이저 때문에 제네릭 타입 정보는 런타임에 대부분 사라진다.