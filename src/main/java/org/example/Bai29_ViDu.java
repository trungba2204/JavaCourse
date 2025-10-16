package org.example;

import java.util.Arrays;
import java.util.Scanner;

public class Bai29_ViDu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Moi nhap vao so pt toi da cua mang: ");
        int n = scanner.nextInt();
        //tao mang co n phan tu(cap phat bo nho cho mang)
        int[] mang = new int[n];
        //nhap du lieu cho tung phan
        System.out.println("So phan tu cua mang: " + mang.length);
        for (int i = 0; i < mang.length;i++){
            System.out.println("mang["+ i + "] = ");// mang[0] =
            mang[i] = scanner.nextInt();
        }

        //xuat mang de xem
        System.out.println("Mang duoc tao la: ");
        System.out.println(Arrays.toString(mang));
    }
}
