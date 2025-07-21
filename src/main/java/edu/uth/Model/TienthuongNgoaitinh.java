package edu.uth.Model;

import edu.uth.service.ITienThuong;

class TienthuongNgoaitinh implements ITienThuong {
    @Override
    public double tinhTienThuong(double luongCB) {
        return  (luongCB*0.15);
    }
}
