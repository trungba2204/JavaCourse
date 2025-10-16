package org.example;

import java.util.Scanner;

public class Bai7_GiaiBaiTap {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Moi nhap vao ban kinh duong tron r:");
        double r = scanner.nextDouble();
        double cv = 2 * Math.PI * r;
        double dt = Math.PI * Math.pow(r,2);
        //xuat ket qua
        System.out.println("chu vi la: " + cv);
        System.out.println("dien tich la: " + dt);
    }
}
