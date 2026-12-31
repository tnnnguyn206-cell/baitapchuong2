package chuong2;

import java.util.Scanner;

public class bai5 {
    double dai;
    double rong;

    bai5(double dai, double rong) {
        this.dai = dai;
        this.rong = rong;
    }

    double tinhDienTich() {
        if (dai == rong) {
            System.out.println("ban vua nhap hinh vuong");
        } else {
            System.out.println("ban vua nhap hinh chu nhat");
        }
        return dai * rong;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap chieu dai: ");
        double dai = scanner.nextDouble();

        System.out.print("Nhap chieu rong: ");
        double rong = scanner.nextDouble();

        bai5 hinh = new bai5(dai, rong);

        System.out.println("Dien tich hinh: " + hinh.tinhDienTich());
        scanner.close();
    }
}

