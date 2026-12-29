LAT11_PORTALAKADEMIKPRO  (PBO Pertemuan 11)
Java Swing + MySQL Laragon, arsitektur View - DAO - MySQL

STRUKTUR
  db_ft_unigal_pro.sql        skrip database (jalankan di phpMyAdmin > tab SQL)
  nbproject/, build.xml       konfigurasi project NetBeans (Java with Ant)
  src/config/KoneksiDB.java
  src/model/UserSession.java, Prodi.java, Mahasiswa.java
  src/dao/AuthDAO.java, MahasiswaDAO.java
  src/view/FormLoginDB.java      + FormLoginDB.form
  src/view/FormMahasiswaPro.java + FormMahasiswaPro.form

CARA MENJALANKAN
1. Laragon: Start All (Apache + MySQL port 3306 aktif).
2. http://localhost/phpmyadmin (root, password kosong) > tab SQL >
   tempel isi db_ft_unigal_pro.sql > Go.
3. NetBeans: File > Open Project > pilih folder Lat11_PortalAkademikPro.
4. Klik kanan folder Libraries > Add JAR/Folder... > pilih
   mysql-connector-j-x.x.x.jar  (WAJIB, tanpa ini koneksi gagal).
5. Buka FormLoginDB.java > Run File (Shift+F6), atau Run Project (F6).

AKUN UJI
  admin / admin123  -> semua fitur aktif
  dosen / dosen123  -> Simpan/Ubah/Hapus nonaktif; cari, CSV, cetak aktif

FITUR
  - Login via tb_users (AuthDAO)
  - JComboBox<Prodi> dimuat dari tb_prodi
  - Tabel hasil INNER JOIN tb_mahasiswa + tb_prodi
  - CRUD lengkap (UPDATE/DELETE memakai WHERE nim = ?, NIM dikunci saat Ubah,
    konfirmasi sebelum Hapus)
  - Pencarian real-time (LIKE ?) pada event keyReleased
  - Ekspor CSV (JFileChooser + BufferedWriter), pemisah titik koma (;)
  - Cetak laporan (JTable.print)
