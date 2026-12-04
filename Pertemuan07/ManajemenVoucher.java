public class ManajemenVoucher {

    // A Typical Calling Sequence:
    // Method dipanggil, parameter diterima,
    // perhitungan dilakukan, lalu nilai dikembalikan.

    // Call Frames - Simple Variables:
    // pilihan bertipe int dan nilai kembalian bertipe double.
    public static double hitungHarga(int pilihan) {

        switch (pilihan) {
            case 1:
                return 5000;
            case 2:
                return 8000;
            case 3:
                return 10000;
            case 4:
                return 12000;
            default:
                return 0;
        }
    }

    // Call Frames - Simple Variables:
    // Parameter pilihan merupakan variabel lokal bertipe int.
    public static int hitungDurasi(int pilihan) {

        switch (pilihan) {
            case 1:
                return 2;
            case 2:
                return 6;
            case 3:
                return 8;
            case 4:
                return 10;
            default:
                return 0;
        }
    }

    // A Typical Calling Sequence:
    // Method menerima dua parameter, menjumlahkannya,
    // lalu mengembalikan hasil kepada pemanggil.
    public static int tambahDurasi(
            int durasiAwal, int tambahan) {

        // Call Frames - Simple Variables:
        // durasiAwal dan tambahan berada dalam
        // stack frame pemanggilan method ini.
        return durasiAwal + tambahan;
    }
}