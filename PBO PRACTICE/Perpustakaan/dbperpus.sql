CREATE DATABASE IF NOT EXISTS dbperpus;
USE dbperpus;

CREATE TABLE kategori (
  idkategori INT(11) NOT NULL AUTO_INCREMENT PRIMARY KEY,
  nama VARCHAR(255),
  keterangan VARCHAR(255)
);

CREATE TABLE anggota (
  idanggota INT(11) NOT NULL AUTO_INCREMENT PRIMARY KEY,
  nama VARCHAR(255),
  alamat VARCHAR(255),
  telepon VARCHAR(25)
);

CREATE TABLE buku (
  idbuku INT(11) NOT NULL AUTO_INCREMENT PRIMARY KEY,
  idkategori INT(11),
  judul VARCHAR(255),
  penerbit VARCHAR(255),
  penulis VARCHAR(255)
);

CREATE TABLE peminjaman (
  idpeminjaman INT(11) NOT NULL AUTO_INCREMENT PRIMARY KEY,
  idanggota INT(11),
  idbuku INT(11),
  tanggalpinjam DATE,
  tanggalkembali DATE
);
