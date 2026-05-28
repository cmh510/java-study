# 자바 메모리 구조와 static

## 1. 한 줄 요약

자바 메모리는 크게 메서드 영역, 스택 영역, 힙 영역으로 나뉘며, `static`은 클래스 단위로 공유되는 변수와 메서드를 만들 때 사용한다.

## 2. 왜 필요한가?

- 자바 코드가 실행될 때 변수, 객체, 메서드 정보가 어디에 저장되는지 이해하면
    객체 생성, 메서드 호출, `static` 사용 원리를 더 명확하게 이해할 수 있다.
- 특히 참조형 변수와 객체의 위치, 지역 변수의 생명주기, `static` 변수의 공유 특성을 이해하는 데 도움이 된다.

## 3. 자바 메모리 구조

자바의 메모리 구조는 크게 다음 영역으로 나눌 수 있다.

```text
메서드 영역
스택 영역
힙 영역
```

## 4. 메서드 영역

메서드 영역은 클래스 정보를 보관하는 공간이다.

클래스를 붕어빵 틀에 비유한다면, 메서드 영역에는 붕어빵 틀에 해당하는 클래스 정보가 저장된다.

메서드 영역은 프로그램 실행에 필요한 공통 데이터를 관리하며, 프로그램의 여러 영역에서 공유된다.

메서드 영역에는 대표적으로 다음 정보가 저장된다.

- 클래스 정보
- static 변수
- 런타임 상수 풀

### 클래스 정보

클래스의 실행 코드, 필드 정보, 메서드 정보, 생성자 정보 등이 저장된다.

```java
class Member {
    String name;

    void printName() {
        System.out.println(name);
    }
}
```

위 코드에서 `Member` 클래스의 구조와 메서드 코드 같은 정보가 메서드 영역에 저장된다고 이해할 수 있다.

### static 영역

`static`이 붙은 변수는 클래스 단위로 관리된다.

```java
class Counter {
    static int count;
}
```

`count`는 객체마다 따로 생기는 것이 아니라 클래스에 하나만 존재한다.

### 런타임 상수 풀

프로그램 실행에 필요한 공통 리터럴 상수를 보관한다.

예를 들어 문자열 리터럴이나 상수 정보가 이 영역에서 관리될 수 있다.

```java
String text = "hello";
```

## 5. 스택 영역

스택 영역은 실제 프로그램 실행 흐름을 관리하는 공간이다.

메서드가 호출될 때마다 스택 프레임이 하나씩 쌓이고, 메서드가 종료되면 해당 스택 프레임이 제거된다.

스택 프레임에는 다음과 같은 정보가 들어간다.

- 지역 변수
- 매개변수
- 중간 연산 결과
- 메서드 호출 정보

```java
public static void main(String[] args) {
    int value = 10;
    method(value);
}

public static void method(int number) {
    int result = number * 2;
}
```

실행 흐름은 다음처럼 이해할 수 있다.

```text
main() 호출 -> main 스택 프레임 생성
method() 호출 -> method 스택 프레임 생성
method() 종료 -> method 스택 프레임 제거
main() 종료 -> main 스택 프레임 제거
```

스택은 후입 선출 구조이다.

```text
LIFO = Last In First Out
나중에 들어온 것이 먼저 나간다.
```

## 6. 힙 영역

힙 영역은 객체와 배열이 생성되는 공간이다.

`new`를 사용하면 힙 영역에 객체가 만들어진다.

```java
Member member = new Member();
```

위 코드에서 실제 `Member` 객체는 힙 영역에 생성된다.

지역 변수 `member`는 스택 영역에 만들어지고, 힙에 있는 객체를 가리키는 참조값을 가진다.

```text
스택 영역:
member -> 참조값

힙 영역:
Member 객체
```

배열도 객체이므로 힙 영역에 생성된다.

```java
int[] numbers = new int[3];
```

이 경우 `numbers` 변수는 스택에 있고, 실제 배열 객체는 힙에 있다.

## 7. 지역 변수와 객체의 위치

지역 변수는 스택 영역에 저장된다.

하지만 참조형 지역 변수의 경우, 변수 안에 객체 자체가 들어가는 것이 아니라 객체를 가리키는 참조값이 들어간다.

```java
public static void main(String[] args) {
    Member member = new Member();
}
```

정리하면:

```text
member 변수 = 스택 영역
new Member() 객체 = 힙 영역
member 변수 안의 값 = 힙 객체를 가리키는 참조값
```

이 구조를 이해하면 참조형 변수의 공유와 사이드 이펙트도 더 쉽게 이해할 수 있다.

## 8. 스택과 큐

### 스택

스택은 후입 선출 구조이다.

```text
LIFO = Last In First Out
```

나중에 들어온 데이터가 먼저 나간다.

메서드 호출 구조는 스택 방식으로 동작한다.

```text
main()
 -> methodA()
   -> methodB()
```

`methodB()`가 가장 나중에 호출되었으므로 가장 먼저 종료된다.

### 큐

큐는 선입 선출 구조이다.

```text
FIFO = First In First Out
```

먼저 들어온 데이터가 먼저 나간다.

대기열처럼 생각할 수 있다.

```text
먼저 줄 선 사람이 먼저 나간다.
```

## 9. 멤버 변수의 종류

멤버 변수는 클래스 안에 선언된 변수이며, 크게 인스턴스 변수와 클래스 변수로 나눌 수 있다.

### 인스턴스 변수

`static`이 붙지 않은 멤버 변수이다.

```java
class Member {
    String name;
}
```

인스턴스 변수는 객체를 생성해야 사용할 수 있고, 각각의 인스턴스에 소속된다.

```java
Member member1 = new Member();
Member member2 = new Member();

member1.name = "userA";
member2.name = "userB";
```

`member1.name`과 `member2.name`은 서로 다른 객체에 속한 값이다.

### 클래스 변수

`static`이 붙은 멤버 변수이다.

클래스 변수, 정적 변수, static 변수라고도 부른다.

```java
class Member {
    static int count;
}
```

클래스 변수는 인스턴스와 무관하게 클래스에 소속된다.

프로그램 실행 중 클래스가 메모리에 로딩될 때 하나만 만들어지고, 여러 곳에서 공유된다.

```java
Member.count++;
```

객체를 통해서도 접근할 수는 있지만, 클래스 변수는 클래스 이름으로 접근하는 것이 좋다.

```java
Member member = new Member();

member.count++; // 가능하지만 권장하지 않음
Member.count++; // 권장
```

## 10. 멤버 메서드의 종류

멤버 메서드는 클래스 안에 선언된 메서드이며, 인스턴스 메서드와 클래스 메서드로 나눌 수 있다.

### 인스턴스 메서드

`static`이 붙지 않은 메서드이다.

```java
class Member {
    String name;

    void printName() {
        System.out.println(name);
    }
}
```

인스턴스 메서드는 객체를 생성한 뒤 객체를 통해 호출한다.

```java
Member member = new Member();
member.printName();
```

인스턴스 메서드는 인스턴스 변수와 static 변수 모두 사용할 수 있다.

### 클래스 메서드

`static`이 붙은 메서드이다.

정적 메서드, static 메서드라고도 부른다.

```java
class MathUtil {

    static int add(int a, int b) {
        return a + b;
    }
}
```

클래스 메서드는 객체를 생성하지 않고 클래스 이름으로 호출할 수 있다.

```java
int result = MathUtil.add(10, 20);
```

## 11. static 메서드의 특징

`static` 메서드는 클래스 단위로 동작한다.

따라서 인스턴스 생성과 관계없이 호출할 수 있다.

```java
MathUtil.add(10, 20);
```

`static` 메서드는 같은 클래스 내부의 `static` 멤버를 직접 사용할 수 있다.
- 여기서 static 멤버는 static 변수와 static 메서드를 모두 포함하는 말이야.

```java
class Counter {
    static int count;

    static void increase() {
        count++;
    }
}
```

하지만 `static` 메서드는 인스턴스 변수나 인스턴스 메서드를 직접 사용할 수 없다.

```java
class Member {
    String name;

    static void printName() {
        System.out.println(name); // 컴파일 오류
    }
}
```

이유는 `static` 메서드는 객체 없이 호출될 수 있는데, 인스턴스 변수는 객체가 있어야 존재하기 때문이다.

인스턴스 변수나 인스턴스 메서드를 사용하려면 객체를 생성해서 참조해야 한다.

```java
class Member {
    String name;

    static void printName(Member member) {
        System.out.println(member.name);
    }
}
```

반대로 인스턴스 메서드는 `static` 변수와 `static` 메서드를 사용할 수 있다.

```java
class Member {
    static int count;
    String name;

    void printInfo() {
        System.out.println(count);
        System.out.println(name);
    }
}
```

정리하면:

```text
static 메서드:
- static 변수 사용 가능
- static 메서드 호출 가능
- 인스턴스 변수 직접 사용 불가
- 인스턴스 메서드 직접 호출 불가

인스턴스 메서드:
- 인스턴스 변수 사용 가능
- 인스턴스 메서드 호출 가능
- static 변수 사용 가능
- static 메서드 호출 가능
```

## 12. 헷갈린 점 / 주의할 점

- 메서드 영역은 클래스 정보와 static 변수를 보관한다.
- 스택 영역은 메서드 호출과 지역 변수를 관리한다.
- 힙 영역은 `new`로 생성된 객체와 배열을 보관한다.
- 지역 변수는 스택에 저장된다.
- 참조형 지역 변수에는 객체 자체가 아니라 참조값이 저장된다.
- 실제 객체는 힙 영역에 있다.
- 스택은 후입 선출, 큐는 선입 선출 구조이다.
- 인스턴스 변수는 객체마다 따로 존재한다.
- 클래스 변수는 클래스 단위로 하나만 존재하고 공유된다.
- `static` 변수는 클래스 이름으로 접근하는 것이 좋다.
- `static` 메서드는 객체 없이 호출할 수 있다.
- `static` 메서드는 인스턴스 변수나 인스턴스 메서드를 직접 사용할 수 없다.
- 인스턴스 메서드는 인스턴스 멤버와 static 멤버 모두 사용할 수 있다.

## 13. 오늘의 결론

- 자바 메모리는 메서드 영역, 스택 영역, 힙 영역으로 나누어 이해할 수 있다.
- 클래스 정보와 static 변수는 메서드 영역에 저장된다.
- 메서드 호출 시 스택 프레임이 쌓이고, 메서드 종료 시 제거된다.
- 객체와 배열은 힙 영역에 생성된다.
- 참조형 변수는 객체 자체가 아니라 객체를 가리키는 참조값을 가진다.
- `static`은 클래스 단위로 공유되는 변수와 메서드를 만들 때 사용한다.