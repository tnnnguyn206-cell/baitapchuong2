package chuong2;

class SanPhambai8 {
    private String tenSp;
    private double donGia;
    private double giamGia;

    public void SanPham(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    public void SanPham(String tenSp, double donGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = 0;
    }

    private double getThueThuNhap() {
        return donGia * 0.1;
    }

    public void xuat() {
        System.out.println("Ten san pham: " + tenSp);
        System.out.println("Don gia: " + donGia);
        System.out.println("Giam gia: " + giamGia);
        System.out.println("Thue thu nhap: " + getThueThuNhap());
    }
}

public class bai8 {
    public static void main(String[] args) {

        SanPham sp1 = new SanPham("Ao thun", 200000, 20000);

        SanPham sp2 = new SanPham("Quan jean", 300000, 0);

        System.out.println("=== SAN PHAM 1 ===");
        sp1.xuat();

        System.out.println("\n=== SAN PHAM 2 ===");
        sp2.xuat();
    }
}
