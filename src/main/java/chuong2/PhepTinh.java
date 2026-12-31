package chuong2;

public class PhepTinh {
    int x, y;
    //Doc constructor
    PhepTinh(int x, int y) {
        this.x = x;
        this.y = y;
    }
    //Phuong thuc tinh tong
    int cong() {
        return x + y;
    }
    public static void main(String[] args) {
        //Tao doi tuong
        PhepTinh pt = new PhepTinh(5, 10);
        System.out.println("Tong: " + pt.cong());
    }
}
