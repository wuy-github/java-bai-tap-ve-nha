package edu.uth.Model;

import edu.uth.service.INhanvienFactory;


public class NhanvienFactory implements INhanvienFactory {
    @Override
    public Nhanvien createNhanvien(String loaiNV, String maso, String hoten, double luongCB) {
        Nhanvien nv ;
        switch (loaiNV){
            case "lTV":
                nv = new Laptrinhvien(maso, hoten, luongCB);
                break;
            case "KTV":
                nv = new Ketoanvien(maso,hoten,luongCB);
                break;
            case "NVKT":
                nv = new NhanvienKiemthu(maso,hoten,luongCB);
                break;


            default:
                nv = new ChuyenvienPhantich(maso,hoten,luongCB);
                break;
        }
        return nv;
    }

    @Override
    public Nhanvien createNhanvien(String loaiNV) {
        Nhanvien nv ;
        switch (loaiNV){
            case "lTV":
                nv = new Laptrinhvien();
                break;
            case "KTV":
                nv = new Ketoanvien();
                break;
            case "NVKT":
                nv = new NhanvienKiemthu();
                break;
            default:
                nv = new ChuyenvienPhantich();
                break;
        }
        return nv;
    }
}

