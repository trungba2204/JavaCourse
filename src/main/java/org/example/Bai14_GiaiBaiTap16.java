package org.example;

public class Bai14_GiaiBaiTap16 {
    public static void main(String[] args) {
        int m = 1;
        int tong = 0;
        for (int i = 1; i <= 10;i++){
            m *= i;
            tong+=m;
            System.out.println(m);
        }
        System.out.println("tong = " + tong);
    }
}
