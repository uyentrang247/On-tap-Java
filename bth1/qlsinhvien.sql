CREATE DATABASE qlsinhvien;

USE qlsinhvien;

CREATE TABLE sinhvien(
    maSV BIGINT PRIMARY KEY,
    hoTen VARCHAR(100),
    ngaySinh DATE,
    nganhDaoTao VARCHAR(10),
    dtb DOUBLE,
    lopSinhHoat VARCHAR(20)
);