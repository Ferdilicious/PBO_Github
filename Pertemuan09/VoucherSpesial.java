// MULTIPLE INHERITANCE menggunakan interface
class VoucherSpesial extends Voucher
        implements Promo, BonusDurasi {

    public VoucherSpesial(String nama, int durasi, double harga) {
        super(nama, durasi, harga);
    }

    @Override
    public void tampilkanPromo() {
        System.out.println("Promo: Diskon khusus voucher");
    }

    @Override
    public void tampilkanBonus() {
        System.out.println("Bonus: Tambahan akses internet");
    }
}