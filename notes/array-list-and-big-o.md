# 배열 성능과 ArrayList 직접 구현

## 1. 한 줄 요약

배열은 인덱스로 빠르게 조회할 수 있지만 크기 변경과 중간 추가/삭제가 불편하며,
ArrayList는 배열을 내부에서 사용해 크기를 동적으로 관리하는 리스트 자료구조이다.

## 2. 왜 필요한가?

- 배열은 인덱스를 사용하면 원하는 위치의 데이터를 `O(1)`로 빠르게 조회할 수 있다.
- 하지만 배열은 한 번 생성하면 길이를 바꿀 수 없고, 중간에 데이터를 추가하거나 삭제하려면 기존 데이터를 직접 이동해야 한다.
- 이런 불편함을 줄이기 위해 배열을 내부에서 사용하되, 크기를 동적으로 늘리는 리스트 자료구조를 사용할 수 있다.

## 3. 배열과 인덱스

배열은 메모리상 연속된 공간에 데이터를 저장한다고 이해할 수 있다.

예를 들어 `int`가 4byte이고 배열의 시작 위치가 `x100`이라면:

```text
arr[0] = x100 + 4 * 0 = x100
arr[1] = x100 + 4 * 1 = x104
arr[2] = x100 + 4 * 2 = x108
```

공식은 다음과 같다.

```text
배열의 시작 위치 + 자료 크기 * index
```

그래서 배열은 데이터가 많아도 인덱스를 알면 한 번의 계산으로 원하는 위치에 접근할 수 있다.

```text
배열 인덱스 조회 = O(1)
```

## 4. 배열 검색과 Big-O

배열에서 특정 값을 찾으려면 보통 처음부터 하나씩 비교해야 한다.

```java
for (int i = 0; i < arr.length; i++) {
    if (arr[i] == value) {
        return i;
    }
}
```

배열의 크기가 `n`이라면 최악의 경우 `n`번 비교해야 한다.

```text
배열 순차 검색 = O(n)
```

Big-O는 정확한 실행 시간이 아니라, 데이터 크기 증가에 따른 성능 변화 추세를 표현한다.

| 표기 | 의미 | 예시 |
|---|---|---|
| `O(1)` | 상수 시간 | 배열 인덱스 조회 |
| `O(n)` | 선형 시간 | 배열 순차 검색 |
| `O(n²)` | 제곱 시간 | 이중 반복문 |
| `O(log n)` | 로그 시간 | 이진 탐색 |
| `O(n log n)` | 선형 로그 시간 | 효율적인 정렬 알고리즘 |

Big-O에서는 상수를 제거한다.

```text
O(n + 2) -> O(n)
O(n / 2) -> O(n)
```

별도 설명이 없으면 보통 최악의 경우를 기준으로 표기한다.

## 5. 배열에 데이터 추가하기

배열에 데이터를 추가할 때는 위치에 따라 성능이 달라진다.

- 첫 번째 위치에 추가: 기존 데이터를 모두 오른쪽으로 이동해야 하므로 `O(n)`
- 중간 위치에 추가: index 오른쪽 데이터를 이동해야 하므로 `O(n)`
- 마지막 위치에 추가: 공간이 있으면 이동 없이 추가하므로 `O(1)`

정리하면:

```text
첫 위치 추가 = O(n)
중간 추가 = O(n)
마지막 추가 = O(1)
```

단, 마지막 추가도 배열에 빈 공간이 있을 때만 `O(1)`이다. 배열이 가득 차면 더 큰 배열을 만들고 기존 데이터를 복사해야 한다.

## 6. 배열의 한계와 List

배열의 불편한 점은 다음과 같다.

- 길이를 동적으로 변경할 수 없다.
- 데이터를 추가하거나 삭제할 때 직접 이동 코드를 작성해야 한다.
- 중간 추가/삭제가 비효율적이다.

List는 순서가 있고, 중복을 허용하며, 크기를 동적으로 변경할 수 있는 자료구조이다.

```text
배열:
순서 있음, 중복 허용, 크기 고정

List:
순서 있음, 중복 허용, 크기 동적 변경 가능
```

## 7. 배열 리스트 직접 구현

ArrayList는 내부적으로 배열을 사용해 데이터를 저장한다.

핵심 필드는 다음과 같다.

```java
private static final int DEFAULT_CAPACITY = 5;

private Object[] elementData;
private int size = 0;
```

`size`는 실제 저장된 데이터의 개수이고, `capacity`는 내부 배열의 전체 길이이다.

```text
size = 실제 데이터 개수
capacity = 내부 배열 길이
```

예를 들어 내부 배열 길이가 5이고 데이터가 하나도 없다면:

```text
size = 0
capacity = 5
```

기본 기능은 다음과 같이 구현할 수 있다.

```java
public void add(Object e) {
    elementData[size] = e;
    size++;
}

public Object get(int index) {
    return elementData[index];
}

public Object set(int index, Object element) {
    Object oldValue = get(index);
    elementData[index] = element;
    return oldValue;
}
```

검색은 처음부터 순차적으로 확인한다.

```java
public int indexOf(Object o) {
    for (int i = 0; i < size; i++) {
        if (o.equals(elementData[i])) {
            return i;
        }
    }
    return -1;
}
```

`indexOf()`는 순차 검색이므로 `O(n)`이다.

## 8. 동적 배열과 grow()

내부 배열이 가득 찼을 때는 더 큰 배열을 새로 만들고 기존 데이터를 복사해야 한다.

```java
public void add(Object e) {
    if (size == elementData.length) {
        grow();
    }

    elementData[size] = e;
    size++;
}
```

```java
private void grow() {
    int oldCapacity = elementData.length;
    int newCapacity = oldCapacity * 2;

    elementData = Arrays.copyOf(elementData, newCapacity);
}
```

`Arrays.copyOf(기존 배열, 새로운 길이)`는 새로운 길이의 배열을 만들고 기존 배열의 값을 복사한다.

배열을 2배씩 늘리면 매번 1칸씩 늘릴 때보다 복사 횟수를 줄일 수 있다.

```text
2 -> 4 -> 8 -> 16 -> 32
```

다만 너무 크게 늘리면 사용하지 않는 메모리가 많아질 수 있다.

## 9. 인덱스 위치 추가와 삭제

특정 인덱스에 데이터를 추가하려면 해당 위치부터 오른쪽 데이터를 한 칸씩 이동해야 한다.

```java
public void add(int index, Object e) {
    if (size == elementData.length) {
        grow();
    }

    shiftRightFrom(index);
    elementData[index] = e;
    size++;
}

private void shiftRightFrom(int index) {
    for (int i = size; i > index; i--) {
        elementData[i] = elementData[i - 1];
    }
}
```

특정 인덱스의 데이터를 삭제하려면 오른쪽 데이터를 왼쪽으로 한 칸씩 이동해야 한다.

```java
public Object remove(int index) {
    Object oldValue = get(index);

    shiftLeftFrom(index);

    size--;
    elementData[size] = null;

    return oldValue;
}

private void shiftLeftFrom(int index) {
    for (int i = index; i < size - 1; i++) {
        elementData[i] = elementData[i + 1];
    }
}
```

삭제 후 `elementData[size] = null`을 하는 이유는 더 이상 사용하지 않는 객체 참조를 제거해 GC 대상이 될 수 있게 하기 위해서이다.

## 10. ArrayList 성능 정리

| 기능 | 성능 |
|---|---|
| 인덱스 조회 | `O(1)` |
| 데이터 검색 | `O(n)` |
| 마지막에 추가 | 평균 `O(1)`, 배열 확장 시 `O(n)` |
| 앞/중간에 추가 | `O(n)` |
| 마지막 삭제 | `O(1)` |
| 앞/중간 삭제 | `O(n)` |

마지막 추가는 보통 빠르지만, 배열이 가득 차서 `grow()`가 발생하면 기존 데이터를 복사해야 하므로 순간적으로 `O(n)`이 걸린다.

## 11. 제네릭 적용

기존 구현은 `Object`를 사용했기 때문에 데이터를 꺼낼 때 형변환이 필요했다.

제네릭을 적용하면 리스트를 사용하는 시점에 타입을 정할 수 있다.

```java
public class MyArrayListV4<E> {

    private Object[] elementData;
    private int size = 0;

    public void add(E e) {
        elementData[size] = e;
        size++;
    }

    @SuppressWarnings("unchecked")
    public E get(int index) {
        return (E) elementData[index];
    }

    public E set(int index, E element) {
        E oldValue = get(index);
        elementData[index] = element;
        return oldValue;
    }
}
```

`E`는 Element의 약자로, 리스트의 요소 타입을 의미한다.

```java
MyArrayListV4<String> list = new MyArrayListV4<>();

list.add("hello");

String value = list.get(0);
```

제네릭을 사용하면 외부에서 값을 꺼낼 때 직접 형변환하지 않아도 된다.

## 12. Object[]를 그대로 사용하는 이유

제네릭은 컴파일 이후 타입 이레이저에 의해 타입 정보가 제거된다.

그래서 다음 코드는 사용할 수 없다.

```java
new E[DEFAULT_CAPACITY]; // 컴파일 오류
```

대신 모든 참조형 타입을 담을 수 있는 `Object[]`를 내부 배열로 사용한다.

```java
new Object[DEFAULT_CAPACITY];
```

그래서 `get()`에서는 내부의 `Object`를 `E`로 형변환한다.

```java
@SuppressWarnings("unchecked")
public E get(int index) {
    return (E) elementData[index];
}
```

이 형변환은 내부 구현상 필요하지만, 외부 사용자는 제네릭 덕분에 타입 안정성을 얻을 수 있다.

## 13. MyArrayList의 한계

직접 구현한 MyArrayList는 배열 기반이므로 다음 한계가 있다.

- 정확한 크기를 미리 알지 못하면 내부 배열 공간이 낭비될 수 있다.
- 중간 추가/삭제는 데이터를 이동해야 하므로 비효율적이다.
- 인덱스 범위 검사가 없으면 잘못된 인덱스 접근 문제가 발생할 수 있다.
- `null` 데이터 처리나 `equals()` 비교에 주의가 필요하다.

중간 추가/삭제가 많다면 배열 기반 리스트보다 연결 리스트 같은 다른 자료구조가 더 적합할 수 있다.

## 14. 추가 팁

IntelliJ IDEA에서는 값 뒤에 `.soutv`를 붙이면 출력 코드를 빠르게 만들 수 있다.

```java
list.size().soutv
```

결과:

```java
System.out.println("list.size() = " + list.size());
```

## 15. 헷갈린 점 / 주의할 점

- 배열 인덱스 조회는 `O(1)`이다.
- 배열 순차 검색은 `O(n)`이다.
- Big-O는 정확한 시간이 아니라 데이터 증가에 따른 성능 변화 추세를 표현한다.
- Big-O에서는 상수를 제거한다.
- 배열은 길이를 동적으로 변경할 수 없다.
- List는 순서가 있고 중복을 허용하며 크기를 동적으로 변경할 수 있다.
- `size`는 실제 데이터 개수이고, `capacity`는 내부 배열 길이이다.
- ArrayList는 내부적으로 배열을 사용한다.
- 마지막 추가는 보통 빠르지만, 배열 확장이 발생하면 복사 비용이 든다.
- 중간 추가/삭제는 데이터 이동이 필요하므로 `O(n)`이다.
- 제네릭 배열 `new E[]`는 만들 수 없으므로 내부 배열은 `Object[]`를 사용한다.
- 삭제 후 남은 참조를 `null`로 정리하면 GC에 도움이 된다.

## 16. 오늘의 결론

- 배열은 인덱스 조회가 빠르지만 크기 변경과 중간 추가/삭제가 불편하다.
- 배열 검색은 데이터를 하나씩 확인해야 하므로 `O(n)`이다.
- ArrayList는 배열을 내부에서 사용하면서 크기를 동적으로 늘리는 자료구조이다.
- ArrayList는 인덱스 조회가 빠르지만 중간 추가/삭제는 느리다.
- 제네릭을 적용하면 타입 안정성을 높이고 형변환을 줄일 수 있다.