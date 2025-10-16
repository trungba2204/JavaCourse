package org.example;

import java.util.Scanner;

public class Bai10_SwitchCaseBienThe {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Moi nhap vao 1 thang: ");
        int a = scanner.nextInt();
        switch (a)
        {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                System.out.println("La co 31 ngay");
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println("La co 30 ngay");
                break;
            case 2:
                System.out.println("La co 28 ngay hoac 29 ngay");
            default:
                System.out.println("khong co thang do");
                break;
        }
    }
}
