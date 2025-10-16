package org.example;

import java.util.Scanner;

public class Bai8_GiaiBaiTap07 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap vao thang: ");
        int thang  = scanner.nextInt();
        if (thang == 1 || thang == 3 || thang == 5 || thang ==7 ||thang == 8 || thang == 10 || thang ==12){
            System.out.println("Thang do co 31 ngay");
        } else if (thang == 2) {
            System.out.println("Nhap them nam: ");
            int nam = scanner.nextInt();
            if ((nam % 4 == 0 && nam % 100 != 0) || (nam % 400 == 0)){
                System.out.println("nam nhuan co 29 ngay");
            }else {
                System.out.println("nam khong nhuan co 28 ngay");
            }
        }else {
            System.out.println("Thang do co 30 ngay");
        }
    }
}
