package org.example;

import java.util.Scanner;

public class Bai17_GiaiBaiTap19 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap vao so a: ");
        int a = scanner.nextInt();
        System.out.println("Nhap vao so b: ");
        int b = scanner.nextInt();
        System.out.println("Nhap vao phep tinh");
        String phepTinh = new Scanner(System.in).nextLine();
        nhapCacPheptinh(a,b,phepTinh);
    }

    public static void nhapCacPheptinh(int a,int b,String phepTinh){
        if (phepTinh.equals("+")){
            int kq = a + b;
            System.out.println("Ket qua = " + kq);
        }else if (phepTinh.equals("-")){
            int kq1 = a - b;
            System.out.println("Ket qua = " + kq1);
        }else if (phepTinh.equals("*")){
            int kq2 = a * b;
            System.out.println("Ket qua = " + kq2);
        }else if (phepTinh.equals("/")){
            if (b == 0){
                System.out.println("Khong chia duoc ma oi");
            }else {
                int kq3 = a / b;
                System.out.println("ket qua = " + kq3);
            }
        }else {
            System.out.println("Nhap lai lan nua di, nhap sai roi!");
        }
    }
}
