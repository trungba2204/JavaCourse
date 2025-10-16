package org.example;

import java.util.Scanner;

public class Bai8_CauLenhIfElse {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Moi nhap vao dtb: ");
        double dtb = scanner.nextDouble();
        //kiem tra dieu kien
        if (dtb >=8.0 && dtb <10 ){
            System.out.println("Ban xep loai gioi");
        }else if (dtb >= 7 && dtb <8){
            System.out.println("Ban xep loai kha");
        }else {
            System.out.println("Ban xep loai trung binh");
        }


    }
}
