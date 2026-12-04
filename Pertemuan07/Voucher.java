public class Voucher {

    // Atribut objek disimpan sebagai bagian dari objek
    // Voucher di heap memory.
    private String nama;
    private int durasi;
    private double harga;

    // Constructor:
    // Dipanggil saat objek Voucher dibuat menggunakan new.
    public Voucher(String nama, int durasi, double harga) {

        // Reference Variables:
        // Parameter nama merupakan referensi ke objek String.
        // this.nama menunjuk atribut milik objek Voucher.
        this.nama = nama;

        // Simple Variables:
        // durasi dan harga merupakan nilai primitif.
        this.durasi = durasi;
        this.harga = harga;
    }

    // Getter: mengambil nilai atribut objek.
    public String getNama() {
        return nama;
    }

    public int getDurasi() {
        return durasi;
    }

    public double getHarga() {
        return harga;
    }

    // Setter: mengubah nilai atribut objek.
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