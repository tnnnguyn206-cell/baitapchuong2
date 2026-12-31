package chuong2;

import java.util.Scanner;

public class bai2 {
    String hoTen;
    int cccd;

    bai2(String hoTen, int cccd) {
        this.hoTen = hoTen;
        this.cccd = cccd;
    }

    void nhap(Scanner sc) {
        System.out.print("Nhap ho ten: ");
        hoTen = sc.nextLine();

        while (true) {
            System.out.print("Nhap so CCCD (12 chu so): ");

            String temp = sc.nextLine();

            if (temp.matches("[0-9]{12}")) {
                cccd = Integer.parseInt(temp);
                break;
            } else {
                System.out.println("CCCD khong hop le! Vui long nhap lai.");
            }
        }
    }

    void xuat() {
        System.out.println("\n--- THONG TIN NHAN VIEN ---");
        System.out.println("Ho ten: " + hoTen);
        System.out.println("CCCD: " + cccd);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        bai2 nv = new bai2("", 0);

        nv.nhap(sc);
        nv.xuat();

        sc.close();
    }
}


