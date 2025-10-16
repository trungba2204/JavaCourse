package org.example;

import org.example.truongDaiHoc.SinhVien;

public class Bai39_OOP {
    public static void main(String[] args) {
        //khoi tao doi tuong thuoc class Sinh Vien
        SinhVien sinhVien = new SinhVien("quanmom",5.0);
        sinhVien.hienThiThongTin();
        SinhVien sinhVien1 = new SinhVien("Nhi",10.0);
        sinhVien1.hienThiThongTin();
        System.out.println(sinhVien1.getDiem());
        System.out.println(sinhVien1.getHoTen());
        sinhVien1.setHoTen("My");
        sinhVien1.setDiem(70.0);
        sinhVien1.hienThiThongTin();

        //test phuong thuc co kieu tra ve
        double diemTB = sinhVien1.tinhDiemTrungBinh(100.0,70.0);
        System.out.println(diemTB);

        //test phuong thuc toString
        System.out.println(sinhVien1);
        sinhVien1.checkHopLeDiem();

        //overloading
        double testD = sinhVien1.tinhDiemTrungBinh(70,80,90);
        System.out.println(testD);

        //parameter list
        double kq = sinhVien1.tongDiem(9,9,10,12,3,45,6,6,6);
        double kq1 = sinhVien1.tongDiem(9,9,10,12,3,45,6,3556,56);
        System.out.println(kq);
        System.out.println(kq1);
    }
}
