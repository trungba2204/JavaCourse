package org.example;

import java.util.HashMap;
import java.util.Scanner;

public class Bai38_GiaiBaiTap33 {
    public static void main(String[] args) {

        HashMap<String,String> user = new HashMap<>();
        user.put("user1","1230456");
        user.put("user2","1231456");
        user.put("user3","1253456");
        user.put("user4","1323456");
        user.put("user5","1234566");
        user.put("user6","1234556");
        user.put("user7","1234456");
        user.put("user8","1233456");
        user.put("user9","1223456");
        user.put("user10","1123456");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap user name: ");
        String username = scanner.nextLine();
        System.out.println("Nhap mat khau");
        String password = scanner.nextLine();


        //ktra
        if (!user.containsKey(username)){
            System.out.println("Username khong ton tai");
        } else if (!user.get(username).equals(password)) {
            //sai mat khau
            System.out.println("Password sai");
        }else {
            System.out.println("Ban da dang nhap thanh cong");
        }
    }
}
