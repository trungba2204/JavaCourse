package org.example;

public class Bai12_DoWhile {
    public static void main(String[] args) {
        //tinh tong cac so tu 1-5
        int a = 1;
        int tong = 0;
        do {
            tong += a; //tong = tong + a
            a++;
        } while (a <= 5);
        System.out.println("tong = " + tong);
    }
}
