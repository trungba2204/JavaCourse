package org.example;

public class Bai15_ForLongNhau {
    public static void main(String[] args) {
        for (int i = 1; i <= 7; i++){
            for (int j = 1;j<=7;j++){
                System.out.print(i + "" + j + "\t");
            }
            System.out.println("");
        }


        System.out.println("");
        System.out.println("");
        System.out.println("");
        //ve chu n so hoc
        for (int i = 1; i <= 7; i++){
            for (int j = 1;j<=7;j++){
                if (j == 1 || j == 7 || i == j){
                    System.out.print(i+""+j+ "\t");
                }else {
                    System.out.print(" "+"\t");
                }
            }
            System.out.println("");
        }


        //ve chu n hinh ngoi sao
        System.out.println("");
        System.out.println("");
        System.out.println("");
        //ve chu n
        for (int i = 1; i <= 7; i++){
            for (int j = 1;j<=7;j++){
                if (j == 1 || j == 7 || i == j){
                    System.out.print( "*"+"\t");
                }else {
                    System.out.print(" "+"\t");
                }
            }
            System.out.println("");
        }


        System.out.println("");
        System.out.println("");
        System.out.println("");
        //ve hinh vuong
        for (int i = 1; i <= 7; i++){
            for (int j = 1;j<=7;j++){
                if (j == 1 || j == 7 || i == 1 || i == 7){
                    System.out.print(i+""+j+ "\t");
                }else {
                    System.out.print(" "+"\t");
                }
            }
            System.out.println("");
        }

        System.out.println("");
        System.out.println("");
        System.out.println("");
        //ve hinh nui
        for (int i = 1; i <= 7; i++){
            for (int j = 1;j<=i;j++){
                    System.out.print(i+""+j+ "\t");
            }
            System.out.println("");
        }


//        System.out.println("");
//        System.out.println("");
//        System.out.println("");
//        //ve chu nui nguoc
//        for (int i = 1; i <= 7; i--){
//            for (int j = 1;j<=i;j--){
//                    System.out.print(i+""+j+ "\t");
//            }
//            System.out.println("");
//        }
    }
}
