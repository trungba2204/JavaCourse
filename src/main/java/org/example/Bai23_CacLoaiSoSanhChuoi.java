package org.example;

public class Bai23_CacLoaiSoSanhChuoi {
    public static void main(String[] args) {
        //compareTo: so sanh 2 chuoi
        // 2 chuoi bang nhau
        String s1 = "abc13579";
        String s2 = "abc13579";
        int x = s1.compareTo(s2);
        System.out.println("x = " + x);

        //2 chuoi khac nhau
        String s3 = "Abc13579";
        String s4 = "abc13579";
        int x1 = s3.compareTo(s4);
        System.out.println("x1 = " + x1);

        //compareToIgnoreCase: So sanh 2 chuoi bo qua chu viet hoa
        String s5 = "Abc13579";
        String s6 = "abc13579";
        int x2 = s5.compareToIgnoreCase(s6);
        System.out.println("x2 = " + x2);


        //noi chuoi
        String s7 = "Hom nay";
        s7 = s7 + " troi mua";
        System.out.println(s7);

        //noi chuoi bang StringBuilder
        //khoi tao
        StringBuilder s8 = new StringBuilder();
        StringBuilder s9 = new StringBuilder("Hom nay");

        //insert chen chuoi
        StringBuilder s10 = new StringBuilder("0123456");
        s10.insert(2,"tuhoc.cc");
        System.out.println(s10);

        //xoa tu start den end
        StringBuilder s11 = new StringBuilder("0123456789");
        s11.delete(1,8);
        System.out.println(s11);

        //them vao cuoi cung append
        StringBuilder s12 = new StringBuilder("1234");
        s12.append("tuhoc.cc");
        System.out.println(s12);

        //dao nguoc chuoi
        StringBuilder s13 = new StringBuilder("123456789");
        s13.reverse();
        System.out.println(s13);

        //tach chuoi tra ve mang
        String s38 = "Hello,World";
        String[] mang = s38.split(",");
        for(int i = 0; i < mang.length;i++){
            System.out.println(mang[i]);
        }

        //lowerCase: chu viet thuong
        String s39 = "Quan den vo dich";
        String s40 = s39.toLowerCase();
        System.out.println(s40);
        //upperCase: chu viet hoa
        String s41 = s39.toUpperCase();
        System.out.println(s41);
        //toCharArray: tach tung ky tu roi cho vao mang
        String s42 = "abcdef123@";
        char[] mang2 = s42.toCharArray();
        for (int i = 0;i < mang2.length;i++){
            System.out.println(mang2[i]);
        }
    }
}
