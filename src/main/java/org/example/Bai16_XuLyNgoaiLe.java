package org.example;

public class Bai16_XuLyNgoaiLe {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;
        try {
            int c = a / b;
            System.out.println("c = " + c);
        }catch (ArithmeticException ex){
            System.out.println("Co loi toan hoc roi");
            ex.printStackTrace();
        }catch (Exception e){
            System.out.println("Co loi r");
            e.printStackTrace();;
        }
        finally { //co loi hay khong co loi deu phai thuc hien
            System.out.println("co loi hay khong loi deu phai lam cai nay");
        }
        System.out.println("Doan code phia sau");

    }
}
