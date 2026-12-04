public class Voucher {

    private String nama;
    private int durasi;
    private double harga;

    public Voucher(String nama, int durasi, double harga) {
        this.nama = nama;
        this.durasi = durasi;
        this.harga = harga;
    }

    public String getNama() {
        return nama;
    }

    public int getDurasi() {
        return durasi;
    }

    public double getHarga() {
        return harga;
    }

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

//Interface Pertama
interface Promo{
    void tampilkanPromo();
}

//Interface kedua
interface BonusDurasi{
    void tampilkanBonus();
}

//Pisah file
