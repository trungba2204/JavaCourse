package org.example;

import java.util.Scanner;

public class Bai10_SwitchCase {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Moi nhap vao mot so nguyen: ");
        int a = scanner.nextInt();
        //kiem tra so du cua a cho 2
        int div = a % 2;
        switch (div)
        {
            case 0://div = 0
                System.out.println("La so chan");
                break;
            default:
                System.out.println("La so le");
                break;
        }
    }
}
