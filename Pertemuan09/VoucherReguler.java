// HIERARCHICAL INHERITANCE
class VoucherReguler extends Voucher {

    public VoucherReguler(String nama, int durasi, double harga) {
        super(nama, durasi, harga);
    }

    public void tampilkanJenis() {
        System.out.println("Jenis Voucher : Reguler");
    }
}