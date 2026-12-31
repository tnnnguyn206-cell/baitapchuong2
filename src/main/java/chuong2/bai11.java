package chuong2;

public class bai11 {

    private String maSanPham;
    private String tenSanPham;
    private double donGia;
    private int soLuongTonKho;


    public bai11(String maSanPham, String tenSanPham,
                   double donGia, int soLuongTonKho) {
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        setDonGia(donGia);
        setSoLuongTonKho(soLuongTonKho);
    }

    public String getMaSanPham() {
        return maSanPham;
    }

    public void setMaSanPham(String maSanPham) {
        this.maSanPham = maSanPham;
    }

    public String getTenSanPham() {
        return tenSanPham;
    }

    public void setTenSanPham(String tenSanPham) {
        this.tenSanPham = tenSanPham;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia > 0) {
            this.donGia = donGia;
        } else {
            System.out.println("Don gia phai lon hon 0!");
        }
    }

    public int getSoLuongTonKho() {
        return soLuongTonKho;
    }

    public void setSoLuongTonKho(int soLuongTonKho) {
        if (soLuongTonKho >= 0) {
            this.soLuongTonKho = soLuongTonKho;
        } else {
            System.out.println("So luong ton kho khong hop le!");
        }
    }

    public double tinhTongGiaTriTonKho() {
        return donGia * soLuongTonKho;
    }
 
    public void banHang(int soLuongBan) {
        if (soLuongBan <= 0) {
            System.out.println("So luong ban khong hop le!");
        } else if (soLuongBan <= soLuongTonKho) {
            soLuongTonKho = soLuongTonKho - soLuongBan;
            System.out.println("Ban hang thanh cong!");
        } else {
            System.out.println("Khong du hang trong kho!");
        }
    }

    public void hienThiThongTin() {
        System.out.println("Ma san pham: " + maSanPham);
        System.out.println("Ten san pham: " + tenSanPham);
        System.out.println("Don gia: " + donGia);
        System.out.println("So luong ton kho: " + soLuongTonKho);
        System.out.println("Tong gia tri ton kho: "
                + tinhTongGiaTriTonKho());
    }

    public static void main(String[] args) {

        bai11 sp = new bai11("SP01", "San pham 01", 15000000, 10);

        System.out.println("=== THONG TIN SAN PHAM ===");
        sp.hienThiThongTin();

        System.out.println("\n=== BAN HANG ===");
        sp.banHang(3);

        System.out.println("\n=== SAU KHI BAN ===");
        sp.hienThiThongTin();
    }
}




