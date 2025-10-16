package org.example;

import java.util.Scanner;

public class Bai8_GiaiBaiTap06 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("nhap vao 1 nam duong lich: ");
        int nam = scanner.nextInt();
        if ((nam % 4 == 0 && nam % 100 != 0) || (nam % 400 == 0) ){
            System.out.println("Do la nam nhuan");
        }else {
            System.out.println("Do khong phai la nam nhuan");
        }
    }
}
