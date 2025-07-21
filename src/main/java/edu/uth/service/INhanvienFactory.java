package edu.uth.service;

import edu.uth.Model.Nhanvien;

public interface INhanvienFactory {
    public Nhanvien createNhanvien (String loaiNV, String maso , String hoten, double luongCB);
    public Nhanvien createNhanvien (String loaiNV);

}
