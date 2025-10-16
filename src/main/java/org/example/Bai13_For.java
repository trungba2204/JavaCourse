package org.example;

public class Bai13_For {
    public static void main(String[] args) {
        //tang
        for (int i = 2;i < 12; i+=2){
            System.out.println("i = " + i);
        }

        //giam
        for (int i = 12 ; i > 0 ; i -= 2){
            System.out.println("i = " + i);
        }

        //tinh tong cac so chan tu 0-10
        int tong = 0;
        for (int i = 0;i<= 10;i++){
            tong += i;// tong = tong + i
        }
        System.out.println("tong = " + tong);
    }
}
