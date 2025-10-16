package org.example;

import java.util.Scanner;

public class Bai27_GiaiBai21 {
    public static void main(String[] args) {
        String a = "abcdefiuhusudiadaidiaf";
        String b = "zcxcnxjfojdoiasdoiasdj";
        //nhap tin nhan can ma hoa tu ban phim
        Scanner scanner = new Scanner(System.in);
        System.out.println("Moi nhap vao tin nhan can ma hoa: ");
        String input = scanner.nextLine();
        //Bien luu tin nhan sau khi da duoc ma hoa
        String output = "";
        for (int i = 0; i < input.length();i++){
            char c = input.charAt(i);

            //tim vi tri cua ky tu trong bien a
            int index = a.indexOf(c);
            //Neu ky tu nay khong co trong bien a thi khong can ma hoa va them no vao output luon
            if (index == -1){
                output += c;
            }else{
                //neu co ky tu trong bien a thi lay ra ky tu tu bien b tai vi tri tuong ung va them no vao output
                output+= b.charAt(index);
            }
        }
        System.out.println("Tin nhan sau ma hoa la: " + output);
    }
}
