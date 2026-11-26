# Hogwarts Student Database

## Deskripsi
Program ini merupakan aplikasi Java sederhana yang dibuat untuk latihan materi Thread dan Database. Program menggunakan tampilan Java Swing dengan tema Hogwarts.

Aplikasi ini digunakan untuk mengelola data siswa Hogwarts yang tersimpan di database MySQL.

## Fitur
- **Tampilkan Data:** Menampilkan data siswa dari database.
- **Tambah Data:** Menambahkan data siswa baru.
- **Ubah Data:** Mengubah data siswa yang sudah ada.
- **Hapus Data:** Menghapus data siswa.


## Penerapan Thread
Program ini menggunakan `implements Runnable` untuk menjalankan proses database menggunakan thread terpisah.

Ketika tombol ditekan, tombol akan dinonaktifkan sementara dan status akan menampilkan proses yang sedang berjalan. Setelah proses database selesai, tampilan tabel diperbarui menggunakan `SwingUtilities.invokeLater()`.


## Screenshot

### Tampilan Data Siswa
![Tampilan Data](screenshot/tampilkan.png)

### Tambah Data Siswa
![Tambah Data](screenshot/tambah_data.png)

### Hapus Data Siswa
![Screenshot Ketiga](screenshot/hapus_data.png)

## Database
Database yang digunakan bernama `db_thread` dengan tabel `siswa`.

Tabel siswa memiliki kolom:
- `id`
- `nama`
- `asrama`
- `tahun`
