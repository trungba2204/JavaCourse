package org.example;

public class Bai6_ToanTuJavaLogic {
    public static void main(String[] args) {
        int i = 15;
        //kiem tra gia tri  i>0 , i<10 khong
        System.out.println(i > 0 && i < 10); //toan tu && la va
        //kiem tra xem i>10 hoac i<-1
        System.out.println(i>10 || i < -1); // toan tu || la hoac
        //phep phu dinh
        System.out.println(!(i>10 || i < -1)); //toan tu ! la phu dinh

        //toan tu tien to, hau to
        int x = 100;
        int y = 90;
        int z = 80;
        int t = 70;

        x++; // x = x + 1 tang x len 1 gia tri:postfix
        ++y; // tang y la 1 gia tri:prefix
        z--;// giam z di 1 gia tri: postfix
        --t;// giam t di 1 gia tri:prefix
        System.out.println(x);
        System.out.println(y);
        System.out.println(z);
        System.out.println(t);
        //Ưu tiên tính toán PostFix,Prefix
        //step 1: Prefix
        //step 2: Các phép toán còn lại
        //step 3: Gán giá trị cho biến bên trái dấu bằng
        //step 4: Tính PostFix

        int a =1;
        int b = 2;
        int c = a++ - ++b +1;
        System.out.println(a); //a++ được tính sau c a = 1 => a++ = 1 => a = 2
        System.out.println(b); //++b được tính trước b = 2 => ++b = 2 => b = 3
        System.out.println(c); // c được tính sau b c = 1 - 3 + 1. => c = -1

    }
}
