package org.example;

public class Bai25_GiaiBaiTap19 {
    public static void main(String[] args) {

        String str1 = "English = 78 Science = 83 Math = 68 History = 65";
        int sum = 0; //bien tinh tong
        int count = 0;//bien luu so luong
        //tach chuoi bang split
        String[] parts = str1.split(" ");
        //duyet qua tung phan va chuyen tu chuoi sang so
        for (String pt : parts){
            System.out.println(pt);
            try{
                //chuyen chuoi sang so nguyen
                int num = Integer.parseInt(pt);
                sum+= num;
                count++;
            }catch (NumberFormatException e){

            }
        }

        //tinh trung binh cong
        double tbc = (double) sum/count;
        System.out.println("Tong cac so = " + sum);
        System.out.println("Trung binh cong = " + tbc);
    }
}
