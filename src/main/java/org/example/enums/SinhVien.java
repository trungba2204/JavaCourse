package org.example.enums;

public class SinhVien {

    //thuoc tinh
    private int ma;
    private String ten;
    private double dtb;
    private XepLoai xepLoai;

    //constructor

    public SinhVien(int ma, String ten, double dtb, XepLoai xepLoai) {
        this.ma = ma;
        this.ten = ten;
        this.dtb = dtb;
        this.xepLoai = xepLoai;
    }

    public SinhVien(int ma, String ten, double dtb) {
        this.ma = ma;
        this.ten = ten;
        this.dtb = dtb;
        this.xepLoai = getXepLoai();
    }

    //phuong thuc de getLoai
    public XepLoai getXepLoai(){
        if (this.dtb> 8){
            xepLoai = XepLoai.gioi;
        } else if (this.dtb >= 6.5) {
            xepLoai = XepLoai.kha;
        } else if ( this.dtb >= 5) {
            xepLoai = XepLoai.trungbinh;
        } else if (this.dtb >= 3.0) {
            xepLoai = XepLoai.yeu;
        }else {
            xepLoai = XepLoai.duoihoc;
        }
        return xepLoai;
    }

    //toString

    @Override
    public String toString() {
//        return "SinhVien{" +
//                "ma=" + ma +
//                ", ten='" + ten + '\'' +
//                ", dtb=" + dtb +
//                ", xepLoai=" + xepLoai +
//                '}';
        return ma+"\t"+ten+"\t"+this.xepLoai.des();
    }
}
