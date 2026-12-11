# PERTEMUAN 3
## Control Statement pada Java

### 1. Deskripsi
Pada pertemuan ketiga, praktikum membahas tentang Control Statement atau pernyataan kontrol dalam bahasa pemrograman Java.

Control Statement digunakan untuk mengatur alur jalannya program berdasarkan kondisi tertentu. Pada praktikum ini digunakan percabangan `if`, `else if`, dan `else` untuk menghasilkan keputusan berdasarkan input dari pengguna.

### 2. Tujuan Praktikum
- Memahami penggunaan Control Statement dalam Java.
- Memahami penggunaan percabangan if-else.
- Menentukan bilangan terbesar dari dua bilangan.
- Menentukan bilangan ganjil atau genap.
- Membuat program perhitungan diskon.
- Menentukan nama hari berdasarkan kode angka.

### 3. Materi Praktikum

#### A. If, Else If, dan Else

`if` digunakan untuk memeriksa suatu kondisi. `else if` digunakan untuk memeriksa kondisi tambahan, sedangkan `else` dijalankan apabila kondisi sebelumnya tidak terpenuhi.

#### B. Operator Modulus (%)

Operator modulus digunakan untuk mendapatkan sisa hasil pembagian. Operator ini dapat digunakan untuk menentukan apakah suatu bilangan termasuk ganjil atau genap.

#### C. Operator Aritmatika

Operator aritmatika digunakan untuk melakukan perhitungan seperti penjumlahan, pengurangan, perkalian, dan pembagian.

### 4. Latihan Praktikum

#### Latihan 1: Menentukan Bilangan Terbesar

**Deskripsi:**

Membuat program untuk membandingkan dua bilangan dan menentukan bilangan yang lebih besar menggunakan percabangan if-else.

**Contoh Output:**

```text
Masukkan bilangan pertama: 10
Masukkan bilangan kedua: 5
10 lebih besar dari 5
```

**Penjelasan:**

Program menerima dua input bilangan menggunakan Scanner dengan tipe data int. Selanjutnya, program membandingkan kedua bilangan menggunakan if, else if, dan else untuk menentukan apakah bilangan pertama lebih besar, lebih kecil, atau sama dengan bilangan kedua.

#### Latihan 2: Menentukan Bilangan Ganjil atau Genap

**Deskripsi:**

Membuat program untuk menentukan apakah sebuah bilangan termasuk ganjil atau genap menggunakan operator modulus dan percabangan if-else.

**Contoh Output:**

```text
Masukkan sebuah bilangan: 4
4 adalah bilangan Genap
```

**Penjelasan:**

Program menggunakan operator `% 2` untuk memeriksa sisa pembagian suatu bilangan dengan 2. Jika hasilnya 0, maka bilangan tersebut genap. Jika tidak, maka bilangan tersebut ganjil.

#### Latihan 3: Program Pemberian Diskon

**Deskripsi:**

Membuat program untuk menghitung diskon berdasarkan jumlah pembelian tertentu.

**Ketentuan:**
- Jika total pembelian minimal Rp50.000, pengguna mendapatkan diskon 10%.
- Jika total pembelian kurang dari Rp50.000, pengguna tidak mendapatkan diskon.

**Contoh Output:**

```text
Masukkan jumlah pembelian: 150000
Total belanja: 150000.0
Diskon: 15000.0
Total bayar: 135000.0
```

**Penjelasan:**

Program menggunakan tipe data double untuk menyimpan jumlah pembelian dan hasil perhitungan. Jika total pembelian mencapai Rp50.000 atau lebih, program menghitung diskon sebesar 10%. Selanjutnya, total pembayaran dihitung dengan mengurangi jumlah pembelian dengan diskon.

#### Latihan 4: Menentukan Nama Hari

**Deskripsi:**

Membuat program untuk menampilkan nama hari berdasarkan kode angka dari 0 sampai 6.

**Ketentuan:**

| Kode | Nama Hari |
|---|---|
| 0 | Minggu |
| 1 | Senin |
| 2 | Selasa |
| 3 | Rabu |
| 4 | Kamis |
| 5 | Jumat |
| 6 | Sabtu |

**Contoh Output:**

```text
Pilih hari (0-6): 5
Jumat
```

**Penjelasan:**

Program menerima input angka dari pengguna menggunakan Scanner. Kemudian, angka tersebut diperiksa menggunakan if-else if-else untuk menentukan nama hari yang sesuai. Jika angka di luar rentang 0 sampai 6, program menampilkan pesan bahwa pilihan tidak valid.

### 5. Tools yang Digunakan
- Bahasa Pemrograman: Java
- Editor: Visual Studio Code
- JDK (Java Development Kit)
- Scanner untuk menerima input pengguna.

### 6. Kesimpulan

Berdasarkan praktikum pertemuan ketiga, dapat disimpulkan bahwa Control Statement merupakan bagian penting dalam pemrograman Java karena digunakan untuk mengatur alur program berdasarkan kondisi tertentu.

Melalui empat latihan yang dikerjakan, dapat dipahami penerapan percabangan if-else dalam membandingkan bilangan, menentukan bilangan ganjil atau genap, menghitung diskon pembelian, serta menentukan nama hari berdasarkan kode angka.

Dengan praktikum ini, pemahaman mengenai penggunaan kondisi dan pengambilan keputusan dalam bahasa pemrograman Java menjadi lebih baik.