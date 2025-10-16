package org.example;

import java.util.Scanner;

public class Bai11_ViDuThucHanh {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap vao so n: ");
        int n = scanner.nextInt();
        while (n < 1 || n > 99){
            System.out.println("Nhap lai n, n chi duoc phep tu 1-99");
             n = scanner.nextInt();
        }
        System.out.println("Ban da nhap xong n = " + n);
    }
}
