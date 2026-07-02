# 컬렉션 프레임워크 - List와 리스트 추상화

## 1. 한 줄 요약

`List`는 순서가 있고 중복을 허용하는 자료 구조이며, 인터페이스로 추상화하면 `ArrayList`와 `LinkedList` 같은 구현체를 클라이언트 코드 변경 없이 교체할 수 있다.

## 2. 오늘 학습한 내용

오늘은 컬렉션 프레임워크의 `List`를 학습하면서 다음 내용을 배웠다.

- 리스트 자료 구조
- `MyArrayList`와 `MyLinkedList`
- `MyList` 인터페이스 추상화
- 구체 클래스 의존의 문제
- 의존관계 주입, DI
- 컴파일 타임 의존관계와 런타임 의존관계
- 전략 패턴
- 직접 구현한 리스트 성능 비교
- 자바가 제공하는 `ArrayList`, `LinkedList`
- 자바 리스트의 성능 비교

## 3. List 자료 구조

리스트는 순서가 있고, 중복을 허용하는 자료 구조이다.

```java
List<String> list = new ArrayList<>();

list.add("A");
list.add("B");
list.add("A");
```

위 코드에서 `"A"`는 중복으로 들어갈 수 있고, 저장된 순서도 유지된다.

```text
[A, B, A]
```

즉, `List`의 핵심 특징은 다음과 같다.

```text
순서 보장
중복 허용
인덱스 기반 접근 가능
```

## 4. 직접 만든 리스트와 추상화

직접 구현한 `MyArrayList`와 `MyLinkedList`는 내부 구조는 다르지만, 사용자 입장에서는 비슷한 기능을 제공한다.

```text
MyArrayList  -> 배열 기반 리스트
MyLinkedList -> 노드 기반 연결 리스트
```

내부 구현은 다르지만 둘 다 다음과 같은 기능을 제공할 수 있다.

```text
add()
get()
set()
remove()
size()
```

따라서 공통 기능을 `MyList` 인터페이스로 추상화할 수 있다.

```java
public interface MyList<E> {
    void add(E e);
    void add(int index, E e);
    E get(int index);
    E set(int index, E element);
    E remove(int index);
    int size();
}
```

그리고 `MyArrayList`와 `MyLinkedList`가 이 인터페이스를 구현하게 만들 수 있다.

```java
public class MyArrayList<E> implements MyList<E> {
}
```

```java
public class MyLinkedList<E> implements MyList<E> {
}
```

이렇게 하면 클라이언트 코드는 구체 클래스가 아니라 인터페이스에 의존할 수 있다.

## 5. 구체 클래스에 의존하는 문제

처음에는 `BatchProcessor`가 `MyArrayList`에 직접 의존했다.

```java
public class BatchProcessor {

    private final MyArrayList<Integer> list = new MyArrayList<>();

    public void logic(int size) {
        for (int i = 0; i < size; i++) {
            list.add(0, i);
        }
    }
}
```

이 코드는 `MyArrayList`에 강하게 의존한다.

만약 앞쪽에 데이터를 자주 추가하는 상황이라 `MyLinkedList`로 바꾸고 싶다면, `BatchProcessor` 내부 코드를 수정해야 한다.

```java
private final MyLinkedList<Integer> list = new MyLinkedList<>();
```

이처럼 구체 클래스에 직접 의존하면 구현체를 바꿀 때 클라이언트 코드도 함께 변경해야 한다.

## 6. 인터페이스에 의존하도록 변경

`BatchProcessor`가 구체 클래스가 아니라 `MyList` 인터페이스에 의존하도록 변경할 수 있다.

```java
public class BatchProcessor {

    private final MyList<Integer> list;

    public BatchProcessor(MyList<Integer> list) {
        this.list = list;
    }

    public void logic(int size) {
        for (int i = 0; i < size; i++) {
            list.add(0, i);
        }
    }
}
```

이제 `BatchProcessor`는 `MyArrayList`인지 `MyLinkedList`인지 직접 알 필요가 없다.

생성하는 쪽에서 원하는 구현체를 선택해서 전달하면 된다.

```java
public class BatchProcessorMain {

    public static void main(String[] args) {
        MyList<Integer> list = new MyArrayList<>();
        // MyList<Integer> list = new MyLinkedList<>();

        BatchProcessor processor = new BatchProcessor(list);
        processor.logic(50_000);
    }
}
```

이렇게 하면 `BatchProcessor` 코드를 변경하지 않고 리스트 구현체만 교체할 수 있다.

## 7. 의존관계 주입, DI

외부에서 필요한 의존 객체를 전달받는 것을 의존관계 주입이라고 한다.

영어로는 `Dependency Injection`, 줄여서 `DI`라고 한다.

이번 코드에서는 `BatchProcessor`가 사용할 `MyList` 구현체를 생성자로 전달받았다.

```java
public BatchProcessor(MyList<Integer> list) {
    this.list = list;
}
```

생성자를 통해 의존관계를 주입했기 때문에 생성자 의존관계 주입이라고 한다.

```text
BatchProcessor가 직접 MyArrayList를 생성하지 않는다.
외부에서 MyArrayList 또는 MyLinkedList를 생성해서 넣어준다.
```

이 방식은 나중에 Spring에서 매우 중요하게 사용된다.

Spring에서는 객체를 직접 생성해서 넣는 대신, Spring 컨테이너가 필요한 객체를 생성하고 주입해준다.

## 8. 컴파일 타임 의존관계와 런타임 의존관계

의존관계는 크게 두 가지로 나눌 수 있다.

```text
컴파일 타임 의존관계
런타임 의존관계
```

### 컴파일 타임 의존관계

컴파일 타임 의존관계는 소스 코드에서 보이는 의존관계이다.

```java
private final MyList<Integer> list;
```

`BatchProcessor` 코드를 보면 `MyArrayList`나 `MyLinkedList`가 보이지 않는다.

`BatchProcessor`는 컴파일 타임에 `MyList` 인터페이스에만 의존한다.

### 런타임 의존관계

런타임 의존관계는 프로그램이 실제로 실행될 때 만들어지는 객체 사이의 의존관계이다.

```java
MyList<Integer> list = new MyArrayList<>();
BatchProcessor processor = new BatchProcessor(list);
```

이 경우 실행 시점에는 `BatchProcessor`가 `MyArrayList` 인스턴스를 사용한다.

반대로 다음처럼 바꾸면 실행 시점에는 `MyLinkedList`를 사용한다.

```java
MyList<Integer> list = new MyLinkedList<>();
BatchProcessor processor = new BatchProcessor(list);
```

정리하면 다음과 같다.

```text
컴파일 타임: BatchProcessor -> MyList
런타임: BatchProcessor -> MyArrayList 또는 MyLinkedList
```

## 9. 전략 패턴

전략 패턴은 알고리즘을 클라이언트 코드 변경 없이 교체할 수 있게 만드는 디자인 패턴이다.

이번 예제에서는 `MyList`가 전략 인터페이스 역할을 한다.

```text
전략 인터페이스: MyList
구체 전략: MyArrayList, MyLinkedList
클라이언트: BatchProcessor
```

`BatchProcessor`는 `MyList` 인터페이스만 사용한다.

따라서 실제 알고리즘은 실행 시점에 `MyArrayList` 또는 `MyLinkedList`로 교체할 수 있다.

이 구조는 OCP 원칙과도 관련이 있다.

```text
OCP:
확장에는 열려 있고, 변경에는 닫혀 있어야 한다.
```

새로운 `MyList` 구현체를 추가해도 `BatchProcessor` 코드는 수정하지 않아도 된다.

## 10. ArrayList와 LinkedList 성능 비교

배열 리스트와 연결 리스트는 내부 구조가 다르기 때문에 성능 차이가 있다.

| 작업 | ArrayList | LinkedList |
|---|---|---|
| 앞에 추가/삭제 | O(n) | O(1) |
| 중간 추가/삭제 | O(n) | O(n) |
| 뒤에 추가/삭제 | O(1) | 구현에 따라 다름 |
| 인덱스 조회 | O(1) | O(n) |
| 검색 | O(n) | O(n) |

### ArrayList

`ArrayList`는 배열 기반 자료 구조이다.

장점:

```text
인덱스 조회가 빠르다.
뒤에 데이터를 추가하는 것이 빠르다.
메모리 연속성이 좋아 실제 성능이 좋은 경우가 많다.
```

단점:

```text
앞이나 중간에 데이터를 추가하면 기존 데이터를 이동해야 한다.
크기를 넘어서면 배열을 새로 만들고 복사해야 한다.
```

### LinkedList

`LinkedList`는 노드 기반 자료 구조이다.

장점:

```text
앞쪽 추가/삭제가 빠르다.
노드의 참조만 바꾸면 추가/삭제가 가능하다.
```

단점:

```text
인덱스 조회가 느리다.
검색도 순차적으로 노드를 따라가야 한다.
각 노드가 별도 객체이므로 메모리 접근 효율이 떨어질 수 있다.
```

## 11. 시간 복잡도와 실제 성능

시간 복잡도만 보면 `LinkedList`가 유리해 보이는 경우가 있다.

예를 들어 앞에 데이터를 추가하는 경우:

```text
ArrayList  -> O(n)
LinkedList -> O(1)
```

하지만 실제 성능은 시간 복잡도만으로 결정되지 않는다.

실제 성능에는 다음 요소들이 영향을 준다.

```text
CPU 캐시 효율
메모리 접근 패턴
객체 생성 비용
배열 복사 최적화
```

`ArrayList`는 배열을 사용하므로 데이터가 메모리에 연속적으로 배치된다.

그래서 CPU 캐시 효율이 좋고, 실제 성능이 좋은 경우가 많다.

반면 `LinkedList`는 각 노드가 별도의 객체로 존재하고 참조를 따라 이동해야 하므로 실제 성능이 떨어질 수 있다.

따라서 실무에서는 대부분 `ArrayList`를 기본으로 사용한다.

```text
기본 선택: ArrayList
앞쪽 추가/삭제가 매우 많을 때: LinkedList 고려
```

## 12. 자바의 List

자바는 컬렉션 프레임워크에서 `List` 인터페이스를 제공한다.

```java
List<String> list = new ArrayList<>();
```

`List`는 인터페이스이고, 대표 구현체는 다음과 같다.

```text
ArrayList
LinkedList
```

### Collection 인터페이스

`Collection`은 자바 컬렉션 프레임워크의 핵심 인터페이스이다.

`List`, `Set`, `Queue`는 `Collection`을 상속한다.

```text
Collection
 ├─ List
 ├─ Set
 └─ Queue
```

### List 인터페이스

`List`는 순서가 있고 중복을 허용하는 컬렉션이다.

```text
순서 보장
중복 허용
인덱스 기반 접근
```

## 13. 자바 ArrayList

자바의 `ArrayList`는 배열을 기반으로 동작한다.

```java
List<Integer> list = new ArrayList<>();
```

특징:

```text
배열 기반
인덱스 조회 O(1)
뒤에 추가는 평균적으로 O(1)
중간 추가/삭제는 O(n)
배열 복사는 최적화되어 있음
```

자바의 `ArrayList`는 내부 배열이 부족하면 더 큰 배열을 만들고 기존 데이터를 복사한다.

이 과정은 매번 발생하는 것이 아니라 가끔 발생하므로, 뒤에 추가하는 연산은 평균적으로 O(1)로 본다.

## 14. 자바 LinkedList

자바의 `LinkedList`는 이중 연결 리스트 구조를 사용한다.

```java
List<Integer> list = new LinkedList<>();
```

자바 `LinkedList`의 노드는 대략 다음 구조로 이해할 수 있다.

```java
class Node<E> {
    E item;
    Node<E> next;
    Node<E> prev;
}
```

`LinkedList`는 첫 번째 노드와 마지막 노드를 모두 참조한다.

```java
class LinkedList<E> {
    Node<E> first;
    Node<E> last;
    int size;
}
```

그래서 자바의 `LinkedList`는 마지막에 데이터를 추가하는 경우에도 O(1)의 성능을 제공할 수 있다.

또한 이중 연결 리스트이므로 앞 방향과 뒤 방향으로 모두 이동할 수 있다.

## 15. 헷갈린 점 / 주의할 점

- `List`는 순서가 있고 중복을 허용한다.
- `ArrayList`와 `LinkedList`는 모두 `List` 구현체이다.
- 구체 클래스에 의존하면 구현체를 바꿀 때 클라이언트 코드도 수정해야 한다.
- 인터페이스에 의존하면 구현체를 더 유연하게 교체할 수 있다.
- DI는 필요한 객체를 내부에서 직접 만들지 않고 외부에서 주입받는 방식이다.
- 생성자를 통해 의존관계를 주입하면 생성자 주입이라고 한다.
- 컴파일 타임 의존관계는 코드에서 보이는 의존관계이다.
- 런타임 의존관계는 실제 실행 시점에 만들어지는 객체 사이의 의존관계이다.
- 전략 패턴은 알고리즘을 클라이언트 코드 변경 없이 교체할 수 있게 한다.
- 시간 복잡도와 실제 성능은 항상 완전히 같지는 않다.
- `LinkedList`가 이론적으로 유리해 보여도 실제로는 `ArrayList`가 더 빠른 경우가 많다.
- 실무에서는 대부분 `ArrayList`를 기본으로 사용한다.
- 앞쪽 추가/삭제가 매우 많은 경우에만 `LinkedList`를 고려한다.

## 16. 오늘의 결론

`List`는 순서가 있고 중복을 허용하는 자료 구조이다.

`ArrayList`는 배열 기반이고, `LinkedList`는 노드 기반이다.

공통 기능을 인터페이스로 추상화하면 클라이언트 코드는 구체 클래스가 아니라 인터페이스에 의존할 수 있다.

`BatchProcessor`가 `MyList`에 의존하도록 만들면 `MyArrayList`와 `MyLinkedList`를 실행 시점에 선택해서 사용할 수 있다.

이것은 생성자 의존관계 주입이며, 전략 패턴의 예시이기도 하다.

성능 관점에서는 대부분의 경우 `ArrayList`를 기본으로 사용하는 것이 좋다.

`LinkedList`는 앞쪽 추가/삭제가 매우 많은 특수한 상황에서 고려할 수 있다.