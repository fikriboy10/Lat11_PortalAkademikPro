CREATE DATABASE IF NOT EXISTS db_ft_unigal_pro;
USE db_ft_unigal_pro;

CREATE TABLE IF NOT EXISTS tb_users (
    username VARCHAR(30) PRIMARY KEY,
    password VARCHAR(60) NOT NULL,
    nama_lengkap VARCHAR(100) NOT NULL,
    role ENUM('Admin', 'Dosen') NOT NULL
);

CREATE TABLE IF NOT EXISTS tb_prodi (
    kode_prodi VARCHAR(10) PRIMARY KEY,
    nama_prodi VARCHAR(60) NOT NULL,
    kaprodi VARCHAR(80) NOT NULL
);

CREATE TABLE IF NOT EXISTS tb_mahasiswa (
    nim VARCHAR(15) PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    kode_prodi VARCHAR(10) NOT NULL,
    angkatan INT NOT NULL,
    CONSTRAINT fk_mhs_prodi FOREIGN KEY (kode_prodi)
        REFERENCES tb_prodi(kode_prodi)
        ON UPDATE CASCADE ON DELETE RESTRICT
);

INSERT IGNORE INTO tb_users VALUES
('admin', 'admin123', 'Administrator FT UNIGAL', 'Admin'),
('dosen', 'dosen123', 'Dosen Sistem Informasi', 'Dosen');

INSERT IGNORE INTO tb_prodi VALUES
('SI', 'Sistem Informasi', 'Kaprodi Sistem Informasi'),
('TI', 'Teknik Industri', 'Kaprodi Teknik Industri'),
('TS', 'Teknik Sipil', 'Kaprodi Teknik Sipil'),
('TM', 'Teknik Mesin', 'Kaprodi Teknik Mesin');

INSERT IGNORE INTO tb_mahasiswa VALUES
('202601001', 'Rizky Pratama', 'SI', 2026),
('202602002', 'Nadia Putri', 'TI', 2026),
('202603003', 'Bagas Wijaya', 'TS', 2025),
('202604004', 'Ilham Saputra', 'TM', 2025);
