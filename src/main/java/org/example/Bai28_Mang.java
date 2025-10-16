package org.example;

public class Bai28_Mang {
    public static void main(String[] args) {
        //khai bao mang
        String[] mang;
        Float[] mangFloat;
        Double[] mangDb;
        int[] mangInt;

        //khai bao kem theo kich thuoc
        String[] mangStr2 = new String[12];//chua luong toi da la 12
        int[] mangInt1 = new int[13];

        //Khoi tao mang kem gia tri ban dau
        String[] mangStr3 = new String[]{"Chi Pheo","thi no","Ong giao"};
        int[] mangInt2 = new int[]{1,2,3,4,4,5,6,7};

        System.out.println(mangInt2[6]);
        System.out.println(mangStr3[2]);
        //test
        System.out.println(mangStr2[0]);
        System.out.println(mangStr2[1]);

        //length
        System.out.println(mangInt2.length);


        //duyet mang
        //cach 1:
        int[] mang4 = new int[]{1,2,3,4,5,6};
        for (int pt : mang4){
            System.out.println(pt);
        }

        String[] mang5 = new String[]{"Chi pheo","thi no","ong giao"};
        for (String pt1 : mang5){
            System.out.print(pt1 + "\t");
        }
        System.out.println("-------------");
        //cach 2:
        for (int i = 0; i< mang4.length;i++){
            System.out.println(mang4[i]);
        }

        String[] mang6 = new String[]{"Chi pheo","thi no","ong giao"};
        for (int i = 0;i < mang6.length;i++){
            System.out.println(mang6[i]);
        }


        mang6[0] = "obama";
        System.out.println("Mang sau khi thay doi: ");
        for (int i = 0;i< mang6.length;i++){
            System.out.println(mang6[i]);
        }

        //update toan bo danh sach
        int[] mang7 = new int[]{1,2,3,4,5,6};
        for (int i = 0;i< mang7.length;i++){
            mang7[i] +=5;
        }

        System.out.println("Mang sau khi thay doi: ");
        for (int i = 0;i< mang7.length;i++){
            System.out.println(mang7[i]);
        }

    }
}
