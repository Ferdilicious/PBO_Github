# LAPORAN PRAKTIKUM PBO
# PERTEMUAN 11 – EXCEPTION HANDLING JAVA

## Identitas Mahasiswa
- **Nama:** Ahmad Ferdiyansah
- **NIM:** 20250801065
- **Mata Kuliah:** Pemrograman Berorientasi Objek (PBO)
- **Pertemuan:** 11
- **Materi:** Exception Handling

---

## A. Deskripsi

Exception Handling merupakan mekanisme dalam bahasa pemrograman Java yang digunakan untuk menangani kesalahan ketika program dijalankan. Dengan Exception Handling, program dapat mengatasi kesalahan tanpa harus langsung berhenti secara tidak terkendali.

## B. Tujuan Praktikum

1. Memahami konsep Exception Handling pada Java.
2. Memahami penggunaan try, catch, dan finally.
3. Mengetahui berbagai jenis exception.
4. Memahami penggunaan throw dan throws.
5. Mampu membuat program yang dapat menangani kesalahan input dan proses perhitungan.

---

# C. Jawaban Latihan

## SOAL 1 – Tebak Output (Try, Catch, Finally)

### Kode Program

```java
public class Soal1 {
    public static void main(String[] args) {
        int[] angka = {10, 20, 30};

        try {
            System.out.println("A");
            System.out.println(angka[3]);
            System.out.println("B");

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");

        } finally {
            System.out.println("D");
        }

        System.out.println("E");
    }
}
```

### Output

```text
A
C
D
E
```

### Penjelasan

Program menampilkan A terlebih dahulu. Ketika mengakses angka[3], terjadi ArrayIndexOutOfBoundsException karena indeks array hanya tersedia dari 0 sampai 2. Oleh karena itu, B tidak ditampilkan dan program langsung masuk ke catch untuk menampilkan C. Selanjutnya finally menampilkan D dan program melanjutkan perintah untuk menampilkan E.

---

## SOAL 2 – Identifikasi Jenis Exception

### Kode Program

```java
public class Soal2 {
    public static void main(String[] args) {

        // 1. ArithmeticException
        try {
            int hasil = 15 / 0;
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException");
        }

        // 2. NullPointerException
        try {
            String nama = null;
            System.out.println(nama.length());
        } catch (NullPointerException e) {
            System.out.println("NullPointerException");
        }

        // 3. NumberFormatException
        try {
            int nilai = Integer.parseInt("sepuluh");
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException");
        }

        // 4. ArrayIndexOutOfBoundsException
        try {
            int[] data = {1, 2};
            System.out.println(data[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException");
        }
    }
}
```

### Output

```text
ArithmeticException
NullPointerException
NumberFormatException
ArrayIndexOutOfBoundsException
```

### Penjelasan

1. ArithmeticException terjadi karena pembagian bilangan dengan nol.
2. NullPointerException terjadi karena memanggil method pada variabel yang bernilai null.
3. NumberFormatException terjadi karena teks tidak dapat dikonversi menjadi integer.
4. ArrayIndexOutOfBoundsException terjadi karena mengakses indeks array di luar batas.

---

## SOAL 3 – Cari dan Perbaiki Bug (Debugging)

### Kode Program yang Sudah Diperbaiki

```java
import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();

                System.out.println("Umur: " + umur);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
                sc.next();

            } catch (Exception e) {
                System.out.println("Terjadi error lain.");
                break;
            }
        }

        sc.close();
    }
}
```

### Contoh Output

```text
Masukkan umur: abc
Harus berupa angka!
Masukkan umur: 20
Umur: 20
```

### Penjelasan

Terdapat dua kesalahan pada kode awal, yaitu urutan catch yang salah dan tidak adanya penanganan input yang tidak sesuai. Catch dengan InputMismatchException harus diletakkan sebelum catch Exception. Selain itu, sc.next() digunakan untuk membuang input yang salah agar program dapat meminta input kembali.

---

## SOAL 4 – Penggunaan Throw dan Throws

### Kode Program

```java
public class Soal4 {

    public static void tarikSaldo(int saldo, int jumlah)
            throws Exception {

        if (jumlah <= 0) {
            throw new Exception(
                "Jumlah penarikan harus lebih dari 0"
            );
        }

        if (jumlah > saldo) {
            throw new Exception(
                "Saldo tidak mencukupi"
            );
        }

        System.out.println(
            "Penarikan berhasil. Sisa saldo: "
            + (saldo - jumlah)
        );
    }

    public static void main(String[] args) {

        try {
            tarikSaldo(50000, 100000);

        } catch (Exception e) {
            System.out.println(
                "Error: " + e.getMessage()
            );
        }
    }
}
```

### Output

```text
Error: Saldo tidak mencukupi
```

### Penjelasan

Method tarikSaldo digunakan untuk memeriksa proses penarikan saldo. Throw digunakan untuk melempar exception ketika jumlah penarikan tidak valid atau saldo tidak mencukupi. Throws digunakan untuk mendeklarasikan bahwa method dapat menghasilkan exception. Blok try-catch digunakan untuk menangani kesalahan tersebut.

---

## SOAL 5 – Praktik Ngoding (Multi-catch + Loop + Finally)

### Kode Program

```java
import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan b: ");
                int b = sc.nextInt();

                int hasil = a / b;

                System.out.println("Hasil pembagian: " + hasil);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka!");
                sc.nextLine();

            } catch (ArithmeticException e) {
                System.out.println("Tidak bisa membagi dengan nol!");

            } finally {
                System.out.println(
                    "--- Proses pengecekan selesai ---"
                );
            }
        }

        sc.close();
    }
}
```

### Contoh Output

```text
Masukkan bilangan a: 10
Masukkan bilangan b: 0
Tidak bisa membagi dengan nol!
--- Proses pengecekan selesai ---

Masukkan bilangan a: 20
Masukkan bilangan b: 4
Hasil pembagian: 5
--- Proses pengecekan selesai ---
```

### Penjelasan

Program meminta pengguna memasukkan dua bilangan bulat. Jika input bukan angka, program menangani kesalahan menggunakan InputMismatchException. Jika bilangan kedua bernilai nol, program menangani kesalahan menggunakan ArithmeticException. Perulangan while digunakan agar pengguna dapat mencoba kembali sampai pembagian berhasil. Blok finally selalu dijalankan pada setiap percobaan.

---

# D. Kesimpulan

Berdasarkan praktikum Pertemuan 11, dapat disimpulkan bahwa Exception Handling merupakan bagian penting dalam pemrograman Java untuk menangani kesalahan saat program dijalankan.

Melalui lima latihan yang telah dikerjakan, dapat dipahami penggunaan try, catch, finally, throw, dan throws serta berbagai jenis exception yang sering terjadi. Dengan penerapan Exception Handling, program menjadi lebih terstruktur, mudah dipahami, dan mampu menangani kesalahan dengan lebih baik.

---

## E. Teknologi yang Digunakan

- Bahasa Pemrograman: Java
- IDE: NetBeans / Visual Studio Code
- JDK: Java Development Kit
- Platform: GitHub

**Praktikum Pemrograman Berorientasi Objek (PBO) – Pertemuan 11**
