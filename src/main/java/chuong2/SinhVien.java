package chuong2;

public class SinhVien {
    private String hoTen;
    private double diem;

    public SinhVien() {
        hoTen = "";
        diem = 0.0;
    }

    public SinhVien(String hoTen, double diem) {
        this.hoTen = hoTen;
        setDiem(diem);
    }

    public String getHoTen() {
        return hoTen;
    }

    public double getDiem() {
        return diem;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public void setDiem(double diem) {
        if (diem < 0 || diem > 10) {
            System.out.println("Diem phai tu 0 den 10.");
        } else {
            this.diem = diem;
        }
    }

    public String toString() {
        return "Ho ten: " + hoTen + ", Diem: " + diem;
    }

    public static void main(String[] args) {
        SinhVien ngun = new SinhVien("Ngun Nguyn", 8.5);
        System.out.println(ngun.toString());
    }
}


