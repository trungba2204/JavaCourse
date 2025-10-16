package org.example;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Bai33_GiaiBaiTap28 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap vao so n: ");
        int n = scanner.nextInt();
        Random random = new Random();
        ArrayList<Integer> list = new ArrayList<>(n);

        for (int i = 0; i< n;i++){
            int vl = random.nextInt(1,101);
            list.add(vl);
        }
        System.out.println(list);
    }
}
