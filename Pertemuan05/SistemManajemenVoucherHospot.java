//Pertemuan 1 : Introducing to OOP 
//Pertemuan 2 : Tipe data, variabel, method, ekspresi  
//Pertemuan 3 : control statment 
//Pertemuan 4 : Function dan parameter 
import java.util.Scanner; 
  
public class SistemManajemenVoucherHospot { 
    // Function untuk menghitung harga voucher 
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
    // Function untuk menghitung durasi voucher 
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
    // Function untuk menambahkan durasi 
    public static int tambahDurasi(int durasiAwal, int tambahan) { 
        return durasiAwal + tambahan; 
    } 
    // Function untuk menampilkan detail transaksi 
    public static void tampilkanVoucher( 
            String nama, int durasi, double harga) { 
 
        System.out.println("==================================="); 
        System.out.println("         DETAIL TRANSAKSI          "); 
        System.out.println("==================================="); 
        System.out.println("Nama Pengguna : " + nama); 
        System.out.println("Durasi Voucher: " + durasi + " jam"); 
        System.out.println("Total Harga   : Rp" + harga); 
    } 
 
    public static void main(String[] args) { 
 
        // Tipe data dan variabel 
        String nama; 
        String lanjut; 
        int pilihan; 
        int pilihanTambah; 
        int durasi; 
        int durasiTambah; 
        double harga; 
        double hargaTambah; 
 
        Scanner input = new Scanner(System.in); 
 
        System.out.print("Masukkan nama pengguna: "); 
        nama = input.nextLine(); 
 
        System.out.println("==================================="); 
        System.out.println("          VOUCHER HOTSPOT          "); 
        System.out.println("==================================="); 
        System.out.println("1. Rp5.000  - 2 Jam"); 
        System.out.println("2. Rp8.000  - 6 Jam"); 
        System.out.println("3. Rp10.000 - 8 Jam"); 
        System.out.println("4. Rp12.000 - 10 Jam"); 
        System.out.println("==================================="); 
        System.out.print("Pilih voucher awal (1-4): "); 
 
        pilihan = input.nextInt(); 
 
        // untuk menghitung voucher awal 
        durasi = hitungDurasi(pilihan); 
        harga = hitungHarga(pilihan); 
 
        // Validasi pilihan voucher 
        if (harga > 0) { 
 
            //  untuk menampilkan detail transaksi awal 
            tampilkanVoucher(nama, durasi, harga); 
 
            // Perulangan untuk menambahkan voucher 
            do { 
                System.out.println("==================================="); 
                System.out.println("       TAMBAH DURASI VOUCHER       "); 
                System.out.println("==================================="); 
                System.out.println("0. Selesai menambah durasi"); 
                System.out.println("1. Rp5.000  - Tambahan 2 Jam"); 
                System.out.println("2. Rp8.000  - Tambahan 6 Jam"); 
                System.out.println("3. Rp10.000 - Tambahan 8 Jam"); 
                System.out.println("4. Rp12.000 - Tambahan 10 Jam"); 
                System.out.println("==================================="); 
                System.out.print("Pilih tambahan (0-4): "); 
 
                pilihanTambah = input.nextInt(); 
 
                if (pilihanTambah == 0) { 
                    break; 
                } 
                // Menghitung durasi dan harga tambahan 
                durasiTambah = hitungDurasi(pilihanTambah); 
                hargaTambah = hitungHarga(pilihanTambah); 
 
                if (hargaTambah > 0) { 
                    // Menambahkan durasi dan harga 
                    durasi = tambahDurasi(durasi, durasiTambah); 
                    harga = harga + hargaTambah; 
 
                    // Menampilkan detail transaksi terbaru 
                    tampilkanVoucher(nama, durasi, harga); 
                } else { 
                    System.out.println( 
                        "Pilihan tambahan tidak valid." 
                    ); 
                } 
            } while (true); 
 
            // Menampilkan transaksi akhir 
            System.out.println("TRANSAKSI SELESAI"); 
            tampilkanVoucher(nama, durasi, harga); 
 
        } else { 
            System.out.println("Pilihan voucher tidak valid."); 
} 
input.close(); 
}
}