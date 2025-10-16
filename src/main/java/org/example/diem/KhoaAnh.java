package org.example.diem;

public class KhoaAnh extends NamHoc2023{

    public KhoaAnh(String cccd, String ten) {
        super(cccd, ten);
    }

    //override

    @Override
    public void tinhDiemTrungBinh() {
        System.out.println("Day la phuong thuc tinh diem trung binh cua khoa Anh");
    }

    
}
