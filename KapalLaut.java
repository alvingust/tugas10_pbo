public class KapalLaut extends Kendaraan {
    String nama, jenis;

    public KapalLaut(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("Kapal Laut: " + nama + ", Jenis: " + jenis + ", Model: " + model);
    }
}
