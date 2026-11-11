# 기본형과 참조형

## 1. 한 줄 요약

자바의 데이터 타입은 크게 기본형과 참조형으로 나뉘며, 기본형은 값을 직접 저장하고 참조형은 객체를 가리키는 참조값을 저장한다.

## 2. 왜 필요한가?

기본형과 참조형은 값을 저장하고 전달하는 방식이 다르다.

이 차이를 이해해야 변수 대입, 메서드 호출, 객체 변경, `null`, 초기화 규칙을 정확히 이해할 수 있다.

## 3. 기본형과 참조형의 구분

자바의 데이터 타입은 크게 기본형과 참조형으로 나눌 수 있다.

```text
자바 데이터 타입
 ├─ 기본형
 └─ 참조형
```

### 기본형

기본형은 값을 직접 저장하는 타입이다.

대표적인 기본형은 다음과 같다.

```text
int, long, double, boolean, char
```

```java
int a = 10;
boolean flag = true;
```

기본형 변수에는 실제 값이 들어간다.

```text
a = 10
flag = true
```

### 참조형

기본형을 제외한 나머지는 대부분 참조형이다.

클래스와 배열을 다루는 변수는 참조형이다.

```java
Student student = new Student();
int[] numbers = new int[3];
String name = "Java";
```

참조형 변수에는 객체 자체가 들어가는 것이 아니라, 객체를 가리키는 참조값이 들어간다.

```text
student 변수 -> Student 객체
numbers 변수 -> int[] 배열 객체
```

## 4. 기본형과 참조형의 차이

| 구분 | 기본형 | 참조형 |
|---|---|---|
| 저장 값 | 실제 값 | 객체를 가리키는 참조값 |
| 예시 | `int`, `double`, `boolean` | 클래스, 배열, `String` |
| 산술 연산 | 가능 | 참조값 자체로는 불가능 |
| `null` 할당 | 불가능 | 가능 |

기본형은 산술 연산을 할 수 있다.

```java
int a = 10;
int b = 20;

int result = a + b;
```

참조형 변수는 참조값을 저장하므로 참조값 자체로 산술 연산을 할 수 없다.

```java
Student student1 = new Student();
Student student2 = new Student();

// student1 + student2; // 불가능
```

기본형에는 `null`을 넣을 수 없다.

```java
int value = null; // 컴파일 오류
```

참조형에는 `null`을 넣을 수 있다.

```java
Student student = null;
```

`null`은 참조할 대상이 없다는 뜻이다.

## 5. 기본형과 참조형의 대입

기본형과 참조형 모두 대입할 때 변수 안에 있는 값을 복사해서 전달한다.

다만 변수 안에 들어 있는 값의 종류가 다르다.

### 기본형 대입

기본형은 실제 값을 복사한다.

```java
int a = 10;
int b = a;

b = 20;

System.out.println(a); // 10
System.out.println(b); // 20
```

`b = a`를 하면 `a`의 값 `10`이 복사되어 `b`에 들어간다.

이후 `b`를 변경해도 `a`에는 영향이 없다.

### 참조형 대입

참조형은 참조값을 복사한다.

```java
Student s1 = new Student();
Student s2 = s1;
```

`s2 = s1`을 하면 객체가 복사되는 것이 아니라, 같은 객체를 가리키는 참조값이 복사된다.

```text
s1 ─┐
    ├─ Student 객체
s2 ─┘
```

따라서 `s1`과 `s2`는 같은 객체를 참조한다.

## 6. 메서드 호출과 기본형

메서드 호출 시에도 변수의 값이 복사되어 매개변수로 전달된다.

기본형은 실제 값이 복사된다.

```java
public static void changePrimitive(int value) {
    value = 20;
}
```

```java
int a = 10;

changePrimitive(a);

System.out.println(a); // 10
```

`changePrimitive()` 안에서 `value`를 변경해도 호출자의 변수 `a`에는 영향이 없다.

왜냐하면 `value`는 `a`의 값을 복사해서 받은 별도의 지역 변수이기 때문이다.

## 7. 메서드 호출과 참조형

참조형도 메서드 호출 시 변수의 값이 복사된다.

단, 참조형 변수의 값은 객체를 가리키는 참조값이다.

```java
public static void changeStudent(Student student) {
    student.name = "changed";
}
```

```java
Student s1 = new Student();
s1.name = "original";

changeStudent(s1);

System.out.println(s1.name); // changed
```

`changeStudent(s1)`을 호출하면 `s1`의 참조값이 매개변수 `student`에 복사된다.

```text
s1 ───────┐
          ├─ Student 객체
student ─┘
```

따라서 메서드 안에서 `student.name`을 변경하면 같은 객체를 참조하는 `s1`에서도 변경된 값이 보인다.

중요한 점은 객체가 복사된 것이 아니라 참조값이 복사되었다는 것이다.

## 8. 참조형 매개변수 재대입과 객체 변경의 차이

참조형 매개변수로 받은 객체의 멤버 변수를 변경하면 호출자에게 영향이 있다.

하지만 매개변수 자체를 다른 객체로 다시 대입하는 것은 호출자의 변수에 영향을 주지 않는다.

```java
public static void changeReference(Student student) {
    student = new Student();
    student.name = "new";
}
```

```java
Student s1 = new Student();
s1.name = "original";

changeReference(s1);

System.out.println(s1.name); // original
```

이 경우 `student` 매개변수는 처음에는 `s1`과 같은 객체를 참조한다.

하지만 메서드 안에서 `student = new Student()`를 하면 매개변수 `student`만 새로운 객체를 참조하게 된다.

호출자의 변수 `s1`은 여전히 기존 객체를 참조한다.

정리하면:

```text
student.name 변경 = 같은 객체의 내부 값 변경, 호출자에게 영향 있음
student = new Student() = 매개변수 변수만 다른 참조값으로 변경, 호출자 변수에는 영향 없음
```

## 9. 변수의 초기화

변수는 선언 위치에 따라 초기화 규칙이 다르다.

### 멤버 변수

멤버 변수는 클래스 안에 선언된 필드이다.

인스턴스를 생성할 때 자동으로 기본값으로 초기화된다.

```java
class Student {
    int age;
    boolean active;
    String name;
}
```

기본값은 다음과 같다.

| 타입 | 기본값 |
|---|---|
| 숫자 타입 | `0` |
| `boolean` | `false` |
| 참조형 | `null` |

```java
Student student = new Student();

System.out.println(student.age);    // 0
System.out.println(student.active); // false
System.out.println(student.name);   // null
```

### 지역 변수

지역 변수는 메서드, 생성자, 코드 블록 안에서 선언된 변수이다.

지역 변수는 자동으로 초기화되지 않으므로 직접 초기화해야 한다.

```java
public static void main(String[] args) {
    int value;

    System.out.println(value); // 컴파일 오류
}
```

지역 변수는 사용하기 전에 반드시 값을 넣어야 한다.

```java
public static void main(String[] args) {
    int value = 10;

    System.out.println(value);
}
```

## 10. 헷갈린 점 / 주의할 점

- 기본형은 값을 직접 저장한다.
- 참조형은 객체를 가리키는 참조값을 저장한다.
- 클래스와 배열을 다루는 변수는 참조형이다.
- `String`도 클래스이므로 참조형이다.
- 기본형은 산술 연산이 가능하다.
- 참조형 변수의 참조값 자체로는 산술 연산을 할 수 없다.
- 기본형에는 `null`을 넣을 수 없다.
- 참조형에는 `null`을 넣을 수 있다.
- 대입할 때 기본형은 실제 값을 복사한다.
- 대입할 때 참조형은 참조값을 복사한다.
- 메서드 호출 시 기본형은 값이 복사되므로 호출자 변수에 영향이 없다.
- 메서드 호출 시 참조형도 참조값이 복사된다.
- 참조형 매개변수로 객체 내부 값을 변경하면 호출자의 객체도 변경된다.
- 참조형 매개변수 자체를 다른 객체로 재대입해도 호출자의 참조 변수는 바뀌지 않는다.
- 멤버 변수는 자동 초기화된다.
- 지역 변수는 직접 초기화해야 한다.

## 11. 오늘의 결론

- 기본형과 참조형 모두 대입이나 메서드 호출 시 변수 안의 값이 복사된다.
- 기본형 변수 안에는 실제 값이 들어 있다.
- 참조형 변수 안에는 객체를 가리키는 참조값이 들어 있다.
- 참조형 변수끼리 대입하면 같은 객체를 공유할 수 있다.
- 참조형 매개변수를 통해 객체 내부 값을 변경하면 호출자에게도 영향이 있다.
- 멤버 변수는 자동 초기화되지만, 지역 변수는 반드시 직접 초기화해야 한다.