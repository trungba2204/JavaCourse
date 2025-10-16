package org.example;

import java.util.Scanner;

public class Bai9_GiaiBaiTap10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap vao diem trung binh: ");
        float dtb = scanner.nextFloat();
        String traLoi = (dtb >= 8) ? "Gioi" : ((dtb < 8 && dtb >= 6.5) ? "Kha" : (dtb < 6.5 && dtb >= 5) ? "Trung Binh" : "Yeu");
        System.out.println(traLoi);
    }
}
