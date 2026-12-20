


public class Express extends Pengiriman {

    public Express() {
        super("Express");
    }

    @Override
    public int hitungBiaya(int berat) {
        return (berat * 20000) + 5000;
    }

    @Override
    public int getTarifPerKg() {
        return 20000;
    }

    @Override
    public int getBiayaTambahan() {
        return 5000;
    }
}
