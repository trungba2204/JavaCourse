package org.example;

import java.util.Arrays;

public class Bai30_MangPart2 {
    public static void main(String[] args) {
        //sx tang dan
        int[] mang = {8,9,12,11,13,1,2,3};
        Arrays.sort(mang);
        System.out.println("Mang sau sap xep tang dan la: ");
        System.out.println(Arrays.toString(mang));

        //dao nguoc mang
        int[] mang8 = {8,9,12,11,13,1,2,3};
        for (int i = 0, j=mang8.length -1; i<j ; i++ ,j--){
            int temp = mang8[i];
            mang8[i] = mang8[j];
            mang8[j]=temp;
        }

        System.out.println("mang sau dao nguoc la: ");
        System.out.println(Arrays.toString(mang8));
        //gan mang truy xuat cung vung nho
        int[] mang10 = {8,9,12,11,13,1,2,3};
        int[] mang11 = mang10;

        mang10[0] = 100;
        System.out.println("mang truy xuat cung bo nho: ");
        System.out.println(Arrays.toString(mang10));
        System.out.println(Arrays.toString(mang11));

        int[] mang12 = {8,9,12,11,13,1,2,3};
        int[] mang13 = mang12.clone();

        mang12[0] = 14;
        System.out.println("mang sau khi thay doi: ");
        System.out.println(Arrays.toString(mang12));
        System.out.println(Arrays.toString(mang13));
    }
}
