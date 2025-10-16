package org.example;

import java.util.Scanner;

public class Bai10_GiaiBaiTap11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Moi bam so de chon: ");
        System.out.println("1. tim theo ten");
        System.out.println("2. tim theo tac gia");
        System.out.println("3. tim theo nha xuat ban");
        System.out.println("4. tim theo tieu de");
        int a = scanner.nextInt();
        switch (a){
            case 1:
                System.out.println("tim theo ten");
                break;
            case 2:
                System.out.println("tim theo tac gia");
                break;
            case 3:
                System.out.println("tim theo nha xuat ban");
                break;
            case 4:
                System.out.println("tim theo tieu de");
                break;
            default:
                System.out.println("phim bam 0 hop le");
                break;
        }
    }
}
