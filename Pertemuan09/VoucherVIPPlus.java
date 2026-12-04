// MULTILEVEL INHERITANCE
class VoucherVIPPlus extends VoucherVIP
        implements Promo {

    public VoucherVIPPlus(String nama, int durasi, double harga) {
        super(nama, durasi, harga);
    }

    public void tampilkanFasilitas() {
        System.out.println("Fasilitas: Prioritas Kecepatan Internet");
    }

    @Override
    public void tampilkanPromo() {
        System.out.println("Promo: Diskon khusus VIP Plus");
    }
}