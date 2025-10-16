package org.example;

import java.util.Scanner;

public class Bai26_GiaiBaiTap20 {
    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);
        String password = "";
        while (true){
            System.out.println("Moi thiet lap mat khau: ");
            System.out.println("Mat khau it nhat 6 ky tu, it nhat 1 chu cai, it nhat 1 so: ");
            String newPassword = scanner.nextLine();

            if (checkPassword(newPassword)){
                password = newPassword;
                System.out.println("Mat khau da duoc thiet lap");
                break;
            }else {
                System.out.println("Mat khau khong hop le");
            }
        }

        //cho nguoi dung nhap mat khau de login
        //dem so lan dang nhap sai
        int count = 0;
        String login = "";
        while (true) {
            System.out.println("Moi nhap mat khau login: ");
            login = scanner.nextLine();
            //kiem tra mat khau hop le:
            if (login.equals(password)){
                System.out.println("Dang nhap thanh cong");
                break;
            }else {
                System.out.println("Mat khau khong hop le,vui long nhap lai, con " + (5-count) + " lan nhap");
                count++;
            }
            if (count == 5){
                System.out.println("Ban da nhap qua 5 lan bi khoa");
                break;
            }
        }
    }


    //Ham kiem tra tinh hop le cua mat khau
    public static boolean checkPassword(String password){
        //kiem tra do dai
        if (password.length() < 6){
            return false;
        }

        boolean hasLetter = false;
        for (char c : password.toCharArray()){
            if (Character.isLetter(c)){
                hasLetter = true;
                break;
            }
        }
        if (!hasLetter){
            return false;
        }

        //kiem tra xem mat khau co it nhat 1 chu so hay khong
        boolean hasNumber = false;
        for (char c : password.toCharArray()){
            if (Character.isDigit(c)){
                hasNumber = true;
                break;
            }
        }
        if (!hasNumber){
            return false;
        }
        //Neu mat khau du do dai,chua it nhat 1 chu cai vaf it nhat 1 chu so,thi tra ve true
        return true;
    }


}
