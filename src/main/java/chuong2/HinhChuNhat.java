package chuong2;

public class HinhChuNhat {

    private double chieuDai = 1.0;
    private double chieuRong = 1.0;


    public HinhChuNhat(double chieuDai, double chieuRong) {
        setChieuDai(chieuDai);
        setChieuRong(chieuRong);
    }

    public double getChieuDai() {
        return chieuDai;
    }

    public void setChieuDai(double chieuDai) {
        if (chieuDai > 0) {
            this.chieuDai = chieuDai;
        } else {
            System.out.println("Chieu dai phai lon hon 0!");
        }
    }

    public double getChieuRong() {
        return chieuRong;
    }

    public void setChieuRong(double chieuRong) {
        if (chieuRong > 0) {
            this.chieuRong = chieuRong;
        } else {
            System.out.println("Chieu rong phai lon hon 0!");
        }
    }

    public double tinhChuVi() {
        return (chieuDai + chieuRong) * 2;
    }

    public double tinhDienTich() {
        return chieuDai * chieuRong;
    }

    public boolean kiemTraHinhVuong() {
        return chieuDai == chieuRong;
    }

    public void hienThi() {
        System.out.println("Chieu dai: " + chieuDai);
        System.out.println("Chieu rong: " + chieuRong);
        System.out.println("Chu vi: " + tinhChuVi());
        System.out.println("Dien tich: " + tinhDienTich());
        System.out.println("Hinh vuong: " + kiemTraHinhVuong());
    }


    public static void main(String[] args) {

        HinhChuNhat hcn = new HinhChuNhat(5, 5);

        hcn.hienThi();
    }
}
