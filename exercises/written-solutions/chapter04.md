# 4장: Cancel 버튼으로 입력 지우기

원문 §4.3.1이 참조하는 [ButtonClickExample.java](../../code/src/main/java/gui/ButtonClickExample.java)에서
익명으로 추가하던 Cancel 버튼을 `cancel` 변수에 저장하고 리스너를 연결했다.
연습용 [RegistrationForm.java](../ex10-swing/src/main/java/RegistrationForm.java)에도 같은 동작을 추가했다.

```java
JButton cancel = new JButton("Cancel");
buttonPanel.add(cancel);
cancel.addActionListener(event -> {
    firstNameField.setText("");
    lastNameField.setText("");
});
```

연습용 폼에서는 버튼 패널의 변수명이 `buttons`이다.
각 입력란도 지역 변수에 저장해 같은 리스너에서 접근한다.
사용한 지역 변수는 재대입하지 않으므로 사실상 final이며 람다에서 참조할 수 있다.
본문 예제에서는 패널 조립을 `buildPanel()`로 추출하고 `main`은 창 생성과 표시를 담당하도록 했다.
따라서 창을 열지 않아도 실제 폼의 버튼 동작을 테스트할 수 있다.

Cancel은 이름과 성 입력란만 빈 문자열로 바꾼다. 창을 닫거나 Submit을 실행하지 않는다.
이미 비어 있는 상태에서 여러 번 눌러도 계속 비어 있어야 한다.
실제 Swing 이벤트 처리 스레드에서 텍스트 입력과 `doClick()`으로 동작을 점검한다.
