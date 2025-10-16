package org.example;

import java.util.Scanner;

public class Bai14_GiaiBaiTap13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap so a: ");
        int a = scanner.nextInt();
        int tong = 0;
        if (a % 2 == 0){
            for (int i = 0;i <= a;i +=2){
                tong += i;
            }
            System.out.println("tong = " + tong);
        }else {
            System.out.println("toi khong tinh so le");
        }
    }
}
