package org.example.tinhdahinh;

public abstract class NhanSu {
    //them cac thuoc tinh
    private String ten;
    private String cccd;
    private String queQuan;

    public NhanSu(String ten, String cccd, String queQuan) {
        this.ten = ten;
        this.cccd = cccd;
        this.queQuan = queQuan;
    }

    public NhanSu(String cccd, String ten) {
        this.cccd = cccd;
        this.ten = ten;
    }

    public NhanSu() {
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getCccd() {
        return cccd;
    }

    public void setCccd(String cccd) {
        this.cccd = cccd;
    }

    public String getQueQuan() {
        return queQuan;
    }

    public void setQueQuan(String queQuan) {
        this.queQuan = queQuan;
    }

    //phuong thuc tinh luong
    public abstract double tinhLuong(int ngayCong);
}
