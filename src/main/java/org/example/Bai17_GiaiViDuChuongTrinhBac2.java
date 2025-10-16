package org.example;

import java.util.Scanner;

public class Bai17_GiaiViDuChuongTrinhBac2 {
    public static void main(String[] args) {
        String kq = giaiPhuongTrinhBac2(3,2,3);
        System.out.println(kq);

        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap vao so a: ");
        double a = scanner.nextDouble();
        System.out.println("Nhap vao so b: ");
        double b = scanner.nextDouble();
        System.out.println("Nhap vao so c: ");
        double c = scanner.nextDouble();

        String kq1 = giaiPhuongTrinhBac2(a,b,c);
        System.out.println(kq1);
    }

    //ham giai phuong trinh bac 2
    public static String giaiPhuongTrinhBac2(double a,double b, double c){
        //neu a = 0 thi phuong trinh tro thanh phuong trinh bac nhat bx + c = 0
        if (a == 0){
            if (b == 0 && c == 0){
                return "phuong trinh bac nhat vo so nghiem";
            }else if (b == 0 && c != 0){
                return "phuong trinh bac nhat vo nghiem";
            }else {
                return "phuong trinh co nghiem" + (-c/b);
            }
        }
        else {
            //giai phuong trinh bac 2
            double delta = Math.pow(b,2) * (4 * a * c);
            if (delta < 0){
                return "Phuong trinh bac 2 vo nghiem";
            }else if (delta == 0){
                double x = -b/(2*a);
                return "Phuong trinh bac 2 co nghiem kep" + x;
            }else {
                double x1 = (-b+Math.sqrt(delta))/(2*a);
                double x2 = (-b-Math.sqrt(delta))/(2*a);
                return "Phuong trinh bac 2 co 2 nghiem phan biet " + x1 + "x2 = " + x2;
            }
        }
    }
}
