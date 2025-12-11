public class Universitas implements DataUniv {
    String nama = "Universitas Surya Kencana";
    String alamat = "Pasir Gede";
    String telepon = "08123-3210-3123";
    String provinsi = "Jawa Barat";
    String negara = "Indonesia";

    @Override
    public void tampilData() {
        System.out.println("Nama Universitas: " + nama);
        System.out.println("Alamat: " + alamat);
        System.out.println("Telepon: " + telepon);
        System.out.println("Provinsi: " + provinsi);
        System.out.println("Negara: " + negara);
    }
}
