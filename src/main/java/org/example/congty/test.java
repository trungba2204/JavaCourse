package org.example.congty;

public class test {
    public static void main(String[] args) {
       /* NhanVien nv1 = new NhanVien("nhan vien 1","bac ninh",123456);
        double luongnv1 = nv1.tinhLuong();
        System.out.println(luongnv1);*/

        //tao doi tuong nhan vien hanh chinh
        NhanVienHanhChinh nhanVienHanhChinh = new NhanVienHanhChinh("quanden","Ha Noi",010123404);
        double luonghc = nhanVienHanhChinh.tinhLuong();
        System.out.println(luonghc);

        //tao doi tuong nhan vien di ca
        NhanVienDiCa nhanVienDiCa = new NhanVienDiCa("trung","Ha Noi",1234545,1);
        double luongNvDC = nhanVienDiCa.tinhLuong();
        System.out.println(luongNvDC);
    }
}
