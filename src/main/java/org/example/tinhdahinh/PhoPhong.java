package org.example.tinhdahinh;

public class PhoPhong extends NhanSu{

    public PhoPhong(String ten, String cccd, String queQuan) {
        super(ten, cccd, queQuan);
    }



    @Override
    public double tinhLuong(int ngayCong) {
        return 40*ngayCong;
    }
}
