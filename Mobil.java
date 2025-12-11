public class Mobil extends Kendaraan {
    String nama, jenis;

    public Mobil(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("Mobil: " + nama + ", Jenis: " + jenis + ", Model: " + model);
    }
}
