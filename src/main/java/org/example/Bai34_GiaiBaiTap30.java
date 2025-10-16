package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Bai34_GiaiBaiTap30 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap du lieu tu ban phim: ");
        ArrayList<String> arrayList = new ArrayList<>(List.of(
                "2 + 5 + 7 =",
                "5 * 10 =",
                "sqrt(16) =",
                "12%2 ="
        ));
        //list dap an
        ArrayList<Float> traLoi = new ArrayList<>(List.of(
                14f,
                50f,
                4f,
                0f
        ));
        //duyet list cau hoi
        for (int i = 0; i < arrayList.size();i++){
            System.out.println(arrayList.get(i));
            //nhap ket qua
            System.out.println("Nhap ket qua: ");
            Float kq = scanner.nextFloat();
            //kiem tra voi dap an
            if (kq.equals(traLoi.get(i))){
                System.out.println("Dung roi");
            }else {
                System.out.println("Sai r, dap an la: " + traLoi.get(i));
            }
        }
    }
}
