package org.example;

public class Bai17_TimHieuVeHamTrongJava {
    public static void main(String[] args) {
        int kq = cong(1,2,3);
        int kq1 = cong(4,5,6);
        System.out.println(kq1);
        System.out.println("Tong cac so la = " + kq);
        //khong co kieu tra ve thi khong gan duoc cho gia tri nao
        xinChao("male");
        xinChao("uadiaad");
    }
    //co kieu tra ve
    public static int cong(int x,int y,int z){

        return x+y+z;
    }
    //ham thu
    public static void xinChao(String gioiTinh){
        if (gioiTinh.equals("female")){
            System.out.println("xin chao toi la nhan vien nu");
        }else if (gioiTinh.equals("male")){
            System.out.println("Xin chao toi la nhan vien nam");
        }else {
            System.out.println("Toi la gay");
        }
    }
}
