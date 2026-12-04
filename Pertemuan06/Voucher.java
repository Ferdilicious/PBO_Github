public class Voucher {

    // Reference Variables: atribut nama bertipe String.
    // Simple Variables: atribut durasi dan harga.
    private String nama;
    private int durasi;
    private double harga;

    // Constructor: dipanggil ketika objek dibuat menggunakan new.
    public Voucher(String nama, int durasi, double harga) {
        this.nama = nama;
        this.durasi = durasi;
        this.harga = harga;
    }

    // Getter
    public String getNama() {
        return nama;
    }

    public int getDurasi() {
        return durasi;
    }

    public double getHarga() {
        return harga;
    }

    // Setter
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setDurasi(int durasi) {
        this.durasi = durasi;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }
}