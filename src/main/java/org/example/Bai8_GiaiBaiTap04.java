package org.example;

import java.util.Scanner;

public class Bai8_GiaiBaiTap04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap vao tong 2 so: ");
        float tong = scanner.nextFloat();
        System.out.println("Nhap vao hieu 2 so: ");
        float hieu = scanner.nextFloat();

        System.out.println("gia tri x = " + ((tong + hieu) / 2));
        System.out.println("gia tri y = " + ((tong - hieu) / 2));
    }
}
