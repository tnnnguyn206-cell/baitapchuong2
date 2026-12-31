package chuong2;

import java.util.Scanner;

public class SanPham {
    String tenSp;
    double donGia;
    double giamGia;

    public SanPham() {
    }

    public SanPham(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    public void nhap() {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Nhap ten san pham: ");
            tenSp = sc.nextLine();

            System.out.print("Nhap don gia: ");
            donGia = sc.nextDouble();

            System.out.print("Nhap giam gia: ");
            giamGia = sc.nextDouble();
        }
    }

    public double getThueNhapKhau() {
        return donGia * 0.1;
    }

    public void xuat() {
        System.out.println("Ten san pham: " + tenSp);
        System.out.println("Don gia: " + donGia);
        System.out.println("Giam gia: " + giamGia);
        System.out.println("Thue nhap khau: " + getThueNhapKhau());
    }

    public static void main(String[] args) {
        SanPham sp = new SanPham();

        sp.nhap();
        sp.xuat();
    }

    }

