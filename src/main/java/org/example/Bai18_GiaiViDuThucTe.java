package org.example;

import java.util.Calendar;
import java.util.Scanner;

public class Bai18_GiaiViDuThucTe {
    public static void main(String[] args) {

            //Viet chuong trinh nhap vao ngay,thang,nam,sinh
            int day, month, year, tuoi;
            Scanner scanner = new Scanner(System.in);
            System.out.println("Moi nhap vao ngay sinh: ");
            day = scanner.nextInt();
            System.out.println("Moi nhap vao ngay thang: ");
            month = scanner.nextInt();
            System.out.println("Moi nhap vao nam sinh: ");
            year = scanner.nextInt();

            if (day <=31 || month <= 12 ) {
                //khoi tao
                Calendar birthday = Calendar.getInstance();
                //set ngay thang nam sinh do nguoi dung nhap vao
                birthday.set(year, month + 1, day);
                int namsinh = birthday.get(Calendar.YEAR);
                int thangSinh = birthday.get(Calendar.MONTH);
                int ngay = birthday.get(Calendar.DAY_OF_MONTH);
                System.out.println("ngay thang nam sinh: " + ngay + "/" + (thangSinh - 1) + "/" + namsinh);

                //tinh tuoi
                //lay duoc nam hien tai
                Calendar now = Calendar.getInstance();
                int namhientai = now.get(Calendar.YEAR);
                //tinh
                tuoi = namhientai - namsinh;
                System.out.println("tuoi cua ban la: " + tuoi);
            }else {
                System.out.println("Nhap qua so han tuoi roi");
            }
    }
}
