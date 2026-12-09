# 11장: 클린 아키텍처 개념 질문

## 1. 고수준 정책이 저수준 정책에 의존하면 안 되는 이유는?

핵심 업무 규칙이 GUI·데이터베이스·네트워크 구현에 묶이면 기술 변경이 업무 코드까지 퍼진다.
독립 테스트도 어려워진다. 고수준 계층에서 필요한 계약을 정의하고 외부 구현이 이를 따르게 하면,
핵심 규칙을 바꾸지 않고 저장 방식이나 화면을 교체할 수 있다.
이는 “실행 중 바깥 계층을 호출할 수 없다”가 아니라 소스 코드의 의존 방향에 관한 규칙이다.

## 2. 다이어그램에서 DIP가 적용된 곳은?

- `Controller`는 구체 Interactor 대신 유스케이스 계층의 `Input Boundary`를 참조한다.
  Interactor가 그 인터페이스를 구현한다.
- Interactor는 구체 Presenter 대신 유스케이스 계층의 `Output Boundary`를 참조한다.
  바깥의 Presenter가 그 인터페이스를 구현한다.
- Interactor는 구체 데이터 접근 클래스 대신 유스케이스 계층의 `Data Access Interface`를 참조한다.
  바깥의 데이터 접근 구현이 그 인터페이스를 구현한다.

특히 뒤의 두 경계에서는 실행 흐름이 안에서 밖으로 나가도 소스 의존은 바깥에서 안으로 향한다.
경계를 통과하는 Input/Output Data도 Swing 컴포넌트나 데이터베이스 전용 타입에 의존하지 않는다.

## 실행 흐름 따라가기 — 로그인 예시

1. View의 리스너가 입력한 사용자 이름을 Controller에 전달한다.
2. Controller가 Input Data를 만들고 `Input Boundary.execute`를 호출한다.
3. Interactor가 `Data Access Interface`를 통해 회원 정보를 요청한다.
4. 데이터 접근 구현이 외부 저장소에서 필요한 정보를 읽고 유스케이스가 사용할 데이터를 반환한다.
5. Interactor가 엔티티와 규칙을 사용해 로그인 가능 여부를 판단한다.
6. Interactor가 Output Data를 만들고 `Output Boundary.present`를 호출한다.
7. Presenter가 표시할 상태로 변환해 View Model을 갱신하고, View가 변경을 받아 화면을 갱신한다.

실제 유스케이스에서는 조회·저장이 반복되거나 생략될 수 있다.
이 예시는 계층 간 흐름을 설명하며 실제 인증 절차의 전체 구현을 정하는 것은 아니다.

## 3. Input Boundary 메서드의 반환 타입은 무엇이 자연스러운가?

이 장처럼 결과가 Output Boundary를 통해 Presenter로 전달된다면 `void`가 자연스럽다.
Controller가 결과를 받아 직접 화면을 만들 필요가 없기 때문이다.
모든 아키텍처에서 반드시 `void`여야 하는 것은 아니며, 다른 응답 전달 설계에서는 결과 객체를 반환할 수도 있다.

## 4. Main에서 객체들을 연결하는 코드는 어떻게 생기는가?

다음은 생성자 의존성을 보여주는 조립 의사코드다. 이 저장소에 아래 클래스가 모두 구현되어 있다는 뜻은 아니다.

```text
viewModel = new LoginViewModel()
outputBoundary = new LoginPresenter(viewModel)
dataAccess = new FileUserDataAccess(filePath)
inputBoundary = new LoginInteractor(dataAccess, outputBoundary)
controller = new LoginController(inputBoundary)
view = new LoginView(controller, viewModel)
view.show()
```

의존하는 객체를 먼저 만들고 생성자로 전달한다.
Main은 구체 타입을 선택하는 조립 위치이므로 외부 구현을 알아도 된다.
업무 계층 내부에서 파일 접근이나 Presenter를 직접 생성하지 않는다.
테스트용 조립에서는 `dataAccess`를 메모리 구현으로 바꾸고 출력 경계에 결과를 기록하는 대역을 전달할 수 있다.

## 5. 클린 아키텍처에서 각 SOLID 원칙을 찾으면?

| 원칙 | 설계에서 나타나는 부분 |
|---|---|
| SRP | View의 표시, Presenter의 출력 변환, Interactor의 업무 흐름, 데이터 접근의 저장 책임을 분리한다. 서로 다른 변경 이유를 격리한다. |
| OCP | 같은 경계를 구현하는 새 저장 방식이나 Presenter를 추가하고 조립 코드에서 선택한다. 기존 업무 흐름을 수정할 필요를 줄인다. |
| LSP | 메모리·파일 저장 구현은 같은 인터페이스의 성공·실패·반환값 계약을 지켜 교체 가능해야 한다. 단순히 컴파일된다는 것만으로 충분하지 않다. |
| ISP | 유스케이스가 필요로 하는 작은 입력·출력·저장 계약을 정의한다. 모든 작업을 하나의 거대 인터페이스로 묶을 필요가 없다. |
| DIP | 고수준 유스케이스가 소유한 출력·저장 인터페이스를 저수준 Presenter와 데이터 접근 클래스가 구현한다. 소스 의존은 안쪽을 향한다. |
