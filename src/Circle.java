public class Circle  extends Shape {
    private final double radi;

    public Circle (double radi) {
        this.radi = radi;
    }

    @Override
    public double area() {
        return Math.PI*radi*radi;
    }
}
