package org.example;

import java.util.Scanner;

public class Bai9_ToanTuBaNgoi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap vao so nguyen: ");
        int n = scanner.nextInt();
        String traLoi = (n%2==0) ? "Chan" : "le";
        System.out.println(traLoi);
    }
}
