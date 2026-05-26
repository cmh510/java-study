// class 안에 들어가는 변수: 필드 또는 멤버 변수
class Student {
    String name;    // 멤버 변수
    int age;        // 멤버 변수
    int grade;      // 멤버 변수
}
// 클래스는 관례상 대문자로 시작, 낙타 표기법 사용
// 예): Student, User, MemberService

// new Student()로 만들어진 실체를 객체(인스턴스)라고 함.
// student1은 객체 자체가 아니라, 객체를 가리키는 참조값(주소)을 가진 변수임.

// 객체 사용 : .(점, dot)으로 필드 접근/값 대입/조회
public class Main {
    public static void main(String[] args) {
        Student student1 = new Student();
        
        student1.name = "학생1";
        student1.age = 15;
        student1.grade = 90;

        System.out.println("이름:" + student1.name + " 나이:" + student1.age + " 성적:" + student1.grade);
    }
}

// Student[] students = new Student[2];
// 는 Student 객체 2개가 만들어지는 것이 아닌
// Student를 가리킬 참조칸 2개가 만들어지는 것.

// 변형문제: Student 출력 로직을 printInfo() 메서드로 이동
// 핵심: Main은 객체 생성/값 세팅만, 출력은 student.printInfo()로 호출
// 배운 점: 인스턴스 메서드는 객체.메서드() 형태로 호출
// 실수: public static void main(String[] args) 시그니처 필요

# 클래스와 객체 기본 개념

## 1. 한 줄 요약

클래스는 객체를 만들기 위한 설계도이고, 객체는 클래스를 바탕으로 `new`를 통해 생성된 실체다.

## 2. 왜 필요한가?

- 서로 관련 있는 데이터를 각각의 변수로 따로 관리하면 코드가 복잡해진다.
- 클래스를 사용하면 관련 있는 데이터를 하나의 타입으로 묶을 수 있고, 객체를 생성해 여러 데이터를 구조적으로 관리할 수 있다.

## 3. 핵심 개념

### 클래스와 필드

클래스 안에 선언된 변수는 필드 또는 멤버 변수라고 부른다.

```java
class Student {
    String name; // 필드, 멤버 변수
    int age;     // 필드, 멤버 변수
    int grade;   // 필드, 멤버 변수
}
```

`Student` 클래스는 학생 정보를 담기 위한 새로운 타입이라고 볼 수 있다.

### 클래스 이름 관례

클래스 이름은 관례상 대문자로 시작하고, 낙타 표기법을 사용한다.

```text
Student
User
MemberService
```

### 객체와 인스턴스

`new Student()`를 실행하면 `Student` 클래스를 바탕으로 실제 객체가 생성된다.

```java
Student student1 = new Student();
```

여기서 `new Student()`로 만들어진 실체를 객체 또는 인스턴스라고 한다.

`student1`은 객체 자체가 아니라, 객체를 가리키는 참조값을 가진 변수다.

```text
student1 변수 -> Student 객체
```

즉, 변수에는 객체가 직접 들어가는 것이 아니라 객체의 위치를 가리키는 값이 들어간다.

### 객체의 필드 사용

객체의 필드에 접근할 때는 `.`을 사용한다.

```
student1.name = "학생1";
student1.age = 15;
student1.grade = 90;
```

필드 값을 조회할 때도 `.`을 사용한다.

```
System.out.println(student1.name);
```

## 4. 예제 코드

### 객체 생성과 필드 사용

```java
class Student {
    String name;
    int age;
    int grade;
}
```

```java
public class Main {
    public static void main(String[] args) {
        Student student1 = new Student();

        student1.name = "학생1";
        student1.age = 15;
        student1.grade = 90;

        System.out.println(
                "이름:" + student1.name
                        + " 나이:" + student1.age
                        + " 성적:" + student1.grade
        );
    }
}
```

### 인스턴스 메서드로 출력 로직 이동

객체와 관련된 기능은 클래스 안의 메서드로 옮길 수 있다.

```java
class Student {
    String name;
    int age;
    int grade;

    void printInfo() {
        System.out.println("이름:" + name + " 나이:" + age + " 성적:" + grade);
    }
}
```

```java
public class Main {
    public static void main(String[] args) {
        Student student1 = new Student();

        student1.name = "학생1";
        student1.age = 15;
        student1.grade = 90;

        student1.printInfo();
    }
}
```

`printInfo()`는 인스턴스 메서드이므로 객체를 통해 호출한다.

```
student1.printInfo();
```

### 객체 배열

```java
Student[] students = new Student[2];
```

위 코드는 `Student` 객체 2개를 생성하는 것이 아니다.

`Student` 객체를 가리킬 수 있는 참조 변수 칸 2개를 가진 배열을 만드는 것이다.

```text
students[0] -> null
students[1] -> null
```

따라서 각 칸에 객체를 따로 생성해서 넣어야 한다.

```
students[0] = new Student();
students[1] = new Student();
```

객체를 넣은 뒤에 필드를 사용할 수 있다.

```
students[0].name = "학생1";
students[1].name = "학생2";
```

## 5. 헷갈린 점 / 주의할 점

- 클래스 안에 선언된 변수는 필드 또는 멤버 변수라고 부른다.
- `new Student()`로 객체가 생성된다.
- `student1`은 객체 자체가 아니라 객체를 가리키는 참조값을 가진 변수다.
- 객체의 필드와 메서드는 `.`으로 접근한다.
- 인스턴스 메서드는 `객체.메서드()` 형태로 호출한다.
- `Student[] students = new Student[2]`는 객체 2개를 만드는 것이 아니라, 참조값을 담을 배열 칸 2개를 만드는 것이다.
- 객체 배열의 각 칸은 객체를 넣기 전까지 `null`이다.
- `main` 메서드는 `public static void main(String[] args)` 형태로 작성해야 실행 시작점으로 인식된다.

## 6. 오늘의 결론

- 클래스는 객체를 만들기 위한 설계도다.
- 객체는 `new`를 통해 생성된 실제 데이터 묶음이다.
- 참조 변수는 객체 자체가 아니라 객체의 위치를 가리키는 값을 가진다.
- 객체와 관련된 기능은 인스턴스 메서드로 클래스 안에 둘 수 있다.
- 객체 배열은 객체 자체가 아니라 객체를 가리키는 참조값들을 담는 배열이다.