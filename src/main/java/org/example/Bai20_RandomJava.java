package org.example;

import java.util.Random;

public class Bai20_RandomJava {
    public static void main(String[] args) {
        //khoi tao mot doi tuong ngau nhien
        Random rd = new Random();
        //1. lay ngau nhien so nguyen
        int soNguyen = rd.nextInt(50);//chay tu -50 den < 50
        System.out.println(soNguyen);

        //2. chay ngau nhien so thuc
        double x = rd.nextDouble(-100,100);
        System.out.println(x);
    }
}
