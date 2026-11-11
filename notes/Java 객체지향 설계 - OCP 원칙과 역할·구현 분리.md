# OCP 원칙과 역할/구현 분리

## 1. 한 줄 요약

OCP는 새로운 기능은 확장할 수 있어야 하고, 기존 핵심 코드는 가능하면 수정하지 않도록 설계해야 한다는 객체 지향 설계 원칙이다.

## 2. 왜 필요한가?

- 프로그램은 시간이 지나면서 새로운 기능이 추가되거나 기존 기능이 변경된다.
- 이때 새로운 기능을 추가할 때마다 기존 핵심 코드를 계속 수정해야 한다면, 코드가 점점 불안정해지고 유지보수가 어려워진다.
- OCP를 잘 지키면 변경이 자주 일어나는 부분은 확장으로 대응하고, 핵심 클라이언트 코드는 안정적으로 유지할 수 있다.

## 3. OCP란?

OCP는 Open-Closed Principle의 약자이다.

```text
Open for extension
= 확장에는 열려 있어야 한다.

Closed for modification
= 변경에는 닫혀 있어야 한다.
```

즉, 새로운 기능의 추가나 변경 사항이 생겼을 때 기존 코드를 직접 수정하기보다, 새로운 구현을 추가하는 방식으로 확장할 수 있어야 한다.

정리하면:

```text
확장에는 열려 있고, 변경에는 닫혀 있다.
```

## 4. 예제 구조

자동차와 운전자의 관계를 예로 들 수 있다.

```java
interface Car {
    void startEngine();
    void offEngine();
    void pressAccelerator();
}
```

```java
class K3Car implements Car {
    @Override
    public void startEngine() {
        System.out.println("K3 시동");
    }

    @Override
    public void offEngine() {
        System.out.println("K3 시동 끄기");
    }

    @Override
    public void pressAccelerator() {
        System.out.println("K3 가속");
    }
}
```

```java
class Model3Car implements Car {
    @Override
    public void startEngine() {
        System.out.println("Model3 시동");
    }

    @Override
    public void offEngine() {
        System.out.println("Model3 시동 끄기");
    }

    @Override
    public void pressAccelerator() {
        System.out.println("Model3 가속");
    }
}
```

`Driver`는 구체적인 자동차 클래스가 아니라 `Car` 인터페이스에 의존한다.

```java
class Driver {

    private Car car;

    public void setCar(Car car) {
        this.car = car;
    }

    public void drive() {
        car.startEngine();
        car.pressAccelerator();
        car.offEngine();
    }
}
```

사용 예시:

```java
Driver driver = new Driver();

driver.setCar(new K3Car());
driver.drive();

driver.setCar(new Model3Car());
driver.drive();
```

## 5. 확장에 열려 있다는 의미

새로운 자동차가 필요하면 `Car` 인터페이스를 구현한 클래스를 추가하면 된다.

```java
class NewCar implements Car {
    @Override
    public void startEngine() {
        System.out.println("NewCar 시동");
    }

    @Override
    public void offEngine() {
        System.out.println("NewCar 시동 끄기");
    }

    @Override
    public void pressAccelerator() {
        System.out.println("NewCar 가속");
    }
}
```

이렇게 새로운 구현체를 추가해 기능을 확장할 수 있다.

`Driver`는 `Car` 인터페이스를 통해 자동차를 사용하므로 새로 추가된 자동차도 같은 방식으로 사용할 수 있다.

```java
driver.setCar(new NewCar());
driver.drive();
```

즉, `Car` 인터페이스를 구현한 새로운 클래스를 추가하는 방식으로 확장이 가능하다.

## 6. 변경에 닫혀 있다는 의미

새로운 자동차를 추가해도 `Driver` 코드는 수정할 필요가 없다.

```java
class Driver {

    private Car car;

    public void setCar(Car car) {
        this.car = car;
    }

    public void drive() {
        car.startEngine();
        car.pressAccelerator();
        car.offEngine();
    }
}
```

`Driver`는 `K3Car`, `Model3Car`, `NewCar` 같은 구체 클래스에 의존하지 않고, `Car` 인터페이스에만 의존하기 때문이다.

```text
Driver -> Car 인터페이스
```

따라서 새로운 자동차가 추가되어도 핵심 클라이언트 코드인 `Driver`는 그대로 유지할 수 있다.

## 7. 그래도 변경이 필요한 부분

OCP를 지켜도 모든 코드가 전혀 수정되지 않는 것은 아니다.

새로운 자동차를 실제로 생성하고 `Driver`에게 전달하는 코드는 바뀔 수 있다.

```java
public class Main {
    public static void main(String[] args) {
        Driver driver = new Driver();

        driver.setCar(new NewCar());
        driver.drive();
    }
}
```

`main()`처럼 객체를 생성하고 연결하는 코드는 전체 프로그램을 설정하고 조율하는 역할을 한다.

이런 설정 코드는 새로운 구현체가 추가될 때 변경될 수 있다.

중요한 점은 핵심 클라이언트 로직인 `Driver`가 변경되지 않는다는 것이다.

```text
변하지 않는 부분:
Driver

변하는 부분:
Main, 설정 코드, 객체 생성 코드
```

## 8. 역할과 구현 분리

OCP를 지키려면 역할과 구현을 잘 분리해야 한다.

```text
역할 = 인터페이스
구현 = 인터페이스를 구현한 클래스
```

자동차 예시에서는 다음과 같다.

```text
역할 = Car
구현 = K3Car, Model3Car, NewCar
```

`Driver`는 구현 클래스가 아니라 역할인 `Car`에 의존한다.

```text
좋은 의존:
Driver -> Car

변경에 취약한 의존:
Driver -> K3Car
Driver -> Model3Car
```

클라이언트가 구현체가 아니라 추상화에 의존해야 새로운 구현을 추가하기 쉽다.

## 9. 헷갈린 점 / 주의할 점

- OCP는 확장에는 열려 있고, 변경에는 닫혀 있어야 한다는 원칙이다.
- “변경에 닫혀 있다”는 말은 모든 코드가 절대 바뀌지 않는다는 뜻이 아니다.
- 핵심 클라이언트 코드가 자주 바뀌지 않도록 설계한다는 뜻에 가깝다.
- 새로운 구현체를 추가하는 코드는 필요할 수 있다.
- `main()`이나 설정 코드는 새로운 객체를 생성하고 연결해야 하므로 변경될 수 있다.
- OCP를 지키려면 다형성과 인터페이스를 활용해야 한다.
- 클라이언트는 구체 클래스가 아니라 추상화에 의존하는 것이 좋다.
- 역할과 구현을 분리하면 새로운 구현을 추가해도 기존 클라이언트 코드를 유지하기 쉽다.

## 10. 오늘의 결론

- OCP는 좋은 객체 지향 설계 원칙 중 하나이다.
- 새로운 기능은 구현체 추가로 확장하고, 핵심 클라이언트 코드는 수정하지 않는 방향을 목표로 한다.
- 다형성을 활용하고 역할과 구현을 분리하면 OCP를 지키기 쉬워진다.
- `Driver`가 `Car` 인터페이스에 의존하면 새로운 자동차가 추가되어도 `Driver` 코드는 변경하지 않아도 된다.
- 다만 객체 생성과 연결을 담당하는 설정 코드는 변경될 수 있다.