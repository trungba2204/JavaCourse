package org.example.diem;

public class KhoaToan extends NamHoc2023{

    public KhoaToan(String cccd, String ten) {
        super(cccd, ten);
    }

    //override

    @Override
    public void tinhDiemTrungBinh() {
        System.out.println("Day la phuong thuc tinh diem trung binh cua khoa toan");
    }


}
