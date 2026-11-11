# LinkedList와 노드 연결 구조

## 1. 한 줄 요약

LinkedList는 배열처럼 데이터를 연속된 공간에 저장하지 않고, 노드들이 다음 노드를 참조하며 연결되는 자료구조이다.

## 2. 왜 필요한가?

ArrayList는 내부에 배열을 사용하기 때문에 인덱스 조회가 빠르다.

하지만 배열의 앞이나 중간에 데이터를 추가/삭제하면 기존 데이터를 이동해야 하므로 성능이 좋지 않다.

LinkedList는 노드를 연결하는 방식으로 데이터를 관리해서, 특히 앞쪽 추가/삭제에서 배열보다 유리할 수 있다.

## 3. 배열 리스트의 단점

ArrayList는 내부에 배열을 사용한다.

이로 인해 다음 단점이 있다.

- 배열의 크기를 미리 확보해야 하므로 사용하지 않는 공간이 낭비될 수 있다.
- 배열의 앞이나 중간에 데이터를 추가하면 기존 데이터를 오른쪽으로 이동해야 한다.
- 배열의 앞이나 중간에서 데이터를 삭제하면 빈 공간을 채우기 위해 기존 데이터를 왼쪽으로 이동해야 한다.
- 중간 추가/삭제가 많으면 데이터 이동 비용이 커진다.

## 4. 노드와 연결

LinkedList는 노드를 만들고, 노드들이 서로를 참조하도록 연결한다.

기본 노드 구조는 다음과 같다.

```java
public class Node {
    Object item;
    Node next;

    public Node(Object item) {
        this.item = item;
    }
}
```

`Node`는 두 가지 정보를 가진다.

```text
item = 저장할 데이터
next = 다음 노드를 가리키는 참조값
```

예를 들어 `A -> B -> C` 구조는 다음처럼 연결된다.

```text
first
 ↓
[A | next] -> [B | next] -> [C | null]
```

마지막 노드의 `next`는 더 이상 다음 노드가 없으므로 `null`이다.

## 5. 노드 직접 연결하기

```java
public class NodeMain {

    public static void main(String[] args) {
        Node first = new Node("A");
        first.next = new Node("B");
        first.next.next = new Node("C");

        Node x = first;

        while (x != null) {
            System.out.println(x.item);
            x = x.next;
        }
    }
}
```

연결 흐름은 다음과 같다.

```java
Node first = new Node("A");
```

첫 번째 노드를 만들고 `first`가 이 노드를 참조한다.

```java
first.next = new Node("B");
```

첫 번째 노드의 `next`가 두 번째 노드를 참조한다.

```java
first.next.next = new Node("C");
```

두 번째 노드의 `next`가 세 번째 노드를 참조한다.

정리하면:

```text
first = 첫 번째 노드
first.next = 두 번째 노드
first.next.next = 세 번째 노드
```

## 6. 연결된 노드 순회

연결 리스트는 첫 번째 노드부터 `next`를 따라가며 순회한다.

```java
Node x = first;

while (x != null) {
    System.out.println(x.item);
    x = x.next;
}
```

실행 흐름은 다음과 같다.

```text
x = A 노드
A 출력
x = A.next

x = B 노드
B 출력
x = B.next

x = C 노드
C 출력
x = C.next

x = null
반복 종료
```

연결 리스트는 배열처럼 인덱스로 한 번에 접근할 수 없다.

원하는 위치까지 `next`를 따라가야 한다.

## 7. Node의 toString()

노드의 연결 상태를 보기 좋게 출력하려면 `toString()`을 재정의할 수 있다.

```java
@Override
public String toString() {
    StringBuilder sb = new StringBuilder();

    Node x = this;

    sb.append("[");

    while (x != null) {
        sb.append(x.item);

        if (x.next != null) {
            sb.append("->");
        }

        x = x.next;
    }

    sb.append("]");

    return sb.toString();
}
```

이렇게 하면 연결된 노드를 다음처럼 출력할 수 있다.

```text
[A->B->C]
```

반복문 안에서 문자열을 계속 더하므로 `StringBuilder`를 사용하는 것이 좋다.

## 8. 직접 구현하는 연결 리스트

기본 필드는 다음과 같다.

```java
public class MyLinkedListV1 {

    private Node first;
    private int size;
}
```

```text
first = 첫 번째 노드를 가리키는 참조값
size = 리스트에 저장된 데이터 개수
```

### 마지막에 추가

```java
public void add(Object e) {
    Node newNode = new Node(e);

    if (first == null) {
        first = newNode;
    } else {
        Node lastNode = getLastNode();
        lastNode.next = newNode;
    }

    size++;
}
```

노드가 하나도 없으면 새 노드를 `first`로 지정한다.

이미 노드가 있다면 마지막 노드를 찾고, 그 마지막 노드의 `next`에 새 노드를 연결한다.

```java
private Node getLastNode() {
    Node x = first;

    while (x.next != null) {
        x = x.next;
    }

    return x;
}
```

이 구현에서는 마지막 노드를 찾기 위해 처음부터 순회해야 한다.

따라서 마지막 추가는 `O(n)`이다.

### 인덱스로 노드 찾기

```java
private Node getNode(int index) {
    Node x = first;

    for (int i = 0; i < index; i++) {
        x = x.next;
    }

    return x;
}
```

연결 리스트는 배열처럼 인덱스로 바로 접근할 수 없다.

특정 위치의 노드를 찾으려면 첫 번째 노드부터 차례대로 이동해야 한다.

따라서 인덱스 조회는 `O(n)`이다.

### 조회

```java
public Object get(int index) {
    Node node = getNode(index);
    return node.item;
}
```

### 변경

```java
public Object set(int index, Object element) {
    Node x = getNode(index);
    Object oldValue = x.item;

    x.item = element;

    return oldValue;
}
```

### 검색

```java
public int indexOf(Object o) {
    int index = 0;

    for (Node x = first; x != null; x = x.next) {
        if (o.equals(x.item)) {
            return index;
        }

        index++;
    }

    return -1;
}
```

검색은 모든 노드를 순회할 수 있으므로 `O(n)`이다.

## 9. 연결 리스트와 Big-O

직접 구현한 단방향 연결 리스트 기준 성능은 다음과 같다.

| 기능 | 성능 | 이유 |
|---|---|---|
| 인덱스 조회 | `O(n)` | 첫 노드부터 `next`를 따라가야 함 |
| 검색 | `O(n)` | 모든 노드를 순회할 수 있음 |
| 마지막 추가 | `O(n)` | 마지막 노드를 찾아야 함 |
| 값 변경 | `O(n)` | 해당 인덱스의 노드를 찾아야 함 |

배열 리스트는 인덱스 조회가 `O(1)`이지만, 연결 리스트는 인덱스 조회가 `O(n)`이다.

## 10. 특정 위치에 추가하기

특정 위치에 데이터를 추가하려면 새 노드를 만들고, 앞뒤 노드의 연결을 바꾼다.

```java
public void add(int index, Object e) {
    Node newNode = new Node(e);

    if (index == 0) {
        newNode.next = first;
        first = newNode;
    } else {
        Node prev = getNode(index - 1);
        newNode.next = prev.next;
        prev.next = newNode;
    }

    size++;
}
```

### 첫 위치에 추가

첫 위치에 추가할 때는 `first`만 바꾸면 된다.

```text
newNode.next = first
first = newNode
```

따라서 앞에 추가하는 작업 자체는 `O(1)`이다.

### 중간 위치에 추가

중간 위치에 추가하려면 먼저 이전 노드를 찾아야 한다.

```java
Node prev = getNode(index - 1);
```

이전 노드를 찾는 데 `O(n)`이 걸리고, 연결을 바꾸는 작업은 `O(1)`이다.

따라서 중간 추가는 `O(n)`이다.

## 11. 특정 위치 삭제하기

```java
public Object remove(int index) {
    Node removeNode = getNode(index);
    Object removedItem = removeNode.item;

    if (index == 0) {
        first = removeNode.next;
    } else {
        Node prev = getNode(index - 1);
        prev.next = removeNode.next;
    }

    removeNode.item = null;
    removeNode.next = null;
    size--;

    return removedItem;
}
```

첫 번째 노드를 삭제할 때는 `first`를 다음 노드로 바꾸면 된다.

```text
first = removeNode.next
```

중간 노드를 삭제할 때는 이전 노드의 `next`가 삭제할 노드의 다음 노드를 가리키게 한다.

```text
prev.next = removeNode.next
```

삭제한 노드의 `item`과 `next`를 `null`로 바꾸는 이유는 더 이상 사용하지 않는 객체 참조를 제거해 GC 대상이 될 수 있게 하기 위해서이다.

## 12. ArrayList와 LinkedList 성능 비교

직접 만든 배열 리스트와 단방향 연결 리스트 기준 비교는 다음과 같다.

| 기능 | 배열 리스트 | 연결 리스트 |
|---|---|---|
| 인덱스 조회 | `O(1)` | `O(n)` |
| 검색 | `O(n)` | `O(n)` |
| 앞에 추가/삭제 | `O(n)` | `O(1)` |
| 뒤에 추가/삭제 | `O(1)` | `O(n)` |
| 평균 추가/삭제 | `O(n)` | `O(n)` |

배열 리스트는 인덱스로 위치를 빠르게 찾을 수 있지만, 추가/삭제 후 데이터를 이동해야 한다.

연결 리스트는 특정 위치를 찾는 것은 느리지만, 위치를 찾은 뒤에는 노드의 참조만 바꾸면 된다.

앞에 추가/삭제가 많은 경우에는 연결 리스트가 유리할 수 있다.

반대로 인덱스 조회가 많거나 마지막 추가가 많은 경우에는 배열 리스트가 유리할 수 있다.

## 13. 헷갈린 점 / 주의할 점

- LinkedList는 노드를 연결해서 데이터를 저장한다.
- 각 노드는 데이터와 다음 노드의 참조값을 가진다.
- 첫 번째 노드를 알아야 전체 노드를 순회할 수 있다.
- 마지막 노드의 `next`는 `null`이다.
- 연결 리스트는 배열처럼 인덱스로 한 번에 접근할 수 없다.
- 인덱스 조회는 첫 노드부터 이동해야 하므로 `O(n)`이다.
- 직접 만든 단방향 연결 리스트에서는 마지막 추가도 마지막 노드를 찾아야 하므로 `O(n)`이다.
- 앞에 추가/삭제는 `first` 참조만 바꾸면 되므로 `O(1)`이다.
- 중간 추가/삭제는 위치를 찾는 데 `O(n)`이 걸린다.
- 삭제한 노드의 참조를 끊으면 GC에 도움이 된다.
- 실제 Java의 `LinkedList`는 이 예제보다 더 복잡한 구조를 가진다.

## 14. 오늘의 결론

- 배열 리스트는 인덱스 조회가 빠르지만 중간 추가/삭제가 느리다.
- 연결 리스트는 노드를 참조로 연결해 데이터를 저장한다.
- 연결 리스트는 인덱스 조회가 느리지만, 앞쪽 추가/삭제는 빠르다.
- 연결 리스트에서 특정 위치를 찾으려면 첫 노드부터 순회해야 한다.
- 직접 구현한 단방향 연결 리스트는 마지막 노드를 따로 관리하지 않으므로 마지막 추가도 `O(n)`이다.