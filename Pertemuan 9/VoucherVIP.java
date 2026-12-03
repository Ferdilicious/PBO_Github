//Hierarchical Inheritence
class VoucherVIP extends Voucher {

    public VoucherVIP(String nama, int durasi, double harga) {
        super(nama, durasi, harga);
    }

    public void tampilkanJenis() {
        System.out.println("Jenis Voucher : VIP");
    }
}