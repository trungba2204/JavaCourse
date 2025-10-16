package org.example;

public class bai14_GiaiBaiTap17 {
    public static void main(String[] args) {
        //ktra xem 1 so co phai so hoan hao hay khong
//        int n =6;
//        int tong = 0;
//        for (int i = 1; i < n;i++){
//            if (n % i == 0){
//                tong += i;
//            }
//        }
//        if (tong ==n){
//            System.out.println("La so hoan hao");
//        }

        for (int n = 1; n <= 1000;n++){
          int tong = 0;
          for (int i = 1;i < n;i++){
              if (n % i == 0){
                  tong += i;
              }
          }
          if (tong == n){
              System.out.println(n + " La so hoan hao");
          }
        }
        
    }

}
