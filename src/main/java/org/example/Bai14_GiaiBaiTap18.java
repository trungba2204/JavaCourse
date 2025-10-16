package org.example;

import java.util.Scanner;

public class Bai14_GiaiBaiTap18 {
    public static void main(String[] args) {
        int a;
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Moi nhap vao du lieu a:");
            a = scanner.nextInt();
            //check dieu kien dam bao nguoi dung nhap la so nguyen a > 0
            while (a<=0){
                System.out.println("Nhap lai a, a phai lon hon 0:");
                a = scanner.nextInt();
            }
            System.out.println("Ban da nhap a thanh cong, a= " + a);

            int demUoc = 0;
            for (int i = 1; i <= a;i++){
                if (a % i == 0){
                    demUoc++;
                }
            }
            if (demUoc == 2){
                System.out.println(a + " la so nguyen to ");
            }else {
                System.out.println(a + " khong phai la so nguyen to ");
            }

            System.out.println("Ban co muon thoat khoong?");
            String traLoi = new Scanner(System.in).nextLine();
            if (traLoi.equals("y") || traLoi.equals("Y")){
                break;
            }
        }
    }
}
