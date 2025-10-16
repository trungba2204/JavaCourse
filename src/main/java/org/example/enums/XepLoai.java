package org.example.enums;

public enum XepLoai {
    gioi ("Xep loai gioi"),//0
    kha ("Xep loai kha"),//1
    trungbinh ("Xep loai trung binh"),//2
    yeu("Xep loai yeu"),//3
    duoihoc("Xep loai duoi hoc");//4

    private String msg;
    XepLoai(String msg){
        this.msg = msg;
    }

    public String des(){
        return this.msg;
    }
}
