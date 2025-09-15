public class TriangleEQ extends Shape {
    private final double base;
    private final double alt;

    public TriangleEQ (double base, double alt) {
        this.base = base;
        this.alt = alt;
    }

    @Override
    public double area() {
        return base*alt/2;
    }
}
