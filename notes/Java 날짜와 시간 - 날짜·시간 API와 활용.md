# Java 날짜와 시간 API

## 1. 한 줄 요약

Java의 날짜와 시간 API는 날짜, 시간, 시간대, 기간을 목적에 맞는 타입으로 나누어 표현한다.

## 2. 왜 필요한가?

- 날짜와 시간은 단순한 문자열이나 숫자로 다루기 어렵다.
- 예를 들어 날짜만 필요한 경우, 시간까지 필요한 경우, 시간대까지 고려해야 하는 경우,
  - 두 시간 사이의 간격을 구해야 하는 경우가 모두 다르다.
- Java는 이런 상황을 구분하기 위해
  - `LocalDate`, `LocalTime`, `LocalDateTime`, `ZonedDateTime`, `Instant`, `Period`, `Duration` 같은 타입을 제공한다.

## 3. 핵심 개념

### LocalDate, LocalTime, LocalDateTime

`Local` 계열은 타임존 정보 없이 날짜와 시간 값 자체를 표현한다.

| 타입 | 의미 | 예시 |
|---|---|---|
| `LocalDate` | 날짜만 표현 | `2026-04-22` |
| `LocalTime` | 시간만 표현 | `10:25:46.213` |
| `LocalDateTime` | 날짜와 시간을 함께 표현 | `2026-04-22T10:25:46.213` |

```java
LocalDate date = LocalDate.of(2026, 4, 22);
LocalTime time = LocalTime.of(10, 25, 46);
LocalDateTime dateTime = LocalDateTime.of(date, time);
```

`Local`이 붙는 이유는 세계 시간대를 고려하지 않기 때문이다.

즉, 특정 지역에서 보이는 날짜와 시간 값 자체만 표현한다.

예를 들어 다음과 같은 경우에 사용할 수 있다.

- 생일
- 국내 서비스의 마감일
- 특정 날짜의 일정
- 시간대 변환이 필요 없는 날짜/시간 값

```java
LocalDate birthday = LocalDate.of(2007, 1, 23);
```

### ZonedDateTime

`ZonedDateTime`은 시간대를 포함한 날짜와 시간을 표현한다.

```text
2026-04-22T10:25:46.213+09:00[Asia/Seoul]
```

구성 요소는 다음과 같다.

```text
2026-04-22T10:25:46.213 = 날짜와 시간
+09:00 = UTC와의 시간 차이, 오프셋
Asia/Seoul = 타임존
```

`ZonedDateTime`은 타임존 정보를 가지고 있기 때문에 일광 절약 시간제 같은 지역별 시간 규칙을 반영할 수 있다.

```java
ZonedDateTime seoulTime = ZonedDateTime.now(ZoneId.of("Asia/Seoul"));
```

실제 사용자 지역 시간을 다루거나, 국가별 시간 차이를 고려해야 할 때 적합하다.

### OffsetDateTime

`OffsetDateTime`은 UTC 기준 오프셋을 포함한 날짜와 시간을 표현한다.

```text
2026-04-22T10:25:46.213+09:00
```

`ZonedDateTime`과 달리 `Asia/Seoul` 같은 타임존 정보는 없고, `+09:00` 같은 고정 오프셋만 가진다.

따라서 일광 절약 시간제 같은 지역별 시간 규칙은 반영하지 않는다.

정리하면:

```text
ZonedDateTime = 날짜/시간 + 오프셋 + 타임존
OffsetDateTime = 날짜/시간 + 오프셋
```

일반적으로 실제 사용자 지역 시간을 다룰 때는 `ZonedDateTime`, 단순히 UTC 기준 오프셋만 필요할 때는 `OffsetDateTime`을 사용한다.

### Year, Month, YearMonth, MonthDay, DayOfWeek

날짜의 일부만 다루는 타입도 있다.

| 타입 | 의미 |
|---|---|
| `Year` | 연도 |
| `Month` | 월 |
| `YearMonth` | 연도와 월 |
| `MonthDay` | 월과 일 |
| `DayOfWeek` | 요일 |

```java
YearMonth yearMonth = YearMonth.of(2026, 4);
MonthDay birthday = MonthDay.of(1, 23);
DayOfWeek dayOfWeek = DayOfWeek.MONDAY;
```

자주 사용하지는 않지만, 특정 상황에서는 명확한 타입 표현이 가능하다.

예를 들어 카드 유효기간처럼 연도와 월만 필요한 경우 `YearMonth`를 사용할 수 있다.

## 4. 특정 시점과 시간 간격

### Instant

`Instant`는 UTC를 기준으로 시간의 한 지점을 표현한다.

내부적으로는 1970년 1월 1일 0시 0분 0초 UTC부터 경과한 초와 나노초를 기준으로 계산한다.

```java
Instant now = Instant.now();
```

`Instant`는 전 세계적으로 동일한 기준의 시점을 표현할 때 적합하다.

예를 들어 다음과 같은 경우에 사용할 수 있다.

- 로그 기록
- 트랜잭션 타임스탬프
- 서버 간 시간 동기화
- 데이터베이스 저장
- 다른 시스템과 시간 데이터 교환

다만 `Instant` 자체는 사람이 읽기 쉬운 날짜와 시간 표현보다는, 기계적으로 정확한 시점을 표현하는 데 더 적합하다.

### Period

`Period`는 두 날짜 사이의 간격을 년, 월, 일 단위로 표현한다.

날짜 기반 타입인 `LocalDate`와 함께 사용하기 좋다.

```java
LocalDate startDate = LocalDate.of(2026, 1, 1);
LocalDate endDate = LocalDate.of(2026, 4, 22);

Period period = Period.between(startDate, endDate);

System.out.println(period.getYears());
System.out.println(period.getMonths());
System.out.println(period.getDays());
```

### Duration

`Duration`은 두 시간 사이의 간격을 시, 분, 초, 나노초 단위로 표현한다.

시간 기반 타입인 `LocalTime`, `LocalDateTime`, `Instant`와 함께 사용할 수 있다.

```java
LocalTime startTime = LocalTime.of(10, 0);
LocalTime endTime = LocalTime.of(11, 30);

Duration duration = Duration.between(startTime, endTime);

System.out.println(duration.toMinutes());
```

정리하면:

```text
Period = 날짜 기반 간격, 년/월/일
Duration = 시간 기반 간격, 시/분/초/나노초
```

## 5. LocalDateTime 사용법

### 생성

현재 날짜와 시간을 기준으로 생성할 수 있다.

```java
LocalDateTime now = LocalDateTime.now();
```

특정 날짜와 시간을 직접 지정할 수도 있다.

```java
LocalDateTime dateTime = LocalDateTime.of(2026, 4, 22, 10, 25, 46);
```

### 분리

`LocalDateTime`에서 날짜와 시간을 분리할 수 있다.

```java
LocalDate date = dateTime.toLocalDate();
LocalTime time = dateTime.toLocalTime();
```

### 합치기

`LocalDate`와 `LocalTime`을 합쳐 `LocalDateTime`을 만들 수 있다.

```java
LocalDateTime dateTime = LocalDateTime.of(date, time);
```

### 계산

`plusXxx()`, `minusXxx()` 메서드로 날짜와 시간을 계산할 수 있다.

```java
LocalDateTime tomorrow = dateTime.plusDays(1);
LocalDateTime nextMonth = dateTime.plusMonths(1);
LocalDateTime beforeHour = dateTime.minusHours(1);
```

### 비교

날짜와 시간은 다음 메서드로 비교할 수 있다.

```java
dateTime.isBefore(other);
dateTime.isAfter(other);
dateTime.isEqual(other);
```

```text
isBefore() = 현재 날짜와 시간이 비교 대상보다 이전이면 true
isAfter() = 현재 날짜와 시간이 비교 대상보다 이후이면 true
isEqual() = 시간적으로 같은 순간이면 true
```

## 6. isEqual()과 equals() 차이

`isEqual()`은 시간적으로 같은 순간인지 비교한다.

객체 타입이나 타임존 정보가 달라도, 실제 시간의 한 지점이 같으면 `true`를 반환할 수 있다.

예를 들어 서울의 오전 9시와 UTC의 0시는 시간적으로 같은 순간이다.

```text
2026-04-22T09:00+09:00[Asia/Seoul]
2026-04-22T00:00Z[UTC]
```

이 둘은 시간적으로 같은 순간이므로 `isEqual()` 비교에서는 같다고 볼 수 있다.

반면 `equals()`는 객체의 타입, 타임존, 내부 데이터 구성까지 같아야 `true`를 반환한다.

정리하면:

```text
isEqual() = 시간적으로 같은 순간인가?
equals() = 타입, 타임존, 내부 구성까지 완전히 같은 객체 값인가?
```

주의할 점은 `LocalDateTime`은 타임존 정보가 없기 때문에, 서로 다른 지역의 같은 순간을 비교하는 용도로는 적합하지 않다.
시간대까지 고려해야 한다면 `ZonedDateTime`이나 `Instant`를 사용하는 것이 좋다.

## 7. 포맷팅과 파싱

날짜/시간을 문자열로 변환하거나, 문자열을 날짜/시간 객체로 바꿀 때는 `DateTimeFormatter`를 사용한다.

```java
LocalDate date = LocalDate.of(2026, 4, 22);

DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

String text = date.format(formatter);
LocalDate parsedDate = LocalDate.parse(text, formatter);
```

정리하면:

```text
format = 날짜/시간 객체를 문자열로 변환
parse = 문자열을 날짜/시간 객체로 변환
```

## 8. 헷갈린 점 / 주의할 점

- `Local` 계열은 타임존 정보가 없다.
- `LocalDate`는 날짜만, `LocalTime`은 시간만, `LocalDateTime`은 날짜와 시간을 함께 표현한다.
- `ZonedDateTime`은 타임존과 오프셋을 모두 가진다.
- `OffsetDateTime`은 오프셋만 가지고 타임존은 없다.
- 실제 사용자 지역 시간을 다룰 때는 `ZonedDateTime`이 적합하다.
- 전 세계적으로 동일한 시점을 저장하거나 교환할 때는 `Instant`가 적합하다.
- `Period`는 날짜 기반 간격이고, `Duration`은 시간 기반 간격이다.
- `isEqual()`은 시간적으로 같은 순간인지 비교한다.
- `equals()`는 객체의 내부 구성까지 같은지 비교한다.
- `LocalDateTime`은 타임존이 없으므로 전 세계 기준의 같은 순간을 표현하기에는 부족하다.
- 날짜/시간 문자열 변환에는 `DateTimeFormatter`를 사용한다.

## 9. 오늘의 결론

- Java 날짜와 시간 API는 목적에 따라 타입을 나누어 사용해야 한다.
- 날짜만 필요하면 `LocalDate`, 시간만 필요하면 `LocalTime`, 날짜와 시간이 필요하면 `LocalDateTime`을 사용한다.
- 시간대가 필요하면 `ZonedDateTime`, 전 세계 공통 기준 시점이 필요하면 `Instant`를 사용한다.
- 날짜 간격은 `Period`, 시간 간격은 `Duration`으로 표현한다.
- 날짜/시간을 문자열로 바꾸거나 문자열에서 읽어올 때는 `DateTimeFormatter`를 사용한다.