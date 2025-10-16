package org.example;

public class Bai22_ChuoiJava {
    public static void main(String[] args) {
        String s = "Hồi đó tôi chê mồm em rộng" +
                "\nKhông tin hai đứa chập mồm đo";
        System.out.println(s);

        //khai bao doi tuong string builder
        StringBuilder stringBuilder = new StringBuilder();
        //append
        stringBuilder.append("Xin chao, ");
        stringBuilder.append("Minh moi hoc lap trinh");
        stringBuilder.append(", Rat vui duoc lam quen cac ban");
        System.out.println(stringBuilder);
        //insert
        stringBuilder.insert(8," obama" );
        System.out.println(stringBuilder);
        //delete
        stringBuilder.delete(3,8);
        System.out.println(stringBuilder);
        //length
        System.out.println(stringBuilder.length());

        //buoi 2
        //indexOf: Tra ve vi tri dau tien trong chuoi
        String s7 = "Toi di tim toi";
        System.out.println(s7.indexOf("Toi"));

        //lastIndexOf: Tra ve vi tri cuoi cung trong chuoi
        System.out.println(s7.lastIndexOf("toi"));

        //contains: Kiem tra chuoi con
        String s9 = ".mp3";
        String s10 = "tuhoc.mp3";
        //kiem tra s10 co chua cum cua s9 khong
        boolean check = s10.contains(s9);
        if (check){
            System.out.println("co");
        }else {
            System.out.println("khong");
        }

        //subString: Trich loc chuoi con tu chuoi ban dau
        String s11 = "abcdefgh";
        String s12 = s11.substring(4);
        System.out.println(s11);
        System.out.println(s12);
        String s13 = s11.substring(2,5);
        System.out.println(s13);

        //replace: Thay the toan bo
        String s14 = "hoc hoc nua hoc mai";
        String s15 = s14.replace("hoc","Ngu");
        System.out.println(s14);
        System.out.println(s15);

        //replaceFisrt: Thay the chuoi dau tien tim thay bang chuoi moi
        String s16 = "hoc hoc nua hoc mai";
        String s17 = s16.replaceFirst("hoc","oc cho");
        System.out.println(s16);
        System.out.println(s17);

        //trim: xoa toan bo khoang trang
        String s18 = "          Ngu hoc            ";
        String s19 = s18.trim();
        System.out.println(s18);
        System.out.println(s19);

        //trim: xoa toan bo khoang trang o cuoi
        //Cach 1: bieu thuc chinh quy (regular expression)
        // dung \s+$ de xoa tat ca khoang trang o cuoi
        // \s+: mot hoac nhieu khoang trang lien tiep
        // $: ket thuc mot dong de xuong dong
        String s20 = s18.replaceAll("\\s+$","");
        System.out.println(s18);
        System.out.println(s18.length());
        System.out.println(s20);
        System.out.println(s20.length());

        //Cach 2: xoa khoang trang cuoi chuoi bang vong lap
        while (s18.endsWith(" ")){
            s18 = s18.substring(0,s18.length() - 1);
        }
        System.out.println(s18);


        //trim: xoa toan bo khoang trang o dau
        //cach 1: bieu thuc chinh quy (regular expression)
        //dung ^\\s+ de xoa ta ca cac khoang trang o dau chuoi
        String s21 = "               hoc ngu               ";
        String s22 = s21.replaceFirst("^\\s+","");
        System.out.println(s22);

        //cach 2: khoang trang dau chuoi bang vong lap
        String s23 = "                  hoc dan                  ";
        while (s23.startsWith(" ")){
            s23 = s23.substring(1);
        }
        System.out.println(s23);
    }
}
