package org.example;

import java.util.Scanner;

public class Bai21_CharJava {
    public static void main(String[] args) {
        //khai bao
        char ch = 'x';//khoi tao
        char ch2 = 66;
        System.out.println(ch2);
        char ch3; //khai bao
        Scanner scanner = new Scanner(System.in);
        System.out.println("Moi nhap vao 1 ky tu: ");
        String s = scanner.nextLine();
        char ch4 = s.charAt(2);
        System.out.println("ky tu vua nhap: " + ch4);

        //so sanh
        System.out.println(Character.compare('a','a')); //=0
        System.out.println(Character.compare('A','a')); //=-32
        System.out.println(Character.compare('a','A')); //=32

        char ch5 = '1';
        char ch6= 'a';
        char ch7 = 'A';
        char ch8 = ' ';
        System.out.println(Character.isDigit(ch6));
        System.out.println(Character.isLetter(ch6));
        System.out.println(Character.isLowerCase(ch6));
        System.out.println(Character.isUpperCase(ch7));
        System.out.println(Character.isWhitespace(ch8));
    }
}
