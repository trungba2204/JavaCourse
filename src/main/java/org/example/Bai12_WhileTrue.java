package org.example;

public class Bai12_WhileTrue {
    public static void main(String[] args) {
        int n = 0;
        while (true){
            n++;
            System.out.println("n = " + n);
            if (n == 5)
                break;
        }
    }
}
