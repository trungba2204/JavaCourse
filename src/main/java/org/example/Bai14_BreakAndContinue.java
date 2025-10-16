package org.example;

public class Bai14_BreakAndContinue {
    public static void main(String[] args) {
        //tinh tong tu 1-5 bo qua so 3
        int tong = 0;
        for (int i = 0; i <= 5; i++){
            if (i == 3)
                continue; // bo qua gia tri 3
            else
                tong += i;
        }
        System.out.println("tong = " + tong);

        //break
        int n = 0;
        while (n <100){
            System.out.println("n = " + n);
            if (n == 15)
                break;
            else
                n++;
        }
    }
}
