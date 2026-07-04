package solid;
// Bad: Every new shape requires modifying the AreaCalculator
class Rectangle {
    int width, height;
}

class Circle {
    int radius;
}

class AreaCalculator {
    public int calculateRectangleArea(Rectangle r) {
        return r.width * r.height;
    }

    public double calculateCircleArea(Circle c) {
        return Math.PI * c.radius * c.radius;
    }
}
