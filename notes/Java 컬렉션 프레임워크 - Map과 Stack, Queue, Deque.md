# Java 컬렉션 프레임워크 - Map과 Stack, Queue, Deque

## 1. 한 줄 요약

- **Map**은 Key와 Value를 하나의 쌍으로 저장하고, Key를 이용해 Value를 조회하는 자료구조이다.
- **Stack**은 마지막에 넣은 데이터를 먼저 꺼내는 LIFO 구조이다.
- **Queue**는 먼저 넣은 데이터를 먼저 꺼내는 FIFO 구조이다.
- **Deque**는 양쪽 끝에서 데이터를 추가하고 제거할 수 있어 Stack과 Queue의 기능을 모두 수행할 수 있다.

---

## 2. Map 자료구조

### Map이란?

`Map`은 데이터를 **Key(키)와 Value(값)의 쌍**으로 저장하는 자료구조이다.

주요 특징은 다음과 같다.

- Key는 중복될 수 없다.
- Value는 중복될 수 있다.
- Key를 이용해 연결된 Value를 조회할 수 있다.
- 동일한 Key로 다시 저장하면 기존 Value가 새로운 Value로 변경된다.
- `Map` 인터페이스 자체는 저장 순서를 보장하지 않는다.
- 구현체에 따라 순서 유지 방식과 성능이 달라진다.

```java
Map<String, Integer> map = new HashMap<>();

map.put("Java", 10000);
map.put("Spring", 20000);
map.put("JPA", 30000);
```

저장되는 데이터는 다음과 같다.

| Key | Value |
|---|---|
| Java | 10000 |
| Spring | 20000 |
| JPA | 30000 |

### Map의 주요 구현체

| 구현체 | 특징 | 주요 연산 시간 복잡도 |
|---|---|---|
| `HashMap` | 해시 기반, 순서 보장 없음 | 평균 O(1) |
| `LinkedHashMap` | 기본적으로 삽입 순서 유지 | 평균 O(1) |
| `TreeMap` | Key를 정렬된 순서로 관리 | O(log n) |

#### HashMap

`HashMap`은 Key의 `hashCode()`와 `equals()`를 활용해 데이터를 저장하고 조회한다.

- Key를 기준으로 Value를 빠르게 조회할 수 있다.
- 삽입, 삭제, 조회는 일반적으로 평균 O(1)이다.
- 저장된 데이터의 순회를 원하는 순서로 보장하지 않는다.

#### LinkedHashMap

`LinkedHashMap`은 해시 구조와 연결 구조를 함께 활용한다.

- 기본적으로 데이터의 삽입 순서를 유지한다.
- 설정에 따라 접근 순서를 유지하도록 만들 수도 있다.
- 순서 관리를 위한 추가 비용이 발생할 수 있다.

#### TreeMap

`TreeMap`은 레드-블랙 트리를 기반으로 한다.

- Key를 자연 순서 또는 `Comparator` 기준으로 정렬한다.
- 조회, 삽입, 삭제의 시간 복잡도는 O(log n)이다.
- Key의 정렬 순서가 필요할 때 사용한다.

---

## 3. Map과 Set의 관계

`Set`은 중복되지 않는 요소의 집합이고, `Map`은 중복되지 않는 Key와 해당 Value를 연결하는 자료구조이다.

두 자료구조는 개념적으로 다르지만, 해시 기반 구현 등에서 공통된 원리를 사용한다.

| Set | 대응하는 Map |
|---|---|
| `HashSet` | `HashMap` |
| `LinkedHashSet` | `LinkedHashMap` |
| `TreeSet` | `TreeMap` |

실제로 자바의 `HashSet`은 내부적으로 `HashMap`을 활용한다.

`HashSet`은 저장할 요소를 `HashMap`의 Key로 사용하고, Value에는 공통된 더미 객체를 사용한다.

따라서 `HashSet`은 `HashMap`의 Key 중복 방지 기능을 이용해 중복 없는 집합을 구현할 수 있다.

**주의:** `Map`에서 Value를 단순히 비워두면 `Set`이 되는 것은 아니다. `HashSet`은 내부 구현에서 `HashMap`을 활용하는 것이다.

---

## 4. HashMap의 동작 원리

`HashMap`은 Key를 이용해 데이터를 저장하고 조회한다.

```java
map.put("Java", 10000);
```

개념적인 처리 과정은 다음과 같다.

1. `"Java"` Key의 `hashCode()`를 이용해 해시값을 구한다.
2. 해시값을 이용해 데이터를 저장할 위치를 결정한다.
3. Key와 Value를 함께 저장한다.
4. 조회할 때도 Key를 이용해 저장된 데이터를 찾는다.
5. 해시 충돌 등이 발생하면 `equals()`를 이용해 Key가 같은지 확인한다.

### Entry란?

Map에서는 Key와 Value를 하나의 쌍으로 다룰 수 있는데, 이를 `Entry`라고 한다.

```java
Map.Entry<String, Integer> entry;
```

`Entry`는 다음 메서드를 제공한다.

- `getKey()` : 해당 Entry의 Key 반환
- `getValue()` : 해당 Entry의 Value 반환

### Key와 equals(), hashCode()

Map의 Key로 사용하는 객체는 기본적으로 `Object`에서 상속받은 `equals()`와 `hashCode()`를 사용할 수 있다.

하지만 **객체의 필드 값을 기준으로 논리적인 동등성을 판단하려면** 두 메서드를 올바르게 재정의해야 한다.

특히 `equals()`가 같은 두 객체는 반드시 같은 `hashCode()`를 반환해야 한다.

또한 Key를 저장한 이후에는 해시 코드나 동등성 판단에 사용하는 필드 값이 변경되지 않는 것이 안전하다.

예를 들어 회원 ID를 Key로 저장했다면 다음과 같이 조회할 수 있다.

```java
Map<String, Member> memberMap = new HashMap<>();

memberMap.put(member.getId(), member);

Member findMember = memberMap.get("id1");
```

`HashMap`이 Key를 이용해 회원 객체를 찾아주므로 직접 반복문을 돌릴 필요가 없다.

---

## 5. Map의 주요 메서드

| 메서드 | 역할 |
|---|---|
| `put(key, value)` | Key와 Value 저장 |
| `get(key)` | Key에 해당하는 Value 조회 |
| `remove(key)` | Key와 연결된 데이터 삭제 |
| `containsKey(key)` | Key 존재 여부 확인 |
| `containsValue(value)` | Value 존재 여부 확인 |
| `size()` | 저장된 Entry 개수 |
| `isEmpty()` | Map이 비어 있는지 확인 |
| `keySet()` | 모든 Key를 Set으로 반환 |
| `values()` | 모든 Value를 Collection으로 반환 |
| `entrySet()` | 모든 Key-Value 쌍을 Set으로 반환 |
| `getOrDefault(key, defaultValue)` | Key가 없으면 기본값 반환 |

### get()

```java
Integer price = map.get("Java");
```

- Key가 존재하면 연결된 Value를 반환한다.
- Key가 존재하지 않으면 `null`을 반환한다.

주의할 점은 Key가 존재해도 Value 자체가 `null`이면 `get()`은 `null`을 반환한다는 것이다.

Key의 존재 여부를 구분해야 한다면 `containsKey()`를 사용할 수 있다.

### getOrDefault()

```java
Map<String, Integer> countMap = new HashMap<>();

int count = countMap.getOrDefault("apple", 0);
```

- `"apple"`이라는 Key가 있으면 기존 Value를 반환한다.
- 해당 Key가 없으면 기본값인 `0`을 반환한다.

단, Key가 존재하고 Value가 `null`이라면 기본값이 아니라 `null`을 반환한다.

단어 등장 횟수를 계산할 때 자주 사용한다.

```java
String text = "orange banana apple apple banana apple";
String[] words = text.split(" ");

Map<String, Integer> countMap = new HashMap<>();

for (String word : words) {
    countMap.put(word, countMap.getOrDefault(word, 0) + 1);
}

System.out.println(countMap);
```

결과적으로 저장되는 값은 다음과 같다.

```text
orange = 1
banana = 2
apple = 3
```

`HashMap`의 출력 순서는 달라질 수 있다.

### Map.of()

```java
Map<String, Integer> map =
        Map.of("A", 1, "B", 2, "C", 3);
```

`Map.of()`를 사용하면 여러 데이터를 한 번에 저장한 Map을 만들 수 있다.

하지만 `Map.of()`는 `HashMap`을 생성하는 것이 아니라 수정할 수 없는 Map을 생성한다.

따라서 생성 이후 `put()`이나 `remove()`로 변경하려고 하면 `UnsupportedOperationException`이 발생한다.

수정 가능한 `HashMap`이 필요하다면 다음과 같이 작성한다.

```java
Map<String, Integer> map =
        new HashMap<>(Map.of("A", 1, "B", 2, "C", 3));

map.put("D", 4);
```

---

## 6. Map 순회 방법

Map은 필요한 데이터에 따라 순회 방법을 선택할 수 있다.

### keySet() - Key만 꺼내기

```java
for (String key : map.keySet()) {
    System.out.println(key);
}
```

`keySet()`은 모든 Key를 `Set` 형태로 반환한다.

Key를 이용해 Value를 조회할 수도 있다.

```java
for (String key : map.keySet()) {
    System.out.println(key + " = " + map.get(key));
}
```

### values() - Value만 꺼내기

```java
for (Integer value : map.values()) {
    System.out.println(value);
}
```

`values()`는 모든 Value를 꺼낼 때 사용한다.

Value가 `Member` 객체라면 다음처럼 객체 안의 필드에도 접근할 수 있다.

```java
for (Member member : memberMap.values()) {
    System.out.println(member.getName());
}
```

`values()`로 꺼낸 것은 회원 객체이고, `getName()`은 그 객체의 필드를 조회하는 메서드이다.

### entrySet() - Key와 Value 함께 꺼내기

```java
for (Map.Entry<String, Integer> entry : map.entrySet()) {
    System.out.println(
            entry.getKey() + " = " + entry.getValue()
    );
}
```

Key와 Value를 모두 사용해야 할 때 적합하다.

**정리하면 다음과 같다.**

| 필요한 데이터 | 추천 방법 |
|---|---|
| Key만 필요 | `keySet()` |
| Value만 필요 | `values()` |
| Key와 Value 모두 필요 | `entrySet()` |
| 특정 Key에 연결된 Value 조회 | `get(key)` |

Key와 Value를 모두 사용하는 상황에서는 `entrySet()`이 일반적으로 더 직접적인 방법이다.

---

## 7. Stack 자료구조

### LIFO - 후입선출

Stack은 **Last In First Out(LIFO)** 구조를 사용한다.

즉, 마지막에 넣은 데이터가 가장 먼저 나온다.

```text
데이터 삽입 순서

A → B → C

데이터 제거 순서

C → B → A
```

접시를 차곡차곡 쌓아두고 맨 위의 접시부터 꺼내는 모습을 생각하면 이해하기 쉽다.

### Stack의 주요 연산

| 연산 | 역할 |
|---|---|
| `push()` | 맨 위에 데이터 추가 |
| `pop()` | 맨 위의 데이터를 꺼내고 제거 |
| `peek()` | 맨 위의 데이터를 제거하지 않고 조회 |

자바에는 `Stack` 클래스가 있지만, 일반적으로는 `Deque` 인터페이스와 `ArrayDeque` 구현체를 사용하는 것이 권장된다.

```java
Deque<Integer> stack = new ArrayDeque<>();

stack.push(10);
stack.push(20);
stack.push(30);

System.out.println(stack.pop());  // 30
System.out.println(stack.pop());  // 20
System.out.println(stack.peek()); // 10
```

`pop()`과 `peek()`은 비어 있는 Deque에서 호출하면 `NoSuchElementException`이 발생한다.

### Stack 활용 예시

- 실행 취소(Undo)
- 괄호 검사
- 함수 호출 관리
- DFS(깊이 우선 탐색)

---

## 8. Queue 자료구조

### FIFO - 선입선출

Queue는 **First In First Out(FIFO)** 구조를 사용한다.

즉, 먼저 넣은 데이터가 가장 먼저 나온다.

```text
데이터 삽입 순서

A → B → C

데이터 제거 순서

A → B → C
```

먼저 줄을 선 사람이 먼저 처리되는 대기열과 비슷하다.

### Queue의 주요 특징

- `Queue`는 `Collection` 인터페이스의 하위 인터페이스이다.
- 대표적인 구현체로 `ArrayDeque`, `LinkedList` 등이 있다.
- 일반적인 FIFO Queue에서는 먼저 저장한 요소부터 꺼낸다.

### Queue의 주요 메서드

| 메서드 | 역할 | Queue가 비었을 때 |
|---|---|---|
| `offer()` | 요소 추가 | 구현체·용량 제한에 따라 실패 시 `false` |
| `poll()` | 첫 번째 요소를 꺼내고 제거 | `null` 반환 |
| `peek()` | 첫 번째 요소를 제거하지 않고 조회 | `null` 반환 |
| `remove()` | 첫 번째 요소를 꺼내고 제거 | 예외 발생 |
| `element()` | 첫 번째 요소 조회 | 예외 발생 |

### Queue 사용 예제

```java
Queue<String> queue = new ArrayDeque<>();

queue.offer("작업1");
queue.offer("작업2");
queue.offer("작업3");

System.out.println(queue.poll()); // 작업1
System.out.println(queue.poll()); // 작업2
System.out.println(queue.peek()); // 작업3
```

`poll()`은 요소를 제거하지만, `peek()`은 제거하지 않는다.

### Queue를 이용한 작업 처리

```java
Queue<String> tasks = new ArrayDeque<>();

tasks.offer("압축");
tasks.offer("백업");
tasks.offer("정리");

while (!tasks.isEmpty()) {
    String task = tasks.poll();
    System.out.println(task + " 작업 실행");
}
```

먼저 등록된 작업부터 차례대로 실행된다.

#### 작업이 없는 경우

```java
public void processNextTask() {
    Task task = tasks.poll();

    if (task != null) {
        task.execute();
    }
}
```

`poll()`은 Queue가 비어 있으면 `null`을 반환한다.

따라서 작업이 없을 때 `task.execute()`를 호출하면 `NullPointerException`이 발생할 수 있다.

`if (task != null)`은 이런 오류를 방지하기 위한 조건문이다.

반복문에서 작업 개수를 확인하더라도, 메서드가 다른 곳에서 직접 호출될 수 있으므로 메서드 내부에서 확인하는 것이 안전하다.

---

## 9. Deque 자료구조

### Deque란?

Deque는 **Double Ended Queue**의 줄임말이다.

이름처럼 양쪽 끝에서 데이터를 추가하거나 제거할 수 있다.

일반적인 Queue보다 유연하게 사용할 수 있으며, Stack과 Queue의 기능을 모두 지원한다.

```text
        Deque

앞쪽                 뒤쪽
 ↓                    ↓
[A] ←→ [B] ←→ [C]
 ↑                    ↑

양쪽에서 추가 및 제거 가능
```

### Deque의 주요 구현체

- `ArrayDeque`
- `LinkedList`

일반적인 Stack이나 Queue 용도로는 `ArrayDeque`를 우선 고려하면 좋다.

`ArrayDeque`는 배열 기반으로 동작하며, 양 끝에서의 삽입과 제거가 효율적이다.

`LinkedList`는 연결 리스트 기반으로 동작한다.

**주의:** `ArrayDeque`가 모든 상황에서 `LinkedList`보다 무조건 빠른 것은 아니다. 다만 일반적인 Stack·Queue 용도에서는 성능과 메모리 사용 측면에서 유리한 경우가 많다.

### Deque의 주요 메서드

| 메서드 | 역할 |
|---|---|
| `offerFirst()` | 앞쪽에 요소 추가 |
| `offerLast()` | 뒤쪽에 요소 추가 |
| `pollFirst()` | 앞쪽 요소 제거 및 반환 |
| `pollLast()` | 뒤쪽 요소 제거 및 반환 |
| `peekFirst()` | 앞쪽 요소 조회 |
| `peekLast()` | 뒤쪽 요소 조회 |

### Deque 사용 예제

```java
Deque<Integer> deque = new ArrayDeque<>();

deque.offerFirst(10);
deque.offerLast(20);
deque.offerLast(30);

System.out.println(deque.pollFirst()); // 10
System.out.println(deque.pollLast());  // 30
System.out.println(deque.peekFirst()); // 20
```

### Deque를 Stack으로 사용

```java
Deque<Integer> stack = new ArrayDeque<>();

stack.push(10);
stack.push(20);

System.out.println(stack.pop()); // 20
```

### Deque를 Queue로 사용

```java
Deque<Integer> queue = new ArrayDeque<>();

queue.offer(10);
queue.offer(20);

System.out.println(queue.poll()); // 10
```

같은 `ArrayDeque` 구현체를 사용하더라도 호출하는 메서드에 따라 Stack 또는 Queue처럼 활용할 수 있다.

---

## 10. Stack, Queue, Deque 비교

| 구분 | Stack | Queue | Deque |
|---|---|---|---|
| 처리 방식 | LIFO | FIFO | 양방향 |
| 추가 위치 | 맨 위 | 일반적으로 뒤쪽 | 앞쪽과 뒤쪽 |
| 제거 위치 | 맨 위 | 일반적으로 앞쪽 | 앞쪽과 뒤쪽 |
| 대표 연산 | `push`, `pop` | `offer`, `poll` | `offerFirst`, `pollLast` 등 |
| 추천 구현 | `ArrayDeque` | `ArrayDeque` | `ArrayDeque` |

Stack과 Queue는 데이터를 처리하는 순서에 대한 개념이고, `Deque`는 두 방식 모두 지원할 수 있는 인터페이스이다.

---

## 11. 헷갈린 점 / 주의할 점

### Map

- `Map`은 Key와 Value를 하나의 쌍으로 저장한다.
- Key는 중복될 수 없지만 Value는 중복될 수 있다.
- `HashMap`은 순서를 보장하지 않는다.
- `LinkedHashMap`은 기본적으로 삽입 순서를 유지한다.
- `TreeMap`은 Key를 정렬된 순서로 관리한다.
- `get(key)`는 Key가 존재하지 않으면 `null`을 반환한다.
- `getOrDefault(key, 0)`은 Key가 없을 때 기본값 `0`을 반환한다.
- `keySet()`은 Key를, `values()`는 Value를, `entrySet()`은 Key-Value 쌍을 꺼낸다.
- Value가 객체라면 해당 객체의 필드에도 접근할 수 있다.
- Key로 직접 조회할 수 있다면 불필요한 반복문을 작성하지 않아도 된다.
- `Map.of()`로 생성한 Map은 수정할 수 없다.
- 사용자 정의 객체를 Key로 사용할 때 논리적 동등성을 판단하려면 `equals()`와 `hashCode()`를 올바르게 구현해야 한다.

### Stack

- Stack은 LIFO 구조이다.
- 마지막에 넣은 데이터가 가장 먼저 나온다.
- `push()`는 추가, `pop()`은 제거 및 반환, `peek()`은 조회를 담당한다.
- 자바에서는 기존 `Stack` 클래스보다 `ArrayDeque`를 사용하는 것이 일반적으로 권장된다.

### Queue

- Queue는 FIFO 구조이다.
- 먼저 넣은 데이터가 먼저 나온다.
- `offer()`는 추가, `poll()`은 제거 및 반환, `peek()`은 조회를 담당한다.
- `poll()`과 `peek()`은 비어 있는 Queue에서 `null`을 반환한다.
- `remove()`와 `element()`는 비어 있을 때 예외를 발생시킨다.
- `null`을 반환할 수 있는 메서드의 결과를 사용할 때는 필요한 경우 null 검사를 해야 한다.

### Deque

- Deque는 양쪽 끝에서 요소를 추가하고 제거할 수 있다.
- Stack과 Queue의 기능을 모두 지원한다.
- 대표적인 구현체는 `ArrayDeque`와 `LinkedList`이다.
- 일반적인 Stack·Queue 용도에서는 `ArrayDeque`를 우선 고려한다.

---

## 12. 오늘의 결론

- `Map`은 Key를 이용해 Value를 효율적으로 조회하는 자료구조이다.
- Map의 구현체에 따라 순서 유지 방식과 시간 복잡도가 달라진다.
- Key와 Value가 모두 필요하면 `entrySet()`을 사용하는 것이 편리하다.
- `getOrDefault()`는 존재하지 않는 Key에 대한 기본값을 지정할 수 있다.
- Stack은 LIFO, Queue는 FIFO 방식으로 데이터를 처리한다.
- Deque는 양방향으로 데이터를 추가하고 제거할 수 있다.
- 자바에서는 `ArrayDeque`를 Stack과 Queue 구현에 활용할 수 있다.
- 자료구조마다 이미 제공하는 기능이 있으므로, 직접 반복문이나 조건문을 작성하기 전에 적절한 메서드가 있는지 확인하는 것이 좋다.