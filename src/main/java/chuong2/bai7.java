package chuong2;

import java.util.Scanner;

class SpBai7 {
    String ten;
    double gia;

    void nhap(Scanner sc) {
        System.out.print("Nhap ten san pham: ");
        ten = sc.nextLine();

        System.out.print("Nhap gia san pham: ");
        gia = Double.parseDouble(sc.nextLine());
    }

    void xuat() {
        System.out.println("Ten san pham: " + ten);
        System.out.println("Gia san pham: " + gia);
    }
}

public class bai7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        SpBai7 sp1 = new SpBai7();
        SpBai7 sp2 = new SpBai7();

        System.out.println("Nhap san pham 1:");
        sp1.nhap(sc);

        System.out.println("Nhap san pham 2:");
        sp2.nhap(sc);

        System.out.println("=== THONG TIN SAN PHAM ===");

        sp1.xuat();
        sp2.xuat();

        sc.close();
    }
}



