package org.example;

public class Bai4_CacPhepToanCoBan {
    public static void main(String[] args) {
        int a = 11;
        int b = 5;
        System.out.println("a = " + a);
        System.out.println("b = " + b);


        //phep cong
        System.out.println("a + b = " + (a + b));
        //gan bien
        int kq = a + b;
        System.out.println("a + b = " + kq);

        //phep tru
        System.out.println("a - b = " + (a - b));
        //phep nhan
        System.out.println("a * b = " +(a * b));
        //phep chia
        System.out.println("a / b = " + ( (double)a/b));
        //phep chia lay du
        System.out.println("a % b = " + (a%b)); //chi lay so du

    }
}
