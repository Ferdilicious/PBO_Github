//Function
public class ManajemenVoucher {

    public static double hitungHarga(int pilihan) {
        switch (pilihan) {
            case 1: return 5000;
            case 2: return 8000;
            case 3: return 10000;
            case 4: return 12000;
            default: return 0;
        }
    }

    public static int hitungDurasi(int pilihan) {
        switch (pilihan) {
            case 1: return 2;
            case 2: return 6;
            case 3: return 8;
            case 4: return 10;
            default: return 0;
        }
    }

    public static int tambahDurasi(
            int durasiAwal, int tambahan) {
        return durasiAwal + tambahan;
    }
}
