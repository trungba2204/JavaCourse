package org.example;

import java.util.Scanner;

public class Bai24_ViDuVanDung {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Moi em nhap chuoi: ");
        String a = scanner.nextLine();
        int demSo = 0;
        int demInThuong = 0;
        int demInHoa = 0;
        int demSpace = 0;
        System.out.println(a.length());
        for (int i = 0;i < a.length();i++){
            char c = a.charAt(i);
            if (Character.isLowerCase(c)){
                demInThuong++;
            }
            else if (Character.isUpperCase(c)){
                demInHoa++;
            }
             else if (Character.isDigit(c)){
                demSo++;
            }else if(Character.isWhitespace(c)){
                 demSpace++;
            }
        }

        System.out.println("So luong ky tu thuong: "+demInThuong);
        System.out.println("So luong ky tu hoa: " + demInHoa);
        System.out.println("So luong ky tu so: " + demSo);
        System.out.println("So luong khoang trang: " + demSpace);
    }
}
