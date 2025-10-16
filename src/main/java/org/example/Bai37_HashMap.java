package org.example;

import java.util.HashMap;

public class Bai37_HashMap {
    public static void main(String[] args) {
        //khai bao
        HashMap<Integer,String> hashMap = new HashMap<>();
        HashMap<Integer,Float> map = new HashMap<>();

        //Them cac phan tu vao hashmap
        hashMap.put(1,"banana");
        hashMap.put(2,"orange");
        hashMap.put(3,"huhu");

        //lay gia tri cua mot phan tu
        String value = hashMap.get(1);
        System.out.println(value);

        //xoa 1 phan tu trong hashmap
        hashMap.remove(3);
        System.out.println(map.get(3));

        //kiem tra xem mot phan tu co ton tai trong map hay khong
        boolean checked = hashMap.containsKey(2);
        System.out.println(checked);

        //kiem tra xem mot gia tri co ton tai trong map hay khong
        boolean checkee = hashMap.containsValue("fuck");
        System.out.println(checkee);

        //kiem tra xem hashmap co rong khong
        boolean isEmpty = hashMap.isEmpty();
        System.out.println(isEmpty);

        //lay so luong phan tu trong hashmap
        int soLuong = hashMap.size();
        System.out.println(soLuong);

        //duyet hashmap
        for (Integer keyValue : hashMap.keySet()){
            String vl = hashMap.get(keyValue);
            System.out.println(keyValue + ":" + vl);
        }
    }
}
