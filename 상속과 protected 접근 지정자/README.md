# 상속과 protected 접근 지정자

## 학습 목표
- `extends`로 `Point`를 상속받는 `ColorPoint` 클래스 작성
- `super(x, y)`로 부모 클래스 생성자 호출
- `private` 필드를 `getX()`, `getY()`로 간접 접근
- 부모의 `protected` 메서드 `move()`를 자식 클래스의 `setPoint()`에서 활용

## 파일
- `Point.java`: x, y 좌표를 가지는 부모 클래스
- `ColorPoint.java`: `Point`에 색상을 더한 자식 클래스
- `과제3.java`: `ColorPoint`를 생성하고 좌표와 색상을 바꿔 출력하는 실행 클래스

## 실행 방법
JDK가 설치된 터미널에서 이 폴더로 이동한 후 실행합니다.

```sh
javac -encoding UTF-8 Point.java ColorPoint.java 과제3.java
java -cp . 과제3
```

## 예상 실행 결과
```text
GREEN색으로(10, 20)
```

`(5, 5)`, `YELLOW`로 만든 점을 `setPoint(10, 20)`, `setColor("GREEN")`으로 바꾼 뒤 출력합니다.
