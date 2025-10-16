package org.example.enums;

import java.util.ArrayList;

public class test {
    public static void main(String[] args) {
        //kiem tra thu tu cac gia tri enum
        System.out.println(XepLoai.kha.ordinal());
        System.out.println(XepLoai.yeu.ordinal());

        //tao list danh sach
        ArrayList<SinhVien> ds = new ArrayList<>();
        //tao doi tuong sinh vien
        SinhVien sv1 = new SinhVien(1,"Nguyen Minh Quan",9.5);
        SinhVien sv2 = new SinhVien(2,"Nguyen Minh Hieu",6.5);
        SinhVien sv3 = new SinhVien(3,"Nguyen Minh Trung",3.0);

        //add sinh vien vao danh sach list
        ds.add(sv1);
        ds.add(sv2);
        ds.add(sv3);
        for (SinhVien sinhVien : ds){
            System.out.println(sinhVien);
        }
    }
}
