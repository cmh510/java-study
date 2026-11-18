# Java 컬렉션 프레임워크 - 순회와 정렬, Collection 인터페이스

## 1. 한 줄 요약

자바 컬렉션 프레임워크는 다양한 자료구조를 일관된 방식으로 다루기 위한 인터페이스와 구현체를 제공한다.

- `Iterable`은 데이터를 순회할 수 있도록 `Iterator`를 제공하는 인터페이스이다.
- `Iterator`는 데이터의 순회 위치를 관리하면서 요소를 하나씩 반환하는 인터페이스이다.
- `Comparable`은 객체 자체에 기본 정렬 기준을 정의하는 인터페이스이다.
- `Comparator`는 객체 외부에서 별도의 정렬 기준을 정의하는 인터페이스이다.
- `Collection`은 `List`, `Set`, `Queue` 등이 공유하는 기본 기능을 정의한 인터페이스이다.
- `Collections`는 컬렉션을 정렬하거나 섞는 등 다양한 유틸리티 기능을 제공하는 클래스이다.

---

## 2. Iterable과 Iterator

### 왜 필요한가?

자바는 `ArrayList`, `LinkedList`, `HashSet`, `TreeSet` 등 다양한 자료구조를 제공한다.

각 자료구조는 내부적으로 데이터를 저장하는 방식이 다르다.

예를 들어 다음과 같다.

- `ArrayList`는 배열을 기반으로 데이터를 저장한다.
- `LinkedList`는 노드를 연결하여 데이터를 저장한다.
- `HashSet`은 해시 구조를 활용한다.
- `TreeSet`은 트리 구조를 활용한다.

내부 구조는 다르지만, 개발자는 이러한 자료구조의 요소를 일관된 방식으로 순회하고 싶을 것이다.

이를 위해 자바는 `Iterable`과 `Iterator` 인터페이스를 제공한다.

### Iterable이란?

`Iterable`은 **순회할 수 있는 객체가 구현하는 인터페이스**이다.

핵심 메서드는 다음과 같다.

```java
Iterator<T> iterator();
```

`iterator()`는 해당 객체의 요소를 순회할 수 있는 `Iterator`를 반환한다.

즉, `Iterable`이 직접 순회 위치를 관리하는 것이 아니라, 순회에 사용할 `Iterator`를 제공한다.

대표적으로 `List`와 `Set`은 `Iterable`을 상속한 인터페이스 구조에 속한다.

```java
List<Integer> list = new ArrayList<>();
Set<Integer> set = new HashSet<>();
```

두 컬렉션 모두 `iterator()`를 호출할 수 있다.

```java
Iterator<Integer> listIterator = list.iterator();
Iterator<Integer> setIterator = set.iterator();
```

### Iterator란?

`Iterator`는 컬렉션의 요소를 순서대로 방문하기 위한 인터페이스이다.

핵심 메서드는 다음과 같다.

| 메서드 | 역할 |
|---|---|
| `hasNext()` | 다음 요소가 존재하는지 확인 |
| `next()` | 다음 요소를 반환하고 순회 위치를 진행 |
| `remove()` | 마지막으로 반환한 요소 제거(지원하는 구현체에서 사용 가능) |

일반적으로 `hasNext()`와 `next()`를 가장 많이 사용한다.

```java
List<Integer> list = List.of(10, 20, 30);

Iterator<Integer> iterator = list.iterator();

while (iterator.hasNext()) {
    System.out.println(iterator.next());
}
```

출력 결과:

```text
10
20
30
```

### hasNext()와 next()의 차이

`hasNext()`는 다음 요소의 존재 여부만 확인한다.

```java
Iterator<Integer> iterator = List.of(10, 20, 30).iterator();

System.out.println(iterator.hasNext()); // true
System.out.println(iterator.hasNext()); // true
System.out.println(iterator.next());    // 10
```

`hasNext()`를 여러 번 호출해도 순회 위치는 변경되지 않는다.

반면 `next()`는 다음 요소를 반환하면서 순회 위치를 진행한다.

```java
Iterator<Integer> iterator = List.of(10, 20, 30).iterator();

System.out.println(iterator.next()); // 10
System.out.println(iterator.next()); // 20
System.out.println(iterator.next()); // 30
```

모든 요소를 순회한 이후에는 `hasNext()`가 `false`를 반환한다.

그 상태에서 `next()`를 호출하면 `NoSuchElementException`이 발생한다.

따라서 일반적으로 `hasNext()`로 확인한 후 `next()`를 사용한다.

### Iterator의 순회 위치

`Iterator`는 자신이 어디까지 순회했는지 관리한다.

```java
List<Integer> list = List.of(10, 20, 30);

Iterator<Integer> iterator1 = list.iterator();
Iterator<Integer> iterator2 = list.iterator();

System.out.println(iterator1.next()); // 10
System.out.println(iterator1.next()); // 20

System.out.println(iterator2.next()); // 10
```

`iterator1`과 `iterator2`는 서로 독립적인 순회 상태를 가진다.

따라서 새로운 `Iterator`를 생성하면 처음부터 다시 순회할 수 있다.

---

## 3. Iterable과 향상된 for문

향상된 for문은 컬렉션의 요소를 간단하게 순회하기 위한 문법이다.

자바에서는 `Iterable`을 구현한 객체에 향상된 for문을 사용할 수 있다.

```java
List<Integer> list = List.of(10, 20, 30);

for (Integer value : list) {
    System.out.println(value);
}
```

`Iterable`을 대상으로 하는 향상된 for문은 내부적으로 `Iterator`를 사용한다.

개념적으로 다음 코드와 비슷하게 동작한다.

```java
Iterator<Integer> iterator = list.iterator();

while (iterator.hasNext()) {
    Integer value = iterator.next();
    System.out.println(value);
}
```

즉, 향상된 for문은 `iterator()`, `hasNext()`, `next()`를 직접 작성하지 않아도 순회할 수 있도록 도와주는 문법이다.

### 배열의 향상된 for문

주의할 점은 **배열도 향상된 for문을 사용할 수 있지만, 배열 자체가 `Iterable`을 구현하는 것은 아니라는 것**이다.

```java
int[] numbers = {10, 20, 30};

for (int number : numbers) {
    System.out.println(number);
}
```

배열의 향상된 for문은 개념적으로 인덱스를 이용해 순회한다.

```java
for (int i = 0; i < numbers.length; i++) {
    int number = numbers[i];
    System.out.println(number);
}
```

정리하면 다음과 같다.

- 배열의 향상된 for문은 인덱스를 기반으로 동작한다.
- `Iterable`의 향상된 for문은 `Iterator`를 기반으로 동작한다.

### Iterator를 직접 사용하는 이유

향상된 for문이 더 간단한데도 `Iterator`를 직접 사용하는 이유는 순회 과정을 더 세밀하게 제어할 수 있기 때문이다.

예를 들어 다음과 같은 상황에서 유용하다.

- 순회 위치를 유지하면서 다음 요소를 꺼내야 할 때
- 다음 요소가 있는지 직접 확인해야 할 때
- 순회 중 조건에 따라 요소를 안전하게 제거해야 할 때

단순히 전체 요소를 조회하거나 출력하는 작업이라면 향상된 for문을 사용하는 것이 일반적으로 편리하다.

---

## 4. Iterable과 Iterator의 관계

두 인터페이스는 다음과 같은 관계를 가진다.

```text
Iterable
   │
   └── iterator() 호출
          │
          ▼
       Iterator
          │
          ├── hasNext()
          └── next()
```

두 인터페이스의 차이는 다음과 같다.

| 구분 | Iterable | Iterator |
|---|---|---|
| 목적 | 순회 가능한 객체를 표현 | 실제 순회 작업 수행 |
| 핵심 메서드 | `iterator()` | `hasNext()`, `next()` |
| 순회 위치 관리 | 하지 않음 | 관리함 |
| 주요 사용 | 향상된 for문 | while문을 통한 직접 순회 |

`Iterable`과 `Iterator`는 서로 다른 역할을 담당한다.

**Iterable은 Iterator를 제공하고, Iterator는 실제로 요소를 순회한다.**

---

## 5. Comparable과 Comparator

### 왜 필요한가?

숫자나 문자열은 자바에서 기본적인 정렬 기준을 제공한다.

```java
Integer[] numbers = {30, 10, 20};

Arrays.sort(numbers);
```

하지만 직접 만든 객체는 어떤 값을 기준으로 정렬해야 할지 자바가 자동으로 알 수 없다.

예를 들어 회원에게 다음 정보가 있다고 가정해 보자.

```java
class MyUser {
    private String id;
    private int age;
}
```

회원 객체는 나이, ID 등 다양한 기준으로 정렬할 수 있다.

이러한 정렬 기준을 정의할 때 `Comparable`과 `Comparator`를 사용한다.

### Comparable이란?

`Comparable`은 **객체 자신의 기본 정렬 기준을 정의하는 인터페이스**이다.

핵심 메서드는 다음과 같다.

```java
int compareTo(T o);
```

`compareTo()`는 현재 객체인 `this`와 비교 대상 객체인 `o`를 비교한다.

예를 들어 회원의 나이를 기본 정렬 기준으로 사용한다고 가정해 보자.

```java
public class MyUser implements Comparable<MyUser> {

    private String id;
    private int age;

    public MyUser(String id, int age) {
        this.id = id;
        this.age = age;
    }

    public String getId() {
        return id;
    }

    public int getAge() {
        return age;
    }

    @Override
    public int compareTo(MyUser o) {
        return Integer.compare(this.age, o.age);
    }
}
```

이 클래스는 나이를 기준으로 오름차순 정렬하도록 구현되어 있다.

```java
MyUser[] users = {
        new MyUser("a", 30),
        new MyUser("b", 20),
        new MyUser("c", 10)
};

Arrays.sort(users);
```

정렬 결과는 나이 기준으로 다음과 같다.

```text
10 → 20 → 30
```

`Arrays.sort()`가 정렬 과정에서 각 객체의 `compareTo()`를 사용하기 때문이다.

### compareTo()의 반환값

`compareTo()`는 비교 결과로 음수, 0, 양수를 반환한다.

| 반환값 | 의미 |
|---|---|
| 음수 | `this`가 비교 대상보다 앞에 위치 |
| 0 | 정렬 기준상 두 객체가 같음 |
| 양수 | `this`가 비교 대상보다 뒤에 위치 |

주의할 점은 반드시 `-1`, `0`, `1`을 반환해야 하는 것은 아니라는 것이다.

음수, 0, 양수로 구분하면 된다.

또한 `0`은 정렬 기준상 같다는 뜻이지, 반드시 두 객체가 동일한 인스턴스라는 의미는 아니다.

### 오름차순과 내림차순

오름차순과 내림차순은 반환값 자체가 아니라, 어떤 경우에 음수 또는 양수를 반환하는지에 따라 결정된다.

오름차순:

```java
return Integer.compare(this.age, o.age);
```

내림차순:

```java
return Integer.compare(o.age, this.age);
```

`Integer.compare()`를 사용하면 정수값을 안전하게 비교할 수 있다.

`this.age - o.age`처럼 뺄셈으로 비교하면 정수 오버플로가 발생할 수 있으므로 `Integer.compare()`를 사용하는 것이 좋다.

---

## 6. Comparator란?

`Comparator`는 **객체 외부에서 별도의 정렬 기준을 정의하는 인터페이스**이다.

핵심 메서드는 다음과 같다.

```java
int compare(T o1, T o2);
```

`compare()`는 전달받은 두 객체 `o1`, `o2`를 비교한다.

### Comparator를 사용하는 이유

앞에서 `MyUser`의 기본 정렬 기준을 나이로 정의했다.

하지만 ID를 기준으로 정렬해야 하는 상황도 있을 수 있다.

그렇다고 매번 `MyUser`의 `compareTo()`를 수정하는 것은 좋지 않다.

이럴 때 별도의 `Comparator`를 만들면 된다.

```java
public class IdComparator implements Comparator<MyUser> {

    @Override
    public int compare(MyUser o1, MyUser o2) {
        return o1.getId().compareTo(o2.getId());
    }
}
```

이 코드는 회원의 ID를 기준으로 문자열 오름차순 정렬을 수행한다.

여기서 호출되는 `compareTo()`는 `MyUser`의 메서드가 아니라 `String`의 문자열 비교 메서드이다.

### Arrays.sort()와 Comparator

```java
Arrays.sort(users, new IdComparator());
```

이 코드를 실행하면 다음 순서로 동작한다.

1. `new IdComparator()`로 정렬 기준 객체를 생성한다.
2. `Arrays.sort()`에 배열과 정렬 기준 객체를 전달한다.
3. `Arrays.sort()`가 내부적으로 비교할 두 `MyUser` 객체를 선택한다.
4. `IdComparator.compare(o1, o2)`를 호출한다.
5. 반환된 비교 결과를 이용해 배열을 정렬한다.

즉, `new IdComparator()`는 비교 대상이 아니라 **비교 방법을 제공하는 객체**이다.

### Comparator의 reversed()

`Comparator`는 정렬 기준을 반대로 적용하는 `reversed()` 메서드를 제공한다.

```java
Arrays.sort(users, new IdComparator());            // ID 오름차순
Arrays.sort(users, new IdComparator().reversed()); // ID 내림차순
```

`reversed()`를 사용하면 Comparator의 비교 기준을 반대로 적용할 수 있다.

### Comparable과 Comparator 차이

| 구분 | Comparable | Comparator |
|---|---|---|
| 역할 | 객체의 기본 정렬 기준 | 별도의 정렬 기준 |
| 주요 메서드 | `compareTo()` | `compare()` |
| 비교 대상 | `this`와 `o` | `o1`과 `o2` |
| 구현 위치 | 정렬 대상 클래스 내부 | 별도 클래스 또는 객체 |
| 주요 용도 | 기본 정렬 | 상황에 따른 다양한 정렬 |

**Comparable은 객체 자신의 기본 정렬 기준이고, Comparator는 외부에서 제공하는 정렬 기준이다.**

---

## 7. List와 정렬

배열과 `List`는 정렬할 때 사용하는 메서드가 다르다.

### 배열 정렬

```java
Arrays.sort(users);
Arrays.sort(users, new IdComparator());
```

`Arrays.sort()`는 `Arrays` 클래스가 제공하는 정적 메서드이다.

### List 정렬

```java
List<MyUser> list = new LinkedList<>();

list.add(new MyUser("a", 30));
list.add(new MyUser("b", 20));
list.add(new MyUser("c", 10));
```

`List`는 `sort()` 메서드를 제공한다.

```java
list.sort(null);
```

`null`을 전달하면 별도의 Comparator 없이 객체의 기본 정렬 기준인 `Comparable.compareTo()`를 사용한다.

따라서 위 코드는 나이 오름차순으로 정렬된다.

다른 기준을 사용하고 싶다면 Comparator를 전달하면 된다.

```java
list.sort(new IdComparator());
```

이 경우에는 ID를 기준으로 정렬된다.

`List.sort()`는 `List` 인터페이스가 기본 구현을 제공하는 메서드이므로 `ArrayList`와 `LinkedList` 모두 사용할 수 있다.

단, 구현체에 따라 정렬 메서드의 내부 구현은 다를 수 있다.

---

## 8. Collection 인터페이스

### Collection이란?

`Collection` 인터페이스는 자바 컬렉션 프레임워크에서 여러 요소를 저장하고 관리하는 자료구조들이 공통으로 사용하는 인터페이스이다.

`List`, `Set`, `Queue` 등의 상위 인터페이스이다.

`Collection`은 다음과 같은 공통 기능을 정의한다.

| 메서드 | 역할 |
|---|---|
| `add()` | 요소 추가 |
| `remove()` | 요소 제거 |
| `contains()` | 특정 요소 포함 여부 확인 |
| `size()` | 요소 개수 반환 |
| `isEmpty()` | 비어 있는지 확인 |
| `clear()` | 모든 요소 제거 |
| `iterator()` | 요소를 순회할 Iterator 반환 |

일부 컬렉션은 변경이 불가능하거나 특정 연산을 지원하지 않을 수 있으므로, 모든 구현체에서 모든 변경 메서드가 성공하는 것은 아니다.

### Collection이 필요한 이유

#### 1. 일관성

다양한 자료구조에서 공통된 메서드를 사용할 수 있다.

예를 들어 `ArrayList`와 `HashSet`은 내부 구조가 다르지만 둘 다 다음 메서드를 사용할 수 있다.

```java
add()
remove()
contains()
size()
```

#### 2. 재사용성

`Collection` 타입을 이용하면 여러 자료구조를 처리하는 메서드를 공통으로 작성할 수 있다.

```java
public static void printAll(Collection<Integer> collection) {
    for (Integer value : collection) {
        System.out.println(value);
    }
}
```

이 메서드는 `ArrayList`, `LinkedList`, `HashSet` 등 다양한 컬렉션을 전달받을 수 있다.

```java
List<Integer> list = new ArrayList<>();
Set<Integer> set = new HashSet<>();

printAll(list);
printAll(set);
```

자료구조마다 별도의 출력 메서드를 작성할 필요가 없다.

#### 3. 확장성

새로운 컬렉션 구현체가 추가되더라도 `Collection`의 규약을 따른다면 기존에 작성한 공통 기능을 활용하기 쉽다.

#### 4. 다형성

상위 인터페이스인 `Collection`을 통해 서로 다른 구현체를 하나의 타입으로 다룰 수 있다.

```java
Collection<Integer> collection = new ArrayList<>();
```

```java
Collection<Integer> collection = new HashSet<>();
```

변수 타입은 동일하지만 실제 객체는 서로 다른 구현체가 될 수 있다.

이처럼 인터페이스를 활용하면 구현체에 대한 의존을 줄이고 유연한 코드를 작성할 수 있다.

---

## 9. 컬렉션 인터페이스의 상속 관계

자바 컬렉션 프레임워크의 대표적인 인터페이스 구조는 다음과 같다.

```text
Iterable
   │
   └── Collection
          │
          ├── List
          │     ├── ArrayList
          │     └── LinkedList
          │
          ├── Set
          │     ├── HashSet
          │     ├── LinkedHashSet
          │     └── TreeSet
          │
          └── Queue
                ├── PriorityQueue
                └── Deque
                      ├── ArrayDeque
                      └── LinkedList
```

위 구조는 대표적인 관계를 단순화한 것이다.

예를 들어 `LinkedList`는 `List`와 `Deque`의 기능을 모두 지원한다.

### Iterable과 Collection의 관계

`Collection`은 `Iterable`을 상속한다.

따라서 `Collection`을 구현하는 컬렉션들은 `iterator()`를 제공하며 향상된 for문으로 순회할 수 있다.

```java
Collection<Integer> collection = new ArrayList<>();

collection.add(10);
collection.add(20);

for (Integer value : collection) {
    System.out.println(value);
}
```

### Map은 왜 별도인가?

`Map`은 Key와 Value를 하나의 쌍으로 저장한다.

따라서 `Collection`을 상속하지 않으며, `Iterable`도 직접 상속하지 않는다.

하지만 Map에서 원하는 데이터를 꺼내 순회할 수 있다.

```java
Map<String, Integer> map = new HashMap<>();

map.put("A", 10);
map.put("B", 20);
```

Key 순회:

```java
for (String key : map.keySet()) {
    System.out.println(key);
}
```

Value 순회:

```java
for (Integer value : map.values()) {
    System.out.println(value);
}
```

Key와 Value를 함께 순회:

```java
for (Map.Entry<String, Integer> entry : map.entrySet()) {
    System.out.println(entry.getKey() + "=" + entry.getValue());
}
```

`keySet()`은 `Set`, `values()`는 `Collection`, `entrySet()`은 `Set`을 반환한다.

이들은 모두 `Iterable`을 구현하는 인터페이스 구조에 속하므로 향상된 for문을 사용할 수 있다.

---

## 10. 컬렉션 인터페이스별 특징

### List

순서가 있고 중복 요소를 허용하는 컬렉션이다.

- 인덱스를 이용해 요소에 접근할 수 있다.
- 대표적인 구현체는 `ArrayList`, `LinkedList`이다.

### Set

중복 요소를 허용하지 않는 컬렉션이다.

- 인덱스를 이용해 요소에 접근하는 구조가 아니다.
- 구현체에 따라 순서 유지 방식이 다르다.
- 대표적인 구현체는 `HashSet`, `LinkedHashSet`, `TreeSet`이다.

### Queue

요소를 처리하기 전에 보관하거나 순서대로 처리할 때 사용하는 컬렉션이다.

- 일반적인 Queue는 FIFO 방식으로 동작한다.
- `PriorityQueue`처럼 우선순위에 따라 요소를 꺼내는 구현체도 있다.
- 대표적인 구현체는 `ArrayDeque`, `LinkedList`, `PriorityQueue`이다.

### Deque

양쪽 끝에서 요소를 추가하거나 제거할 수 있는 인터페이스이다.

- Queue와 Stack의 기능을 모두 지원한다.
- 대표적인 구현체는 `ArrayDeque`, `LinkedList`이다.

### Map

Key와 Value를 쌍으로 저장하는 인터페이스이다.

- Key는 중복될 수 없다.
- Value는 중복될 수 있다.
- `Collection`을 상속하지 않는다.
- 대표적인 구현체는 `HashMap`, `LinkedHashMap`, `TreeMap`이다.

---

## 11. Collection과 Collections의 차이

두 이름은 비슷하지만 서로 다른 개념이다.

| 구분 | Collection | Collections |
|---|---|---|
| 종류 | 인터페이스 | 유틸리티 클래스 |
| 역할 | 컬렉션의 공통 기능 정의 | 컬렉션을 다루는 편의 기능 제공 |
| 대표 기능 | `add`, `remove`, `size` | `sort`, `shuffle`, `reverse`, `max`, `min` |

`Collection`은 자료구조들이 공통으로 따라야 하는 규약을 정의한다.

`Collections`는 이미 만들어진 컬렉션을 편리하게 조작하거나 처리하기 위한 메서드를 제공한다.

---

## 12. Collections 유틸리티 클래스

`Collections`는 컬렉션을 편리하게 다룰 수 있는 다양한 정적 메서드를 제공한다.

### sort()

리스트의 요소를 정렬한다.

```java
List<Integer> numbers = new ArrayList<>(List.of(30, 10, 20));

Collections.sort(numbers);

System.out.println(numbers); // [10, 20, 30]
```

기본적으로 요소의 `Comparable` 정렬 기준을 사용한다.

필요하면 `Comparator`를 전달할 수도 있다.

```java
Collections.sort(numbers, Comparator.reverseOrder());
```

### max(), min()

컬렉션에서 정렬 기준에 따른 최댓값과 최솟값을 반환한다.

```java
List<Integer> numbers = List.of(30, 10, 20);

System.out.println(Collections.max(numbers)); // 30
System.out.println(Collections.min(numbers)); // 10
```

### shuffle()

리스트의 요소를 무작위 순서로 섞는다.

```java
List<Integer> numbers = new ArrayList<>(List.of(1, 2, 3, 4, 5));

Collections.shuffle(numbers);
```

카드 게임에서 52장의 카드를 섞을 때 활용할 수 있다.

```java
Collections.shuffle(cards);
```

### reverse()

리스트에 현재 저장되어 있는 요소들의 순서를 뒤집는다.

```java
List<Integer> numbers = new ArrayList<>(List.of(30, 10, 20));

Collections.reverse(numbers);

System.out.println(numbers); // [20, 10, 30]
```

**주의:** `reverse()`는 정렬 기준을 반대로 적용하는 것이 아니라, 현재 요소들의 순서를 그대로 뒤집는 메서드이다.

내림차순 정렬을 원한다면 다음처럼 작성할 수 있다.

```java
numbers.sort(Comparator.reverseOrder());
```

또는 이미 오름차순으로 정렬된 리스트에 `reverse()`를 적용할 수도 있다.

---

## 13. 컬렉션 구현체의 내부 구조

| 인터페이스 | 구현체 | 내부 구조 |
|---|---|---|
| List | `ArrayList` | 배열 |
| List | `LinkedList` | 이중 연결 리스트 |
| Set | `HashSet` | 해시 테이블 |
| Set | `LinkedHashSet` | 해시 테이블과 연결 구조 |
| Set | `TreeSet` | 레드-블랙 트리 |
| Map | `HashMap` | 해시 테이블 |
| Map | `LinkedHashMap` | 해시 테이블과 연결 구조 |
| Map | `TreeMap` | 레드-블랙 트리 |
| Queue / Deque | `ArrayDeque` | 배열 기반의 원형 구조 |
| Queue / Deque | `LinkedList` | 이중 연결 리스트 |
| Queue | `PriorityQueue` | 힙 기반 우선순위 큐 |

각 구현체는 내부 구조가 다르므로 요소의 저장 방식, 순서 보장 여부, 시간 복잡도 등이 달라진다.

---

## 14. 컬렉션 선택 가이드

### List

순서가 중요하고 중복 요소를 허용해야 한다면 `List`를 사용한다.

- 일반적인 상황에서는 `ArrayList`를 우선 고려한다.
- 인덱스로 요소에 자주 접근한다면 `ArrayList`가 유리하다.
- `LinkedList`는 연결 리스트 구조가 필요한 특정 상황에서 고려할 수 있다.

`LinkedList`의 앞쪽 삽입·삭제는 효율적이지만, 요소 탐색과 메모리 사용 비용도 있으므로 무조건 `ArrayList`보다 빠른 것은 아니다.

### Set

중복을 허용하지 않는 데이터가 필요할 때 사용한다.

- 순서가 중요하지 않다면 `HashSet`
- 삽입 순서를 유지해야 한다면 `LinkedHashSet`
- 정렬된 순서가 필요하다면 `TreeSet`

### Map

Key를 이용해 Value를 관리할 때 사용한다.

- 순서가 중요하지 않다면 `HashMap`
- 삽입 순서를 유지해야 한다면 `LinkedHashMap`
- Key를 정렬된 순서로 관리해야 한다면 `TreeMap`

### Queue와 Deque

요소를 처리 순서에 따라 관리할 때 사용한다.

- 일반적인 Queue와 Stack 용도에서는 `ArrayDeque`를 우선 고려한다.
- 우선순위에 따라 요소를 처리해야 한다면 `PriorityQueue`를 사용한다.
- `LinkedList`도 Queue와 Deque로 사용할 수 있다.

`ArrayDeque`는 일반적인 Queue와 Stack 용도로 효율적인 선택이지만, 모든 상황에서 다른 구현체보다 무조건 빠른 것은 아니다.

---

## 15. 실무에서의 일반적인 선택 기준

처음 컬렉션을 선택할 때는 다음 구현체를 기준으로 생각하면 편리하다.

| 필요한 기능 | 우선 고려할 구현체 |
|---|---|
| 순서 있는 데이터 목록 | `ArrayList` |
| 중복 제거 | `HashSet` |
| Key를 통한 데이터 조회 | `HashMap` |
| FIFO 작업 처리 | `ArrayDeque` |
| LIFO 작업 처리 | `ArrayDeque` |
| 정렬된 데이터 관리 | `TreeSet`, `TreeMap` |
| 우선순위 기반 처리 | `PriorityQueue` |

다만 자료구조 선택은 실제 데이터의 크기, 접근 패턴, 정렬 필요 여부에 따라 달라질 수 있다.

---

## 16. 헷갈린 점 / 주의할 점

### Iterable과 Iterator

- `Iterable`은 Iterator를 제공하는 인터페이스이다.
- `Iterator`는 순회 위치를 관리하며 요소를 하나씩 반환한다.
- `hasNext()`는 다음 요소의 존재 여부만 확인한다.
- `next()`는 요소를 반환하고 순회 위치를 진행한다.
- 요소가 더 없을 때 `next()`를 호출하면 예외가 발생한다.
- `Iterable`을 대상으로 하는 향상된 for문은 내부적으로 Iterator를 사용한다.
- 배열도 향상된 for문을 사용할 수 있지만, 배열은 `Iterable`을 구현하지 않는다.
- 단순한 전체 순회는 향상된 for문을 사용하는 것이 편리하다.

### Comparable과 Comparator

- `Comparable`은 객체 자신의 기본 정렬 기준을 정의한다.
- `Comparator`는 객체 외부에서 별도의 정렬 기준을 정의한다.
- `compareTo()`는 `this`와 `o`를 비교한다.
- `compare()`는 `o1`과 `o2`를 비교한다.
- 반환값은 음수, 0, 양수로 구분한다.
- 음수는 첫 번째 비교 대상이 앞에, 양수는 뒤에 위치한다는 의미이다.
- `0`은 정렬 기준상 같다는 의미이다.
- `Arrays.sort(array)`는 객체의 기본 정렬 기준을 사용한다.
- `Arrays.sort(array, comparator)`는 전달한 Comparator를 사용한다.
- `list.sort(null)`은 기본 정렬 기준을 사용한다.
- `list.sort(comparator)`는 지정한 Comparator를 사용한다.

### Collection

- `Collection`은 `List`, `Set`, `Queue`의 상위 인터페이스이다.
- `Collection`은 `Iterable`을 상속한다.
- `Map`은 `Collection`을 상속하지 않는다.
- `Map`은 `keySet()`, `values()`, `entrySet()`을 통해 순회할 수 있다.
- `Collection`을 사용하면 다양한 구현체를 공통 타입으로 다룰 수 있다.
- 인터페이스를 사용하면 자료구조별 공통 기능을 재사용하기 쉽다.

### Collections

- `Collection`은 인터페이스이고 `Collections`는 유틸리티 클래스이다.
- `Collections.sort()`는 리스트를 정렬한다.
- `Collections.shuffle()`은 리스트의 순서를 무작위로 섞는다.
- `Collections.reverse()`는 현재 리스트의 순서를 뒤집는다.
- `Collections.max()`와 `min()`은 정렬 기준에 따른 최대·최소 요소를 반환한다.
- `reverse()`와 내림차순 정렬은 같은 개념이 아니다.

---

## 17. 오늘의 결론

- 자바 컬렉션 프레임워크는 여러 자료구조를 공통 인터페이스로 다룰 수 있도록 설계되어 있다.
- `Iterable`은 순회 가능한 객체를 표현하고 `Iterator`를 제공한다.
- `Iterator`는 `hasNext()`와 `next()`로 요소를 하나씩 순회한다.
- 향상된 for문을 사용하면 Iterator를 직접 다루지 않고도 간단하게 순회할 수 있다.
- `Comparable`은 객체의 기본 정렬 기준을 정의한다.
- `Comparator`는 상황에 따라 별도의 정렬 기준을 제공한다.
- `Collection`은 `List`, `Set`, `Queue` 등이 공유하는 기본 메서드를 정의한다.
- `Map`은 `Collection`과 별개이지만 Key, Value, Entry를 통해 순회할 수 있다.
- `Collections`는 정렬, 섞기, 순서 뒤집기 등 편리한 유틸리티 기능을 제공한다.
- 자료구조를 선택할 때는 저장 순서, 중복 허용 여부, 검색 방식, 시간 복잡도를 고려해야 한다.