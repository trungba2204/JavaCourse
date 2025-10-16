package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Bai32_CollectionJava {
    public static void main(String[] args) {
        //khai bao list
        ArrayList<Integer> list = new ArrayList<>();
        //khai bao so luong phan tu ban dau
        ArrayList<Integer> list1 = new ArrayList<>(5);
        //Khoi tao voi cac phan tu san co
        ArrayList<Integer> list2 = new ArrayList<>(List.of(1,2,3,4,5,6));

        //xuat list
        System.out.println(list);
        System.out.println(list1);
        System.out.println(list2);

        //Them mot phan tu
        ArrayList<Integer> list3 = new ArrayList<>();
        list3.add(7);
        list3.add(8);
        list3.add(9);
        //add(index,element) vao vi tri chi dinh
        list3.add(2,100);
        System.out.println(list3);
        //So phan tu cua list
        System.out.println(list3.size());
        //Xoa theo vi tri index chi dinh
        System.out.println(list3.remove(2));
        //xoa so trong danh sach,linh dong ap dung kieu du lieu #
        System.out.println(list2.remove(Integer.valueOf(3)));
        //tra ve gia tri list tai vi tri index
        System.out.println(list3.get(2));
        //dat element thay the vao vi tri chi dinh
        System.out.println(list2.set(3,88));
        //dao nguoc list
        Collections.reverse(list2);
        //kiem tra xem co rong khong
        list2.isEmpty();
        //xoa toan bo phan tu
        list2.clear();

        //contains() kiem tra Collection co chua phan tu nao do hay khong
        ArrayList<Integer> list4 = new ArrayList<>(List.of(1,2,3,4,5,6));
        boolean ktra = list4.contains(10);
        System.out.println(ktra);

        //Collection.sort(list): sap xep tang dan
        ArrayList<Integer> list5 = new ArrayList<>(List.of(1,5,43,4,667));
        Collections.sort(list5);
        System.out.println(list5);

        //indexOf(): Tim vi tri dau tien cua element trong list
        //neu 0 ton tai tra ve -1
        ArrayList<Integer> list6 = new ArrayList<>(List.of(1,5,43,4,667));
        System.out.println(list6.indexOf(5));
        System.out.println(list6.indexOf(0));

        //duyet list
        //cach 1:
        ArrayList<Integer> list7 = new ArrayList<>(List.of(1,5,43,4,667));
        System.out.println("List dung duyet for");
        for (int value: list7){
            System.out.println(value);
        }

        System.out.println("duyet list theo cach 2: ");
        //cach 2: khi can su dung den cac chi so index
        ArrayList<Integer> list8 = new ArrayList<>(List.of(1,5,43,4,667));
        for (int i = 0; i < list8.size(); i++){
            int vl = list8.get(i);
            System.out.println(vl);
        }
    }
}
