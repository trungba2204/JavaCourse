package org.example;

import java.util.Scanner;

public class Bai14_GiaiBaiTap12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap vao so n: ");
        int n = scanner.nextInt();
        int gt = 1;
        for (int i = 1; i <= n; i++){
            gt *= i;
            System.out.println("n = " + gt);
        }
    }
}
