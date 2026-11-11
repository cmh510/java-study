# 패키지와 import

## 1. 한 줄 요약

패키지는 클래스를 폴더처럼 묶어 관리하는 단위이고, `import`는 다른 패키지의 클래스를 코드에서 짧은 이름으로 사용할 수 있게 해준다.

## 2. 왜 필요한가?

- 클래스가 많아지면 모든 클래스를 한 위치에 두기 어렵다.
- 패키지를 사용하면 관련 있는 클래스를 묶어서 관리할 수 있고, 같은 이름의 클래스도 패키지 경로로 구분할 수 있다.
- 또한 외부 라이브러리나 다른 패키지의 클래스를 사용할 때 `import`를 통해 코드 가독성을 높일 수 있다.

## 3. package 선언

패키지를 사용하는 경우 소스 파일 상단에 `package`를 선언해야 한다.

```java
package pack;

public class PackageMain1 {

    public static void main(String[] args) {
        Data data = new Data();
        pack.a.User user = new pack.a.User();
    }
}
```

`package ...;`는 소스 파일의 첫 비주석 줄에 와야 한다.

```java
// 주석은 package 위에 올 수 있다.
package pack;
```

하지만 실제 코드나 `import`보다 아래에 올 수는 없다.

```java
import pack.a.User;

package pack; // 컴파일 오류
```

## 4. 같은 패키지와 다른 패키지

### 같은 패키지

`PackageMain1`과 `Data`가 같은 `pack` 패키지에 있다면 패키지 경로를 생략할 수 있다.

```java
Data data = new Data();
```

같은 패키지의 클래스는 별도의 `import` 없이 사용할 수 있다.

### 다른 패키지

`PackageMain1`과 `User`가 서로 다른 패키지에 있다면 패키지 전체 경로를 포함해서 사용해야 한다.

```java
pack.a.User user = new pack.a.User();
```

또는 `import`를 사용해 짧게 사용할 수 있다.

## 5. import

`import`는 다른 패키지에 있는 클래스를 가져와서 사용할 때 사용한다.

작성 순서는 다음과 같다.

```text
package 선언
import 선언
class 선언
```

```java
package pack;

import pack.a.User;

public class PackageMain2 {

    public static void main(String[] args) {
        Data data = new Data();
        User user = new User();
    }
}
```

`import pack.a.User;`를 작성하면 코드에서 `pack.a.User` 대신 `User`라고 쓸 수 있다.

### 와일드카드 import

특정 패키지 바로 아래의 모든 클래스를 가져오고 싶다면 `*`를 사용할 수 있다.

```java
import pack.a.*;
```

그러면 `pack.a` 패키지 바로 아래의 클래스들을 짧은 이름으로 사용할 수 있다.

```java
package pack;

import pack.a.*;

public class PackageMain2 {

    public static void main(String[] args) {
        Data data = new Data();
        User user = new User();
    }
}
```

주의할 점은 `*`가 하위 패키지까지 가져오지는 않는다는 것이다.

```java
import pack.a.*;
```

위 import는 다음 클래스를 가져올 수 있다.

```text
pack.a.User
```

하지만 다음 클래스는 가져오지 않는다.

```text
pack.a.sub.User
```

하위 패키지의 클래스를 사용하려면 따로 import 해야 한다.

```java
import pack.a.sub.User;
```

## 6. 클래스 이름 중복

패키지가 다르면 같은 이름의 클래스를 만들 수 있다.

예를 들어 다음 두 클래스는 서로 다른 클래스이다.

```text
pack.a.User
pack.b.User
```

둘 중 하나는 `import`해서 짧게 사용할 수 있다.

```java
package pack;

import pack.a.User;

public class PackageMain3 {

    public static void main(String[] args) {
        User userA = new User();
        pack.b.User userB = new pack.b.User();
    }
}
```

같은 이름의 클래스가 여러 패키지에 있다면, `import`는 둘 중 하나만 선택하는 것이 좋다.

나머지는 패키지를 포함한 전체 경로로 사용한다.

```java
User userA = new User();
pack.b.User userB = new pack.b.User();
```

또는 둘 다 import하지 않고 전체 경로를 사용할 수도 있다.

```java
pack.a.User userA = new pack.a.User();
pack.b.User userB = new pack.b.User();
```

## 7. 패키지 규칙

패키지 이름과 실제 폴더 위치는 같아야 한다.

예를 들어 패키지가 다음과 같다면:

```java
package com.company.myapp;
```

파일은 보통 다음 폴더 구조에 위치해야 한다.

```text
com/company/myapp
```

패키지 이름은 관례상 모두 소문자를 사용한다.

```text
com.company.myapp
```

대문자를 섞어 쓰는 것은 권장하지 않는다.

### 도메인 기반 패키지 이름

패키지 이름의 앞부분에는 회사나 조직의 도메인 이름을 거꾸로 사용하는 관례가 있다.

예를 들어 회사 도메인이 다음과 같다면:

```text
company.com
```

패키지는 보통 다음처럼 작성한다.

```text
com.company.myapp
```

도메인은 전 세계적으로 유일하기 때문에 패키지 이름 충돌을 줄일 수 있다.

이 규칙은 문법적으로 필수는 아니지만, 오픈소스나 외부 라이브러리를 만들 때는 지키는 것이 좋다.

개인 학습용 프로젝트나 직접 사용하는 애플리케이션에서는 단순한 패키지 이름을 사용해도 큰 문제는 없다.

## 8. 헷갈린 점 / 주의할 점

- `package` 선언은 소스 파일의 첫 비주석 줄에 와야 한다.
- `package` 선언 다음에 `import`를 작성한다.
- 같은 패키지의 클래스는 `import` 없이 사용할 수 있다.
- 다른 패키지의 클래스는 전체 경로를 쓰거나 `import`해야 한다.
- `import`는 클래스 이름을 짧게 쓰게 해주는 것이지, 클래스를 복사해오는 것이 아니다.
- `import pack.a.*;`는 `pack.a` 바로 아래 클래스만 가져오고 하위 패키지는 포함하지 않는다.
- 같은 이름의 클래스가 여러 패키지에 있으면 둘 중 하나만 import하고, 나머지는 전체 경로로 사용하는 것이 일반적이다.
- 패키지 이름과 폴더 위치는 같아야 한다.
- 패키지 이름은 관례상 모두 소문자를 사용한다.
- 외부에 공개할 라이브러리라면 도메인을 거꾸로 쓴 패키지 이름을 사용하는 것이 좋다.

## 9. 오늘의 결론

- 패키지는 클래스를 논리적으로 묶고 이름 충돌을 줄이기 위해 사용한다.
- 같은 패키지의 클래스는 바로 사용할 수 있지만, 다른 패키지의 클래스는 전체 경로나 `import`가 필요하다.
- `import`를 사용하면 다른 패키지의 클래스를 짧은 이름으로 사용할 수 있다.
- `*` import는 하위 패키지까지 포함하지 않는다.
- 패키지 이름은 실제 폴더 구조와 일치해야 한다.