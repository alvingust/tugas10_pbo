public class PersegiPanjang extends Bentuk {
    double p, l;
    public PersegiPanjang(double p, double l) { this.p = p; this.l = l; }
    @Override
    public double luas() { return p * l; }
}
