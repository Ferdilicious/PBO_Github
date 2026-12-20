

public abstract class Pengiriman {

    protected String namaLayanan;

    public Pengiriman(String namaLayanan) {
        this.namaLayanan = namaLayanan;
    }

    public abstract int hitungBiaya(int berat);

    public abstract int getTarifPerKg();

    public abstract int getBiayaTambahan();

    public String getNamaLayanan() {
        return namaLayanan;
    }
}
