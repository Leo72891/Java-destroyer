public class CircleTestAllInOne {
    static class Circle {
    int radius;

    public Circle(int radius) {
        this.radius = radius;
    }

    void show() {
        System.out.println("반지름이 " + radius + "인 원이다.");
    }
}

static class ColoredCircle extends Circle {
    String color;

    public ColoredCircle(int radius, String color) {
        super(radius);
        this.color = color;
    }

    @Override
    void show() {
        System.out.println("반지름이 " + radius + "인 " + color + " 원이다.");
    }
}

public static class CircleTest {
    public static void main(String[] args) {
        Circle c = new Circle(5);
        c.show();

        ColoredCircle cc = new ColoredCircle(10, "빨간색");
        cc.show();
    }
}
}
