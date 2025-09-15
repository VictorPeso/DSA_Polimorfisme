public class Rectangle extends Shape {
    private final double L1;
    private final double L2;

    public Rectangle (double L1, double L2) {
        this.L1 = L1;
        this.L2 = L2;
    }

    @Override
    public double area() {
        return L1*L2;
    }
}
