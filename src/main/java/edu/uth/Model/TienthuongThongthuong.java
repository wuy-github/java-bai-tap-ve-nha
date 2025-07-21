package edu.uth.Model;

import edu.uth.service.ITienThuong;

public class TienthuongThongthuong implements ITienThuong {
    @Override
    public double tinhTienThuong(double luongCB) {
        return (luongCB *0.02);
    }
}
