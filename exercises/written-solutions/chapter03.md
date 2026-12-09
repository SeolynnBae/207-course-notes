# 3장: UML과 Java

## 문제 1 — UML에서 Java 선언으로

`Account`는 추상 클래스이고 `withdraw`는 추상 메서드다.
두 계좌 클래스는 `Account`를 상속하며, `SavingsAccount`는 추가로
`InterestBearing` 인터페이스를 구현한다. `#`는 `protected`, `-`는 `private`,
`+`는 `public`을 뜻한다.

아래는 메서드 서명을 표현하는 선언 예시다. 문제에서 허용한 대로 구현을 생략했으며,
반환값이 필요한 메서드는 임시 예외로 표시했다. 실제 금융 동작을 구현한 코드는 아니다.

```java
abstract class Account {
    protected double balance;

    public Account(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        // 구현 생략
    }

    public abstract boolean withdraw(double amount);
}

interface InterestBearing {
    void addInterest();
}

class ChequingAccount extends Account {
    private double overdraftLimit;

    public ChequingAccount(double balance) {
        super(balance);
    }

    @Override
    public boolean withdraw(double amount) {
        throw new UnsupportedOperationException("Implementation omitted");
    }
}

class SavingsAccount extends Account implements InterestBearing {
    private double rate;

    public SavingsAccount(double balance) {
        super(balance);
    }

    @Override
    public boolean withdraw(double amount) {
        throw new UnsupportedOperationException("Implementation omitted");
    }

    @Override
    public void addInterest() {
        // 구현 생략
    }
}
```

`Account`에는 인수 없는 생성자가 없으므로 자식 생성자에서 `super(balance)`를 호출한다.
자식의 생성자는 생성자 연결을 위해 추가한 것으로, UML이 모든 구현 세부사항을 보여주는 것은 아니다.
`overdraftLimit`과 `rate`의 초기 설정 규칙은 주어진 그림에 없으므로 임의로 정하지 않는다.

## 문제 2 — Java에서 UML로

![차량 클래스 다이어그램](../../plantuml/exercises/vehicles-solution.svg)

[PlantUML 원본](../../plantuml/exercises/vehicles-uml-starter.puml)

- `Car extends Vehicle`: 실선과 빈 삼각형이며 삼각형은 부모 `Vehicle`을 향한다.
- `ElectricCar extends Car`: 같은 상속 표기이며 삼각형은 `Car`를 향한다.
- `ElectricCar implements Chargeable`: 점선과 빈 삼각형이며 삼각형은 인터페이스를 향한다.
- `Vehicle`과 `Vehicle.maxSpeed()`는 추상으로 표시한다.
- `make`는 `protected`, `batteryLevel`은 `private`이다.
- `maxSpeed()`는 두 자식에서 재정의된다. 상속받은 필드와 메서드를 모든 자식 상자에 반복할 필요는 없다.
- 속도 200과 250, 충전 시 배터리 100은 메서드 구현이므로 선언 중심의 클래스 다이어그램에는 넣지 않는다.
