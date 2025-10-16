package org.example;

import java.util.Scanner;

public class Bai9_GiaiBaiTap09 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap vao thang");
        int thang = scanner.nextInt();
        if (thang < 4){
            System.out.println("Quy 1");
        } else if (thang >= 4 && thang < 7) {
            System.out.println("Quy 2");
        } else if (thang >= 7 && thang < 10) {
            System.out.println("Quy 3");
        } else {
            System.out.println("Quy 4");
        }
    }
}
