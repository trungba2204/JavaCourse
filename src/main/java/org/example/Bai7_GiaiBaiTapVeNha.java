package org.example;

import java.util.Scanner;

public class Bai7_GiaiBaiTapVeNha {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap vao chieu dai a: ");
        float a = scanner.nextFloat();
        System.out.println("Nhap vao chieu rong b:");
        float b = scanner.nextFloat();

        //cong thuc tinh chu vi va dien tich hinh chu nhat
        float cv = (a+b)*2;
        float dt = a*b;

        System.out.println("Chu vi hinh chu nhat la: " + cv);
        System.out.println("Dien tich hinh chu nhat la: " + dt);
    }
}
