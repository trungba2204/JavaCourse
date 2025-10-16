package org.example.oop;

import java.util.ArrayList;
import java.util.Collections;

public class test {
    public static void main(String[] args) {
        //tao list
        ArrayList<SanPham> sanPhams = new ArrayList<>();
        //khoi tao doi tuong san pham
        SanPham sp1 = new SanPham(1,"SamSung",1050);
        SanPham sp2 = new SanPham(1,"iphone",500);
        SanPham sp3 = new SanPham(1,"Dao cam ho",800);

        //add san pham vao list
        sanPhams.add(sp1);
        sanPhams.add(sp2);
        sanPhams.add(sp3);
        //xem danh sach san pham trong list
        for (SanPham sp : sanPhams){
            System.out.println(sp);
        }

        //goi phuong thuc
        Collections.sort( sanPhams);
        System.out.println("Ds sx lai la: ");
        for (SanPham sanPham : sanPhams){
            System.out.println(sanPham);
        }
    }
}
