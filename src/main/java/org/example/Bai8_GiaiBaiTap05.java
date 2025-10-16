package org.example;

import java.util.Scanner;

public class Bai8_GiaiBaiTap05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap vao chieu cao: ");
        float chieuCao = scanner.nextFloat();
        System.out.println("Nhap vao can nang: ");
        int canNang = scanner.nextInt();
        double BMI =canNang/(Math.pow(chieuCao,2));

        System.out.println("BMI cua ban = " + BMI);
        if (BMI < 15){
            System.out.println("Than hinh qua gay");
        } else if (BMI >=15 && BMI <16) {
            System.out.println("Than hinh gay");
        } else if (BMI >=16 && BMI< 18.5) {
            System.out.println("Than hinh hoi gay");
        } else if (BMI >=18.5 && BMI < 25) {
            System.out.println("Than hinh binh thuong");
        } else if (BMI >= 25 && BMI <30){
            System.out.println("Than hinh hoi beo");
        } else if (BMI >=30 && BMI <35) {
            System.out.println("Than hinh beo");
        } else if (BMI >= 35) {
            System.out.println("Than hinh qua beo");
        }

    }
}
