

public class Reguler extends Pengiriman {

    public Reguler() {
        super("Reguler");
    }

    @Override
    public int hitungBiaya(int berat) {
        return berat * 10000;
    }

    @Override
    public int getTarifPerKg() {
        return 10000;
    }

    @Override
    public int getBiayaTambahan() {
        return 0;
    }
}
