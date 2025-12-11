public class Pesawat extends Kendaraan {
    String nama, jenis;

    public Pesawat(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("Pesawat: " + nama + ", Jenis: " + jenis + ", Model: " + model);
    }
}
