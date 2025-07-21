package edu.uth.Model;

import edu.uth.service.ITienThuong;

 public class TienthuongNgoaigio implements ITienThuong {//ke thua tu interface thi dung implement

    @Override
    public double tinhTienThuong(double luongCB) {
        return (luongCB*0.1);
    }
}
