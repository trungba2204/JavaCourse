package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Bai36_GiaiBaiTap32 {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>(List.of(1,9,3,14,5,27,8));
        //tao ra 1 list moi gia tri giong voi list
        ArrayList<Integer> copy = new ArrayList<>(list);
        //sap xep tang dan
        Collections.sort(copy);
        System.out.println("list sau sxep: " + copy);
        //in ra so lon thu 2 va so nho thu 2 trong list
        int soLonThu2 = copy.get(copy.size() - 2);
        int soNhoThu2 = copy.get(1);
        System.out.println("So lon thu 2 trong list la: " + soLonThu2);
        System.out.println("So nho thu 2 trong list la: " + soNhoThu2);
        //in ra vi tri index cua so lon thu 2 va so nho thu 2 trong list
        System.out.println("Vi tri index cua so lon thu 2: " + list.indexOf(soLonThu2));
        System.out.println("Vi tri index cua so nho thu 2: " + list.indexOf(soNhoThu2));
    }
}
