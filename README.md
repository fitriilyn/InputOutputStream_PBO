# Input dan Output (I/O) Stream

Program ini mendemonstrasikan pengelolaan data menggunakan dua konsep utama dari I/O Stream di Java, yaitu:

## 1. Output Stream (Proses Menulis Data)
Bagian ini berfungsi untuk merekam data yang dimasukkan oleh pengguna (seperti merek, warna, jumlah, dan harga baju) dan menyimpannya ke dalam sebuah file eksternal (`baju.txt`). 
Komponen utama yang digunakan:
* **`FileOutputStream`**: Berperan untuk membuka jalur koneksi dari program Java menuju file tujuan.
* **`DataOutputStream`**: Berfungsi sebagai pembungkus (*wrapper*) yang memungkinkan program untuk menuliskan tipe data spesifik (misalnya menggunakan `.writeUTF()` untuk teks String, `.writeInt()` untuk angka bulat, dan `.writeDouble()` untuk angka desimal) agar tersimpan dengan format yang benar di dalam file.

## 2. Input Stream (Proses Membaca Data)
Bagian ini berfungsi sebaliknya, yaitu mengambil data yang sudah tersimpan di dalam file (`baju.txt`) untuk ditampilkan kembali ke layar konsol program.
Komponen utama yang digunakan:
* **`FileInputStream`**: Berperan untuk membuka jalur koneksi agar program Java bisa membaca isi dari file sumber tersebut.
* **`DataInputStream`**: Berfungsi untuk membaca dan menerjemahkan data dari file kembali ke dalam tipe data aslinya (String, Integer, Double) sesuai dengan urutan saat data tersebut ditulis. Data yang berhasil dibaca kemudian dicetak ke layar.
