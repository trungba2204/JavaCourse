package org.example;

import java.util.Scanner;

public class Bai8_GiaiBaiTap08 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap vao so a");
        int a = scanner.nextInt();
        System.out.println("Nhap vao so b");
        int b = scanner.nextInt();
        System.out.println("Nhap vao so c");
        int c = scanner.nextInt();

        double pt = Math.pow(b,2) - 4*a*c;

        if (pt > 0){
            System.out.println("Phuong trinh co 2 n1ghiem x1 = " + ((-b + Math.sqrt(pt)) / 2*a) + " va x2 = " + ((-b - Math.sqrt(pt)) /2*a));
        } else if (pt == 0) {
            System.out.println("Phuong trinh co nghiem kep x1 = x2 = " + (-b/2*a));
        }else {
            System.out.println("Phuong trinh vo nghiem");
        }
    }
}
