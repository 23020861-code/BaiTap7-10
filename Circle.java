public class Circle extends Shape {
    private double radius;

    public Circle(Point centerPoint, double radius) {
        super(centerPoint);
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public String getDetail() {
        return "Circle [radius=" + radius + ", center=" + centerPoint +
                ", area=" + getArea() + "]";
    }
}
