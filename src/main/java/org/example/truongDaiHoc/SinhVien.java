package org.example.truongDaiHoc;

public class SinhVien {
    //thuoc tinh
    private String hoTen;
    private double diem;



    //constructor mac dinh
   /* public SinhVien(){
        hoTen = " quanden ";
        diem = 1.0;
    }*/

    //constructor co doi so
    public SinhVien(String hoTen, double diem) {
        this.hoTen = hoTen;
        this.diem = diem;
    }


    //phuong thuc co kieu tra ve
    public double tinhDiemTrungBinh(double diemToan, double diemVan){
        return (diemToan+diemVan)/2;
    }

    //phuong thuc 2
    public double tinhDiemTrungBinh(double diemToan, double diemVan,double diemAnh){
        return (diemToan+diemVan+diemAnh)/3;
    }

    //pt 3
    public double tinhDiemTrungBinh(float diemToan, double diemVan,double diemAnh){
        return (diemToan+diemVan+diemAnh)/3;
    }

    //pt4
    public double tinhDiemTrungBinh(double diemToan, double diemVan,String abc){
        return (diemToan+diemVan)/2;
    }

    public double tinhDiemTrungBinh(String abc,double diemToan, double diemVan){
        return (diemToan+diemVan)/2;
    }

    //phuong thuc khong co kieu tra ve
    public void hienThiThongTin(){
        System.out.println(hoTen + " " + diem);
    }

    //get,set

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public double getDiem() {
        return diem;
    }

    public void setDiem(double diem) {
        this.diem = diem;
    }

    @Override
    public String toString() {
        return "SinhVien{" +
                "hoTen='" + hoTen + '\'' +
                ", diem=" + diem +
                '}';
    }

    //11. Support Method va Service Method
    //11.1 Support Method

    private boolean checkDiem(){
        return this.diem >= 24;
    }

    //11.2 service method co the goi tu chuong trinh chinh
    public void checkHopLeDiem(){
        if (checkDiem()) {
            System.out.println("Diem hop le");
        }else {
            System.out.println("Diem khong hop le");
        }
    }

    //parameter list
    public double tongDiem(double ... arr){
        double tong = 0.0;
        for (double x: arr){
            tong += x;
        }
        return tong;
    }
}
