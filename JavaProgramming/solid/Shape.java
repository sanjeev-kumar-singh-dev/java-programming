package solid;
// Good: Use inheritance and polymorphism
interface Shape {
    double area();
}

class Rectangles implements Shape {
    int width, height;

    public Rectangles(int w, int h) {
        width = w; height = h;
    }

    public double area() {
        return width * height;
    }
}

class Circles implements Shape {
    int radius;

    public Circles(int r) {
        radius = r;
    }

    public double area() {
        return Math.PI * radius * radius;
    }
}

class AreaCalculators {
    public double calculateArea(Shape shape) {
        return shape.area();
    }
}
