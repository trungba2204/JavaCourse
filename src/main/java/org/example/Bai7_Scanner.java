package org.example;

import java.util.Scanner;

public class Bai7_Scanner {
    public static void main(String[] args) {
        //Scanner là để đọc dữ liệu người dùng nhập vào
        //Khoi tao 1 doi tuong scanner
        Scanner scanner = new Scanner(System.in);

//        //cho phep nhap chuoi
//        System.out.println("Moi nhap vao mat khau cap 1: ");
//        String mk1 = scanner.nextLine();
//        System.out.println("Mat khau cap 1 la: " + mk1);
//
//
//        //nhap so nguyen
//        System.out.println("Nhap vao 1 so nguyen: ");
//        int songuyen = scanner.nextInt();
//        System.out.println("So nguyen la: " +  songuyen);
//
//        //nhap float
//        System.out.println("Nhap so thuc float: ");
//        float sothuc = scanner.nextFloat();
//        System.out.println("So thuc la: " + sothuc);
//
//        //nhap chuoi bi loi
//        System.out.println("Nhap mat khau cap 2: ");
//        String mk2 = scanner.nextLine();
//        System.out.println("Mat khau cap 2: " + mk2);

        //Khai báo riêng các đối tượng cho mỗi lần nhập.

        //nhap chuoi
        System.out.println("Moi cu nhap ten:" );
        String ten = new Scanner(System.in).nextLine();
        System.out.println("Ten cu la: " + ten);

        //nhap so nguyen
        System.out.println("Moi cu nhap tuoi:");
        int tuoi = new Scanner(System.in).nextInt();
        System.out.println("Tuoi cu la: " + tuoi);

        //nhap chuoi
        System.out.println("Moi cu nhap gioi tinh: ");
        String gioiTinh = new Scanner(System.in).nextLine();
        System.out.println("Gioi tinh cua cu la: " + gioiTinh);

        //nhap float
        System.out.println("Moi cu nhap chieu cao: ");
        float chieuCao = new Scanner(System.in).nextFloat();
        System.out.println("Chieu cao cua cu la: " + chieuCao);

        //nhap chuoi
        System.out.println("Moi cu nhap gioi tinh 2: ");
        String gioiTinh2 = new Scanner(System.in).nextLine();
        System.out.println("Gioi tinh 2 cua cu la: " + gioiTinh2);

    }
}
