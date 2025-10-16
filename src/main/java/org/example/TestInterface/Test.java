package org.example.TestInterface;

public class Test {
    public static void main(String[] args) {
        KeThuaInterface keThuaInterface = new KeThuaInterface();
        double kq = keThuaInterface.tinhLuong(100,200);
        System.out.println(kq);
    }
}
