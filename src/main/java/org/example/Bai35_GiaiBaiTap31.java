package org.example;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Bai35_GiaiBaiTap31 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Moi nhap vao so n: ");
        int n = scanner.nextInt();
        ArrayList<Integer> list = new ArrayList<>();
        Random random = new Random();
        for (int i = 0; i<n;i++){
            int soNgauNhien = random.nextInt(200,500);
            list.add(soNgauNhien);
        }
        //xuat danh sach
        System.out.println("Danh sach ngau nhien vua duoc nhap: " + list);
        //duyet them xem nho hon 80
        int dem = 0;
        String vitri = "";
        for (int i = 0; i<list.size();i++){
            if (list.get(i) <80){
                dem++;
                //them vi tri
                vitri+=i + " ";
            }
        }

        if (dem == 0){
            System.out.println("Khong co so nao nho 80");
        }else {
            System.out.println("So luong nho hon 80 la: " + dem);
            System.out.println("Vi tri index cac so la: " + vitri);
        }
    }
}
