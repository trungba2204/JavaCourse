package org.example;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Bai31_GiaiBaiTap27 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        System.out.println("Moi nhap vao phan tu cua mang: ");
        int n = scanner.nextInt();
        //tao mang gom n phan tu
        int[] mang = new int[n];
        System.out.println(Arrays.toString(mang));
        //tao cac phan tu ngau nhien trong mang
        for (int i = 0; i < mang.length;i++){
            int rd = random.nextInt(5); //doi tuong ngau nhien
            mang[i] = rd;
        }

        //xuat mang
        System.out.println("Mang ngau nhien tao ra la: ");
        System.out.println(Arrays.toString(mang));

        //dao nguoc mang
        for (int i = 0, j = mang.length -1; i< j;i++,j--){
            int temp = mang[i];
            mang[i] = mang[j];
            mang[j] = temp;
        }

        System.out.println("Mang da duoc dao nguoc la: ");
        System.out.println(Arrays.toString(mang));

        //sap xep mang tang dan
        Arrays.sort(mang);
        System.out.println("mang sau sap xep la: ");
        System.out.println(Arrays.toString(mang));

        //tinh tong cac phan tu
        int tong=0;
        for (int pt: mang){
            tong += pt;
        }
        System.out.println("Tong cac phan tu trong mang la: " + tong);


        //y 6:
        System.out.println("Moi nhap vao mot so: ");
        int so = scanner.nextInt();
        boolean check = false;
        String vitri = "";
        for (int i = 0; i < mang.length;i++){
            if (mang[i] == so){
                check = true;
                vitri += (i+" ");
            }
        }
        if (check){
            System.out.println(so + "co ton tai trong mang tai vi tri index" + vitri);
        }else {
            System.out.println(so + " khong ton tai trong mang tai vi tri index " + vitri);
        }
    }
}
