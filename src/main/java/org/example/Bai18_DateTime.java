package org.example;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class Bai18_DateTime {
    public static void main(String[] args) {
        Calendar calendar = Calendar.getInstance();
//        System.out.println(calendar);

        //lay ngay thang nam
        int nam = calendar.get(Calendar.YEAR);
        int thang = calendar.get(Calendar.MONTH);
        int ngay  = calendar.get(Calendar.DAY_OF_MONTH);

        System.out.println(nam);
        System.out.println(thang + 1);
        System.out.println(ngay);

        //set ngay thang nam theo y muon
        calendar.set(Calendar.YEAR,2004);
        calendar.set(Calendar.MONTH,9); //thang chi chay 0 den 11 thoi
        calendar.set(Calendar.DAY_OF_MONTH,15);

        int thangsinh = calendar.get(Calendar.MONTH);
        int namsinh = calendar.get(Calendar.YEAR);
        int ngaysinh = calendar.get(Calendar.DAY_OF_MONTH);

        System.out.println("ngay thang nam sinh: "
        +ngaysinh+"/"
        +thangsinh+"/"
        +namsinh);

        //xuat theo dinh dang
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss a");
        //tao 1 doi tuong date de get time trong doi tuong cal
        Date d = calendar.getTime();
        String formatDate = simpleDateFormat.format(d);
        System.out.println(formatDate);
    }
}
