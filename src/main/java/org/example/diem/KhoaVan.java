package org.example.diem;

public class KhoaVan extends NamHoc2023{

    public KhoaVan(String cccd, String ten) {
        super(cccd, ten);
    }

    //override

    @Override
    public void tinhDiemTrungBinh() {
        System.out.println("Day la phuong thuc tinh diem trung binh cua khoa van");
    }


}
