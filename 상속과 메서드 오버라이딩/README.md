# 상속과 메서드 오버라이딩

## 학습 목표
- `Circle`을 상속받는 `ColoredCircle` 클래스 작성
- `super(radius)`로 부모 클래스 생성자 호출
- `@Override`로 `show()` 메서드를 재정의해 색상까지 출력
- 같은 내용을 여러 파일(개별)과 한 파일(정리본)로 작성하는 방법 비교

## 폴더 구성
- `개별/`: 클래스마다 파일을 나눈 버전
  - `Circle.java`: 반지름을 가지는 부모 클래스
  - `ColoredCircle.java`: 색상을 더하고 `show()`를 재정의한 자식 클래스
  - `CircleTest.java`: 두 객체를 만들어 출력하는 실행 클래스
- `정리본/`: 같은 세 클래스를 하나의 파일에 모은 버전
  - `CircleTestAllInOne.java`: `Circle`, `ColoredCircle`, `CircleTest`를 `static` 중첩 클래스로 포함

## 실행 방법
JDK가 설치된 터미널에서 해당 폴더로 이동한 후 실행합니다.

개별 버전 (`개별` 폴더):

```sh
javac -encoding UTF-8 Circle.java ColoredCircle.java CircleTest.java
java -cp . CircleTest
```

정리본 버전 (`정리본` 폴더):

```sh
javac -encoding UTF-8 CircleTestAllInOne.java
java -cp . "CircleTestAllInOne$CircleTest"
```

정리본은 `main` 메서드가 중첩 클래스 `CircleTest` 안에 있으므로 `바깥클래스$안쪽클래스` 이름으로 실행합니다. IDE에서는 `CircleTest`의 `main` 옆 **Run**을 누르면 됩니다.

## 예상 실행 결과
두 버전 모두 같은 결과를 출력합니다.

```text
반지름이 5인 원이다.
반지름이 10인 빨간색 원이다.
```

`ColoredCircle`의 `show()`가 부모의 `show()`를 재정의했기 때문에 두 번째 줄에는 색상이 함께 출력됩니다.
