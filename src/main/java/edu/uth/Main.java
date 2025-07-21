package edu.uth;

import edu.uth.Model.*;
import edu.uth.service.INhanvienFactory;


public class Main {
    public static void main(String[] args) {

        INhanvienFactory factory = new NhanvienFactory();
        Nhanvien ltv = factory.createNhanvien("lTV", "LTV01", "Nguyen Van A", 20000000);

        System.out.println("Nhan vien: " + ltv.getHoten());
        System.out.println("Luong co ban: " + ltv.getLuongCB());
        System.out.println("Tien thuong: " + ltv.getTienthuong());
    }
}