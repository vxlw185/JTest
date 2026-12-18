/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package hocjava;

/**
 *
 * @author admin
 */
public class HCNmain {
    public static void main(String[] args) {
        HinhChuNhat a = new HinhChuNhat();
        HinhChuNhat b = new HinhChuNhat(4);
        HinhChuNhat c = new HinhChuNhat(10, 5);
        HinhChuNhat d = new HinhChuNhat(-3, 6);
        HinhChuNhat e = new HinhChuNhat(c);

        e.setChieuDai(20);

        System.out.println(a.tinhDienTich());
        System.out.println(b.tinhDienTich());
        System.out.println(c.tinhDienTich());
        System.out.println(d.tinhDienTich());
        System.out.println(e.tinhDienTich());
    }
}
