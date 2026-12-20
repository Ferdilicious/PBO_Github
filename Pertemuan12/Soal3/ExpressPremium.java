


public class ExpressPremium extends Express {

    public ExpressPremium() {
        super();
    }

    @Override
    public int hitungBiaya(int berat) {
        return super.hitungBiaya(berat) + 10000;
    }

    @Override
    public int getBiayaTambahan() {
        return 15000;
    }

    @Override
    public String getNamaLayanan() {
        return "Express Premium";
    }
}
