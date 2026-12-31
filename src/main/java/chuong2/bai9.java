package chuong2;

class SanPhamBai9 {
    private String tenSp;
    private double donGia;
    private double giamGia;

    public String getTenSp() {
        return this.tenSp;
    }

    public double getDonGia() {
        return this.donGia;
    }

    public double getGiamGia() {
        return this.giamGia;
    }

    public void setTenSp(String tenSp) {
        this.tenSp = tenSp;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public void setGiamGia(double giamGia) {
        this.giamGia = giamGia;
    }

    public void xuat() {
        System.out.println("Ten san pham: " + getTenSp());
        System.out.println("Don gia: " + getDonGia());
        System.out.println("Giam gia: " + getGiamGia());
    }
}

public class bai9 {
    public static void main(String[] args) {

        SanPhamBai9 sp1 = new SanPhamBai9();

        sp1.setTenSp("Ao thun");
        sp1.setDonGia(200000);
        sp1.setGiamGia(20000);

        System.out.println("=== THONG TIN SAN PHAM ===");
        sp1.xuat();
    }
}
