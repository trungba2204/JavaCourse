package org.example.tinhdahinh;

public class Test {
    public static void main(String[] args) {
        NhanSu ns1 = new PhoPhong("quan","203323420","Ha Noi");
        //xuat luong pho phong
        System.out.println(ns1.tinhLuong(21));
        System.out.println("Luc ns1 dang lam pho phong");
        System.out.println(ns1.getTen() + ": " + ns1.getCccd());

        //thay doi chuc vu
        ns1 = new TruongPhong(ns1.getTen(), ns1.getCccd(),ns1.getQueQuan());

        System.out.println("Luc ns1 dang lam truong phong");
        System.out.println(ns1.getTen() + ": " + ns1.getCccd());
        //in luong ns1 khi lam tp
        System.out.println(ns1.tinhLuong(21));
    }
}
