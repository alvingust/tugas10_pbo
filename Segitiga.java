public class Segitiga extends Bentuk {
    double a, t;
    public Segitiga(double a, double t) { this.a = a; this.t = t; }
    @Override
    public double luas() { return 0.5 * a * t; }
}
