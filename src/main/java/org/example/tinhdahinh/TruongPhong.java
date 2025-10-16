package org.example.tinhdahinh;

public class TruongPhong extends NhanSu{

    public TruongPhong(String ten, String cccd, String queQuan) {
        super(ten, cccd, queQuan);
    }

    public TruongPhong() {

    }

    @Override
    public double tinhLuong(int ngayCong) {
        return 50*ngayCong;
    }
}
