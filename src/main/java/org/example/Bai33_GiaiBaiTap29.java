package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Bai33_GiaiBaiTap29 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Moi nhap vao so phan tu cua list: ");
        int n = scanner.nextInt();
        //cho nguoi dung dang nhap tung phan tu
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (int i = 0;i<n;i++){
            System.out.println("Moi nhap vao phan tu thu: " + (i+1));
            int soNhap = scanner.nextInt();
            arrayList.add(soNhap);
        }

        //in ra danh sach
        System.out.println(arrayList);

        //tao ra 1 list moi
        ArrayList<Integer> list = new ArrayList<>();
        for (int x:arrayList){
            list.add(x *x);
        }

        System.out.println("Danh sach moi la: " + list);

        //xac dinh phan tu lon hon 50
        int count = 0;
        for (int x: list){
            if (x>50){
                count++;
            }
        }

        System.out.println("So luong phan tu lon hon 50: " + count);
    }
}
