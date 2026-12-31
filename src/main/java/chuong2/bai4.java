package chuong2;
import java.util.Scanner;

public class bai4 {
   
    String hoTen;
    double diemToan;
    double diemHoa;

    bai4(String hoTen, double diemToan, double diemHoa) {

        this.hoTen = hoTen;
        this.diemToan = diemToan;
        this.diemHoa = diemHoa;
    }
        double tinhDiemTrungBinh() {
        return (diemToan + diemHoa) / 2.0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ho ten: ");
        String hoTen = sc.nextLine();

        System.out.print("Nhap diem Toan: ");
        double diemToan = sc.nextDouble();

        System.out.print("Nhap diem Hoa: ");
        double diemHoa = sc.nextDouble();

        bai4 hs = new bai4(hoTen, diemToan, diemHoa);

        System.out.println("Diem trung binh cua " + hs.hoTen + " la: " + hs.tinhDiemTrungBinh());

        sc.close();
    }


}
