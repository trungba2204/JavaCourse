package org.example;

import java.util.Scanner;

public class Bai14_GiaiBaiTap14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap vao so n: ");
        int n = scanner.nextInt();
        int tong = 0;
        if (n % 2 != 0){
            for (int i = 1; i <= n;i+=2){
                if (i == 3)
                    continue;
                else
                    tong += i;

            }
            System.out.println("tong = " + tong);
        }else {
            System.out.println("Khong tinh so chan");
        }

    }
}
